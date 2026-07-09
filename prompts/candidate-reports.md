---
title: FS-SWE Accelerator — Per-Candidate Targeting Reports
audience: instructor (assign) + associate (paste own card into each phase prompt)
source: candidate résumés, extracted 2026-07-08
last_verified: 2026-07-08
---

# Per-Candidate Targeting Reports

Each associate gets a **card**. Paste the card into every phase prompt so the coach holds the
right stack and pushes the right gaps. Stack assignments follow the client's rule: *Java history
→ Java-based problems and a Java/Spring build; no React history → start basic JS or Angular.*

Roster: **Seniors** — Kevin Sung, Nicholas Kingston, Aaron Grau. **Entry** — Charles Tenuta,
Ronald Forte, Alec Figueroa.

A quick read of the résumés as a group: every associate has strong **AI/FDE curriculum coverage**
(RAG, LangGraph, HITL, Bedrock) — that's not the gap. The gap the client flagged is the
**traditional FS-SWE substrate underneath it**: building a web app from an empty repo, relational
schema design, API contract design, debugging a running system, and being able to *explain* the
code. The résumé bullets are AI-project-shaped and often vague on the plain SWE work — this week
makes them prove it.

---

## CARD — Kevin Sung  ·  Senior  ·  Java / Spring Boot + React

**Target state by Friday:** Demonstrates senior-level ownership of a full-stack Java app built
from scratch — clean layered Spring Boot service, a real relational schema he designed, and a
React frontend he can defend line by line. Can articulate architecture tradeoffs unprompted.

