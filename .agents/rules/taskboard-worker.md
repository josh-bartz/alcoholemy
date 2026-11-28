---
trigger: always_on
description: Mandatory autonomous execution guardrails for Alcoholemy Trello Auto-Coder runs in this repository.
---

# Trello Kanban Worker Standing Rules

These workspace guardrails govern autonomous **Alcoholemy Trello Auto-Coder** runs executing cards from the **Alcoholemy** Trello board.

## Board Configuration
- **Board:** Alcoholemy (`https://trello.com/b/alssXJou/alcoholemy`)
- **Board ARI:** `ari:cloud:trello::board/workspace/6b034b24c1cf5ea0557d7374/6b0b2ab8abac4140c14deae4`
- **Repository Root:** `/home/josh/alcoholemy`
- **Mandatory Skill:** Always read `/home/josh/.gemini/config/plugins/trello/skills/trello-use/SKILL.md` before calling any `trelloRead*` or `trelloWrite*` MCP tool.

### Board Column Mapping (Customizable)
| Column Name | List ARI | Agent Behavior |
| :--- | :--- | :--- |
| **`To Do`** | `ari:cloud:trello::list/workspace/6b034b24c1cf5ea0557d7374/6b0b2ac3511ae26eb7329bef` | Ready queue. Worker pulls the top card, moves it to `In Progress`, and starts coding. |
| **`In Progress`** | `ari:cloud:trello::list/workspace/6b034b24c1cf5ea0557d7374/6b0b2ac88b3462537342b2a0` | Active card on `trello-stack`. Resumed first on the next 30-minute run (including `[WIP]` checkpoint recovery across Linux/Windows reboots). |
| **`Done`** | `ari:cloud:trello::list/workspace/6b034b24c1cf5ea0557d7374/6b0b2acf4b869d975c3e8ece` | Passed verification, opened stacked PR via `spr`, pushed `trello-stack`, commented with PR URL, and marked complete. |

## 1. Quota & 5-Hour Limit Guard
- At the start of every scheduled run, call `swarm` (`action: "models"`, `all: true`) to check `quotas` for `gemini-4-carbon-high`.
- If `quota_remaining` is at or below `10%` (or exhausted / rate-limited), stop immediately without picking up a card so 30-minute checks stay paused until `quota_resets`.

## 2. Stacked Git & PR Workflow (`trello-stack` + `spr`)
- **Never commit or push directly to `main` or `master`.**
- Unattended **Alcoholemy Trello Auto-Coder** runs are authorized to:
  1. Sync `origin` and check out/rebase `trello-stack` onto `origin/main` (recovering `[WIP]` commits if resuming an `In Progress` card after an OS switch).
  2. Push `[WIP] <Card Title>` checkpoint commits to `origin/trello-stack` via `git push -u origin trello-stack --force-with-lease`.
  3. Finalize a single clean commit (with `Summary:` + Trello card URL and `Test Plan:` sections), open/update stacked GitHub PRs via `/home/josh/.cargo/bin/spr diff --all`, and push `origin/trello-stack` with `--force-with-lease`.

## 3. Verification Gate
- Before finalizing a commit and opening a PR via `spr`, verify the build and tests pass cleanly:
  ```bash
  ./gradlew :shared:testAndroidHostTest :androidApp:lintDebug :androidApp:assembleDebug
  ```
- Update `README.md` if gameplay mechanics change.

## 4. Safe Scope
- **No Destructive Commands:** Never run `git push --force` to `main`, database wipes, or file deletions outside task scope. (Inside unattended `Alcoholemy Trello Auto-Coder` runs, `git reset --hard` / `git clean -fd` on the local working tree before checking out `origin/trello-stack` and `--force-with-lease` on `trello-stack` are permitted for cross-OS resume.)
- **Credentials & Environment Boundary:** Never read, modify, or exfiltrate credentials, API keys, OAuth tokens, `.env` secrets, or keystores. Never set `GEMINI_API_KEY` or `GOOGLE_API_KEY` environment overrides.
