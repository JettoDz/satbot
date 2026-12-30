# Immutable originals and UUID deduplication

**Status:** Not started

## Outcome

SAT ZIP/XML originals remain unchanged and retrievable, while importing the same CFDI UUID repeatedly or across overlapping periods creates no duplicate finance record.

## Evidence

- Exported XML bytes are identical to the retained source bytes.
- Re-import fixtures produce one finance record per UUID.
- The original remains accessible after cancellation-status changes.
- Overlapping periods and multiple packages are handled deterministically.

## Source

- PRD REQ-004, REQ-005, REQ-006.
- PRD User Story 2.
- PRD SC-001 and SC-002.
