# Traceable parsed CFDI records

**Status:** Not started

## Outcome

Parsed finance fields remain traceable to their source XML, and unsupported or invalid documents are identified rather than silently discarded.

## Evidence

- Finance records reference the original UUID and source XML.
- Unsupported CFDI versions, namespaces, currencies, or complements are reported.
- Malformed documents remain visible with typed validation information.
- Cancellation metadata is distinguishable from source availability.

## Source

- PRD REQ-007.
- PRD REQ-006.
- PRD edge cases.
