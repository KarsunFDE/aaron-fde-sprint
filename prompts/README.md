# FS-SWE Accelerator — Associate Start Guide

Your one-week sprint to sharpen core full-stack engineering fundamentals. You build a real
full-stack app from an empty repo. Claude is your **coach, not your code-writer** — it guides,
questions, and reviews, but you write every line and explain it before it commits.

## What's in this folder
- `candidate-reports.md` — **find your card.** It sets your stack (backend + frontend), your
  strengths, the gaps to close, and your daily problem-solving track. You paste your card into
  every prompt.
- `prompt-0-orientation.md` — sets the coaching rules. Run once, Day 1.
- `prompt-1-explore.md` — talk out what to build; scope it to 4 days → writes `SCOPE.md`.
- `prompt-2-scaffold.md` — Claude stands up the running skeleton **with hidden bugs it won't fix**.
- `prompt-3-build.md` — you fix the bugs and build features; Claude guides.
- `prompt-4-verify.md` — the commit gate: explain your code before it lands, defend it end-of-day.

## How to start your project (Day 1)

**1. Make a fresh repo and open it in Claude Code.**
```bash
mkdir my-fde-sprint && cd my-fde-sprint
git init
claude
```
Everything happens inside this one repo. Claude writes `SCOPE.md`, the scaffold, and your app
here as you go.

**2. Grab your card.** Open `candidate-reports.md`, find your name, copy your whole card block.
Keep it handy — you paste it at the bottom of every prompt.

**3. Run the prompts in order.** Copy the contents of a prompt file, paste it into Claude, then
paste your card underneath the `--- CANDIDATE CARD ---` line at the bottom.

```
Day 1 AM   prompt-0  (once)  → prompt-1  → get your scope signed off by your instructor
Day 1 PM   prompt-2          → scaffold running locally (docker compose up)
Day 2–4    prompt-3          → build; every finished slice goes through prompt-4 before it commits
Every EOD  prompt-4          → end-of-day defense (appends to DEFENSE-LOG.md)
Day 5      final defense     → run the app, walk the architecture, answer "why did you…"
```

**4. Use a fresh Claude session for each phase.** Start a new session when you move from Explore →
Scaffold → Build. It keeps context clean. Just re-paste your card each time — the prompt files
tell Claude to re-read `SCOPE.md` and the repo to catch up.

## The rules you're signing up for
- **Claude won't hand you solutions.** If you ask it to "just write it," it'll say no and ask you
  a question instead. That's the point — struggling through it is the learning.
- **Nothing commits until you can explain it.** Prompt 4 interviews you on your own diff before
  every commit. Hand-wavy answers get sent back.
- **The bugs in the scaffold are on purpose.** Prompt 2 seeds 6–9 real defects across the stack
  and Claude is forbidden from fixing them. You find and fix them; Claude guides.
- **Warm up every morning** with the problem-solving track on your card (HackerRank in your
  language). ~45 min, no AI writing the answers.

## What gets graded
Not just the repo — the **chat transcript**. A repo can be AI-authored in an hour; a transcript
where you diagnose a bug, defend a status-code choice, and explain what your query does cannot be
faked. Your instructor reads it. Make it show you *understand* what you built.

## Files you'll produce
- `SCOPE.md` — your product brief + schema (from prompt-1).
- The app itself — frontend + REST API + Postgres, `docker compose up` to run.
- `DEFENSE-LOG.md` — dated end-of-day self/coach assessment (from prompt-4). Your instructor reads
  the arc across the week.
