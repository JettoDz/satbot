# Security and dependency baseline

**Status:** Not started

## Outcome

The build and new SAT integration have an documented dependency and code-security baseline, with actionable findings fixed only within approved build/new-module scope.

## Evidence

- Dependency and code assessment commands/results are recorded.
- Actionable findings in approved scope have fixes or documented exceptions.
- Protected legacy declaration changes are escalated rather than silently applied.
- Legacy dependencies are preserved unless explicit approval permits removal.
- Remaining baseline findings and live-SAT limitations are reported truthfully.

## Constraints

- Do not modify or remove protected declarations or legacy dependencies without explicit approval.
- Do not fix the known test-only hardcoded-path rough edge unless evidence proves a real vulnerability.

## Source

- TODO foundation security item.
- `AGENTS.md` security and verification constraints.
