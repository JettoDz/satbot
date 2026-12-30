# Accurate import lifecycle states

**Status:** Not started

## Outcome

Every SAT import exposes a truthful lifecycle state: pending, completed, empty, rejected, failed, or expired where the source provides that state.

## Evidence

- Pending, rejected, failed, and expired fixtures never appear as completed downloads.
- A completed empty result is reported as successful with zero documents.
- Retry, package expiry, partial package, and duplicate-package behavior are visible and testable.
- Request identity associates the state with its RFC, role, period, and source.

## Constraints

- Do not fabricate a completed or empty-success state.
- Do not discard a partial or malformed package without surfacing it.

## Source

- PRD REQ-003.
- PRD User Story 1 acceptance scenarios.
- PRD SC-004.
