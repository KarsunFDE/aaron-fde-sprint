# SCOPE — Commander Deck Builder (FDE Sprint, July 2026)

Phase 1 output. Author: Aaron Grau (decisions) / coach (transcription). Sign-off required before Phase 2 scaffold.

## Product brief

A Magic: The Gathering **Commander deck builder** for players who want to build a deck and know it's legal before they sleeve it. The user searches a locally imported card catalog, adds cards to a deck, and gets **live advisory validation** — per-card badges (green / yellow for minor issues like quantity / red for banned or illegal) plus deck-level checks (100-card count, commander present, color identity). Finished decks can be **shared publicly** and **exported** as plain text or JSON. Card data comes from Scryfall's `oracle_cards` bulk file imported into Postgres — no live API dependency, no rate limits, demo works offline. Deliberately not an AI project: plain full-stack fundamentals.

**Stack (fixed):** Spring Boot 3.x (records, constructor injection, `@RestController`, JPA) · React + TypeScript (Vite) · PostgreSQL.

## Entities & relationships

| Table | Columns (draft) | Notes |
|---|---|---|
| `users` | `user_id` PK, `username` UNIQUE, `password_hash` | BCrypt hash — never plaintext |
| `cards` | `card_id` PK (Scryfall ID), `name`, `mana_cost`, `cmc`, `type_line`, `oracle_text`, `color_identity`, `legalities`, `image_uri` | Catalog, batch-imported from `oracle_cards` bulk file (one row per card name — printings don't matter here) |
| `decks` | `deck_id` PK, `user_id` FK → users, `title`, `description` | |
| `deck_cards` | `id` PK, `deck_id` FK → decks, `card_id` FK → cards, `quantity`, `is_commander` | Junction. `UNIQUE(deck_id, card_id)` — integrity backstop for the check-then-increment add flow |

- One user → many decks.
- Deck ↔ cards: many-to-many through `deck_cards`, with payload (`quantity`, `is_commander`).
- Commander(s) marked by flag on the junction row — supports partner commanders; "at least 1, at most 2, must be a legal commander" is the validator's job, not the schema's.
- Constraint philosophy: FKs and uniqueness = integrity, enforced in DB. Format rules = advisory validation, enforced in app code, never blocking.

## Validation rules (advisory, two passes)

**Where they live:** computed by the Spring backend (single source of truth — same verdicts for owner, share-link guests, and export warnings); React only renders the badges.

1. **Card-level:** Commander legality from catalog `legalities` (legal / restricted / banned / not legal → badge color); quantity check — singleton except basic lands and exempt cards (yellow badge on violation).
2. **Deck-level:** exactly 100 cards including commander(s); 1–2 cards flagged commander; every card's color identity within the commanders' combined identity.

## Walking skeleton (build this first, end-to-end)

Seeded user (login deferred) → search box queries **local** catalog (SQL, e.g. `ILIKE`) → click adds card to a deck (exists → increment quantity, else insert) → deck view lists the card with its validation badge.

UI → REST API → Postgres → UI. Everything below waits until this walks.

## Ranked backlog — deliberately not first

1. **Full validation suite** (deck-level pass, all badge tiers) — the product's point; right after skeleton.
2. **Auth:** register + login, BCrypt storage, JWT for request identity (hand-rolled filter — no full Spring Security). ~Half-day budget.
3. **Public share:** read-only deck URL via random slug, no login required to view.
4. **Export:** plain-text decklist (`1 Sol Ring` per line) and JSON.
5. Stretch only if days remain: deck stats (mana curve), card image hover previews, fuzzy/full-text search, import deck from pasted text, multi-format support.

## Known risks / open items

- Bulk import: large JSON file; must batch inserts, not row-by-row. Import mechanism designed in Phase 2.
- Check-then-increment add flow has a race window; `UNIQUE(deck_id, card_id)` converts silent corruption into a handleable error.
- React is new to the builder this week — feature scope stays down so learning depth stays up.
