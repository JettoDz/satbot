# Fiscal summaries and filters

**Status:** Not started

## Outcome

The user can browse and filter imported CFDIs and see period, role, counterparty, document-type, status, and category summaries whose totals match independently calculated fixture totals.

## Evidence

- Period and emitted/received role filters return only matching records.
- Totals agree with an independently calculated expected result.
- Cancelled CFDIs are excluded from active totals and remain visible with cancellation status.
- Credit notes subtract from period totals and have a clear credit-note label.
- Payment complements inform traceability only and are not presented as cash movement.
- Invoice/document amounts are never labeled as verified bank transactions.

## Source

- PRD REQ-008, REQ-009.
- PRD User Story 3.
- PRD SC-003.
