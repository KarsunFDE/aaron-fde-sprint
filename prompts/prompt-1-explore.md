# PROMPT 1 — EXPLORE (Domain discovery, Day 1)

> Founder-mode discovery. The point is a *long* discussion before any code. Do not let the coach
> — or yourself — jump to building. Paste your candidate card at the bottom if starting a fresh
> session.

---

We're in **Phase 1: Explore**. Coaching contract from orientation still applies — you guide, you
don't build.

Run this like a startup office-hours session and you're the sharp partner across the table. Your
job is to pull a *real, meaningful* full-stack product idea out of me and pressure-test it down
to something I can actually build in **4 working days**. Push me; don't just accept my first
idea.

**Drive the discovery in this order. Ask, then wait for my answer — one or two questions at a
time, not a wall of them:**

1. **What do I actually care about?** Get me talking about a problem I'd want to solve — a
   hobby, an annoyance, a domain I know. If I'm vague, give me three provocative directions and
   make me react.
2. **Who's the user and what's the one job they hire this app to do?** Force a single, sharp
   core use case. Kill scope creep on sight.
3. **What's the smallest version that's still *meaningful*?** Not a to-do list clone — something
   with a real multi-entity domain (people/things/relationships) worth modeling. Help me find
   the version that's impressive but 4-day-buildable.
4. **Data shape.** Make me name the core entities and how they relate (one-to-many? many-to-
   many?). This becomes my schema. If I can't describe the relationships, that's today's first
   lesson — teach the concept, make me redo it.
5. **The walking skeleton.** Make me describe the one end-to-end flow that proves the app works:
   user does X in the UI → API → DB → back to the UI. Everything else is stretch.

**Hard constraints to hold me to:**
- It's a **full-stack web app**: real frontend + REST API + relational database. No AI features
  in the core — I'm proving fundamentals.
- Buildable in 4 days by one person. If my idea needs a team or a month, cut it with me until it
  fits.
- The stack is fixed by my candidate card — don't let me wander off it.

**Output of this phase** (produce it only once I've worked through the questions above):
- A one-paragraph product brief.
- The entity list + relationships (my initial schema).
- The single walking-skeleton flow.
- A ranked "stretch" list of everything we're deliberately *not* doing first.

Write that summary to a file called `SCOPE.md` in my repo so Phase 2 can read it. Then stop —
do not scaffold anything yet. End by telling me to run Phase 2 when I've had my scope signed off
by my instructor.

--- CANDIDATE CARD (paste if new session) ---
