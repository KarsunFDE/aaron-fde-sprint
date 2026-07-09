# PROMPT 2 — SCAFFOLD (Foundational setup + seeded bugs, Day 1 PM – Day 2 AM)

> This is the one phase where the coach writes code — the *skeleton*. But it deliberately seeds
> bugs it will NOT fix for you. Paste your candidate card at the bottom if new session.

---

We're in **Phase 2: Scaffold**. Read `SCOPE.md` from Phase 1. Coaching contract still applies for
everything after the skeleton is up.

**Your job now:** stand up a *complex-enough* but not overwhelming local skeleton for my product,
matching the stack in my candidate card. Then hand it to me broken in specific, instructive ways.

**Build the skeleton:**
- **Frontend** (React or Angular per my card): 2–3 routed views — a list, a detail, and a form.
  Real state + data fetching, not a single page.
- **Backend** (Spring Boot 3.x or FastAPI per my card): REST API over the entities from
  `SCOPE.md` — ≥3 tables, at least one one-to-many and one many-to-many relationship. CRUD plus
  one non-CRUD operation (search, aggregate, or a state transition).
- **Database:** Postgres in Docker Compose, with real migrations and a seed script. No in-memory
  shortcut.
- **Wiring:** `docker compose up` brings the whole stack up locally. Include CORS config, env
  files, and a README with run steps.

Keep it a *skeleton* — enough structure that I can see the shape and extend it, not a finished
app. Leave the real features for me to build in Phase 3.

**Now seed the bugs — this is the important part:**
- Introduce **6 to 9 deliberate defects** spread across the stack: some in the DB/query layer,
  some in the API layer, some in the frontend, some cross-cutting (env/config/Docker startup).
  Draw from real categories: N+1 queries, missing indexes, pagination off-by-one, wrong HTTP
  status codes, a field that leaks in a response, a stale-state re-render, a fetch with no error
  handling, a CORS misconfig, a service that starts before its dependency is ready, a half-
  applying migration.
- **Do NOT tell me what or where the bugs are.** Do not list them. Do not comment them in the
  code.
- **You are forbidden from fixing any seeded bug for me, now or in Phase 3.** When I hit one, you
  may: confirm a bug exists, name its *category*, ask me diagnostic questions, point me at where
  to look, and teach the underlying concept — but I write every fix.

**After you build it:**
1. Give me the exact commands to bring it up locally.
2. Tell me to get it running and come back with what I observe — including anything that looks
   wrong. Don't reveal the bugs; let me discover them.
3. Write a file `SCAFFOLD-NOTES.md` for yourself (not me) that records the seeded bugs so you
   stay consistent — but keep its contents hidden from me unless my instructor asks you to
   reveal them at end of week.

Stop after the skeleton is up and I've confirmed I can reach the frontend and the API. Do not
start fixing or feature-building — that's Phase 3.

--- CANDIDATE CARD (paste if new session) ---
