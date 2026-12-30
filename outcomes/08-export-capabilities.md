# Original and tabular export

**Status:** Not started

## Outcome

A user can locate a retained CFDI and export its original XML or export a useful tabular summary of selected records without losing UUID or source-status association.

## Evidence

- XML export preserves source bytes exactly.
- A tabular export includes stable associations and selected record fields.
- Interrupted export and insufficient-storage behavior are surfaced.
- Large exports do not silently lose records.

## Source

- PRD REQ-010.
- PRD SC-006.
- PRD edge cases.