**Strengths to leverage (don't re-teach):** 7 yrs, JPMorgan CIB; deep Java/Spring Boot,
microservices, Kafka, Oracle/Postgres/Hibernate; frontend breadth (Next.js, Angular, React).
Systems-level thinker.

**Gaps to close this week:** Résumé bullets are high-level and vague on concrete build detail
("worked on several complex modules") — this week forces him to *show* the hands-on depth the
titles imply. Watch for over-reliance on framework magic without being able to explain what
Spring/Hibernate does under it. Push him to justify design decisions, not just name patterns.

**Stack assignment:** Spring Boot 3.x + React + Postgres. Hold him to a genuinely relational
domain and a clean service/repository split he can defend.

**Daily problem-solving track (AM warm-up):**
- Java, medium→hard: HackerRank *Java* track + LeetCode mediums on graphs/DP; one hard every
  other day. He should be able to reason about time complexity out loud.
- One **system-design** rep/day from curriculum (e.g., "design the paging + filtering for a
  10M-row list endpoint") — pull to his level since he claims architecture experience.
- Curriculum tie-in: Architecture Thinking, Reliability & Security Thinking.

**Coach emphasis:** Don't accept authority-by-résumé. Make him defend every "why." If his
explanation is a pattern name without mechanism, dig until he explains the mechanism.

---

## CARD — Nicholas Kingston  ·  Senior  ·  Java / Spring Boot + React

**Target state by Friday:** Ships a full-stack Java app with a clean event-or-state-driven core,
a well-modeled schema, and a React frontend — and can trace a request end-to-end through every
layer without hand-waving.

**Strengths to leverage:** 5 yrs; Southwest Airlines real-time microservices (Java, Spring Boot,
Kafka, AWS); hybrid-retrieval RAG; frontend across React/Angular/Vue; genuinely resolved
production backend defects (SQL writes, stored-proc failures) — that debugging history is real,
lean on it.

**Gaps to close this week:** Strong distributed-systems résumé, but confirm the *fundamentals*
hold outside the Kafka/AWS scaffolding — plain relational modeling, REST contract design, and
frontend state he owns rather than inherited. His RAG bullets are detailed; his plain-SWE bullets
less so. Prove the base layer.

**Stack assignment:** Spring Boot 3.x + React + Postgres. Encourage one non-CRUD operation with
real state transitions (plays to his event-driven background) — but no Kafka; keep it a
single-service week.

**Daily problem-solving track (AM warm-up):**
- Java, medium→hard: HackerRank *Java* + LeetCode; bias toward **concurrency / data-consistency**
  problems given his real-time SLA background.
- One debugging drill/day: coach hands him a described faulty behavior, he diagnoses root cause
  before touching code (this is his proven strength — sharpen it).
- Curriculum tie-in: Reliability & Security Thinking, SDLC & Delivery.

**Coach emphasis:** He's likely the strongest debugger — set the bar high, use him as the
calibration point for what "explains root cause" looks like.

---

## CARD — Aaron Grau  ·  Senior  ·  Java / Spring Boot (modernizing) + React (new frontend)

> **Override note (2026-07-08):** Card originally assigned Angular per the client rule ("no React
> history → basic JS or Angular"). Aaron explicitly chose React on Day 1; card updated to match.

**Target state by Friday:** Proves he can **build greenfield and modern**, not just maintain
legacy. A from-scratch Spring Boot 3.x REST service + a **React** frontend he builds and
defends. React is new to him — the leap is *building fresh* **and** learning the framework,
so scope the feature set accordingly.

**Strengths to leverage:** Deep, genuine Java backend experience on real government systems (EPA
NGGS, Missouri unemployment, DoD Defense Travel); strong on Spring, Hibernate, SQL, Agile
delivery, working in unfamiliar codebases. Real federal-domain fluency. He has prior frontend
history (Angular appears three times on the résumé — professional summary; Yell Records
modernization; TCS full-stack training), so web fundamentals and component thinking aren't zero —
but that history is older-era and won't carry React idioms for free.

**Gaps to close this week (be direct):** His entire backend history is **maintenance on legacy
stacks** — Struts, Velocity, jQuery, older Spring — *not* greenfield building. The concrete gap is
**build-from-empty-repo muscle**: he's always joined existing systems, never architected fresh.
On the frontend he has **no React history**, so this week stacks three gaps: greenfield
architecture, modern JS/TS (he skipped the ES6+ era between jQuery and now), and a new framework.
The reps are on React fundamentals — function components, hooks (`useState`/`useEffect`),
props vs. state, controlled forms, `fetch`/async data flow — built from scratch, not patched.

**Stack assignment:** Spring Boot 3.x (modern — records, constructor injection, `@RestController`,
JPA not raw Hibernate XML) + **React + TypeScript (Vite)** (new framework — budget real learning
time Mon–Tue) + Postgres.

**Daily problem-solving track (AM warm-up):**
- Java, medium: HackerRank *Java* track — he has the language, aim at DSA he may not have used in
  maintenance work (collections, streams, recursion).
- **Modern-JS/TypeScript reps daily:** ES6+, array methods, promises/async-await, modules, and TS
  typing (he lists TypeScript) — he skipped the modern-JS era between his jQuery work and now.
  Then React component + hooks + typed props/controlled-form reps — treat these as first-class,
  not warm-up filler, since React is the new skill.
- Curriculum tie-in: Modernization Patterns (he lives this — connect it forward), SDLC.

**Coach emphasis:** Frame the backend as modernization, which he knows. On the frontend, bridge
from his Angular past ("components, services, data binding — React draws the same boxes with
fewer ceremonies") but don't assume idioms transfer. The stretch is greenfield architecture plus
a first React build — hold feature scope down so learning depth stays up.

---

## CARD — Charles Tenuta  ·  Entry  ·  choose ONE backend (Java **or** Python) + Angular/React

**Target state by Friday:** One coherent full-stack app built end-to-end in a single backend
language he commits to, with a real schema and a frontend he owns. Entry tier = *applied
recognition*: he should be able to build and explain standard patterns, not invent novel
architecture.

**Strengths to leverage:** CS grad (Iowa, 2025); Python + Java + C++; heavy LangGraph/RAG/agent
work; some Angular + JS/HTML/CSS; DSA and RESTful-API coursework; communicates well (leadership
framing in résumé).

**Gaps to close this week:** His hands-on history is **AI-orchestration-heavy, plain-full-stack-
light** — lots of LangGraph, less evidence of a from-scratch relational CRUD app with a real
frontend. He lists many languages; the risk is breadth without depth. Make him pick one lane and
go deep.

**Stack assignment:** **Java + Spring Boot** (his strongest traditional-SWE signal and matches
the senior pairs for cross-pair learning) **+ Angular** (he has Angular exposure — build on it) +
Postgres. If he's clearly more fluent in Python day-one, FastAPI is acceptable — but pick one and
don't switch.

**Daily problem-solving track (AM warm-up):**
- HackerRank in his chosen backend language (Java track if Java): easy→medium, focus on
  **arrays, strings, maps, and basic recursion** — entry-tier fundamentals, build consistency.
- One SQL drill/day: joins, group-by, and a foreign-key modeling exercise (his schema-design rep).
- Curriculum tie-in: Data Structures & Algorithms, RESTful APIs, Version Control.

**Coach emphasis:** Watch for language-hopping and for AI-shaped answers. Keep him in one stack;
make him explain plain CRUD and joins cold before any clever feature.

---

## CARD — Ronald Forte  ·  Entry  ·  Python / FastAPI + React

**Target state by Friday:** A clean FastAPI + React app with a real relational schema, proper
error handling and validation, and a few real tests — all explainable. He's on the strongest
entry-level footing; push depth on API/DB/debugging rather than breadth.

**Strengths to leverage:** CS grad (2025); genuinely detailed FastAPI/SQLAlchemy/Alembic/Pydantic
work; built an actual full-stack Airline Ops app (FastAPI + Postgres + React/Vite + Docker) with
complex relations (one-to-many, many-to-many, self-referential) — that project is exactly this
week's shape, so *raise the bar*. Pytest + negative testing already in his vocabulary.

**Gaps to close this week:** His FS foundation is real; the gap is **depth and rigor**, not
existence. Push: harder relational modeling, deliberate error/edge-case handling, real test
coverage (not just "pytest exists"), and *explaining* the SQLAlchemy/ORM behavior rather than
trusting it. Confirm his React is owned, not scaffolded.

**Stack assignment:** FastAPI + React + Postgres (his proven stack — so the standard is higher,
and he should model a harder domain than his airline app).

**Daily problem-solving track (AM warm-up):**
- HackerRank **Python** track: medium; strings, dicts, and a data-structures problem daily.
- One ORM/SQL depth drill: write the raw SQL, then the SQLAlchemy equivalent, and explain what
  the ORM emits (attacks his "trust the ORM" risk directly).
- Curriculum tie-in: RAG-adjacent *data* skills reframed as plain data engineering; Testing.

**Coach emphasis:** He'll move fast — don't let speed hide shallow understanding. Make him explain
what SQLAlchemy generates and why his endpoints return the statuses they do.

---

## CARD — Alec Figueroa  ·  Entry  ·  Java / Spring Boot + **basic JS → React (NEW web frontend)**

**Target state by Friday:** A Java/Spring Boot backend he builds and defends, connected to his
**first real web frontend** — reached by first proving basic JavaScript, then a framework. Backend
is his footing; web frontend is the gap to close.

**Strengths to leverage:** CS grad (2022, +pursuing MS in AI); solid Java — Spring Boot, JDBC,
Javalin, design patterns, DSA; real backend/ingestion work; Android/Kotlin (Jetpack Compose,
Retrofit) so he understands UI *concepts* and REST-consumption — just not on the web.

**Gaps to close this week (be direct):** **No web frontend in his history** — his UI experience is
Android (Kotlin/Compose), and there's no React or web-Angular. Per the client rule, start him on
**basic JavaScript + DOM/fetch fundamentals** and only then move to a framework. Second watch:
confirm his Java backends were built, not just assignments — make him architect the service
cleanly.

**Stack assignment:** Spring Boot + Postgres backend + frontend built in stages: **(1) plain
JS/HTML/CSS + `fetch`** to consume his own API and render a list/form, then **(2) React**. Don't
drop him straight into the framework — the plain-JS stage is what makes React's state/props click
instead of being cargo-culted. His Android/Compose background (declarative UI, component state)
actually maps well onto React's mental model — bridge from it.

**Daily problem-solving track (AM warm-up):**
- HackerRank **Java** track: easy→medium — he has the DSA background, keep it sharp (collections,
  recursion, streams).
- **JavaScript fundamentals daily:** variables/scope, array methods, promises + async/await,
  `fetch`, DOM manipulation — this is the real new-skill rep for him; treat it as first-class,
  not warm-up filler.
- Curriculum tie-in: Java Design Patterns (he lists these — make him apply one in the build), REST.

**Coach emphasis:** His mental model is native-mobile + backend. Bridge from what he knows
("Retrofit consumes a REST API — `fetch` is the browser's Retrofit"). Budget real time for the
frontend; it's the point of his week.

---

## Assignment summary (instructor quick-reference)

| Associate | Tier | Backend | Frontend | Primary gap this week |
|-----------|------|---------|----------|-----------------------|
| Kevin Sung | Sr | Spring Boot 3.x | React | Prove hands-on depth behind vague résumé; defend "why" |
| Nicholas Kingston | Sr | Spring Boot 3.x | React | Confirm plain-SWE base under distributed-systems résumé |
| Aaron Grau | Sr | Spring Boot 3.x (modern) | React (new — his Day-1 override of Angular) | Greenfield build muscle + modern JS/TS + first React build (legacy-maintenance background) |
| Charles Tenuta | Entry | Java + Spring Boot | Angular | Pick one lane, go deep; plain CRUD over AI orchestration |
| Ronald Forte | Entry | FastAPI | React | Depth + rigor (already has the FS shape) |
| Alec Figueroa | Entry | Spring Boot | **basic JS → React (new)** | First web frontend; bridge from Android/backend |
