# e.firma and CFDI privacy

**Status:** Not started

## Outcome

e.firma private keys, passwords, access tokens, and personal CFDI content remain within the user-controlled runtime and never enter logs, source control, error messages, or repository fixtures.

## Evidence

- Repository and log inspection finds no e.firma secrets, access tokens, or real CFDI payloads.
- Fixture data is synthetic or sanitized.
- Configuration keeps secrets in the user-controlled runtime.
- Storage and error paths are audited for accidental disclosure.

## Source

- PRD REQ-012 and REQ-014.
- PRD SC-005.
- `AGENTS.md` security constraints.
