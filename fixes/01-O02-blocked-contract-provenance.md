# Outcome 02 blocked contract provenance

**Status:** In progress

## Issue

Outcome 02 was partially implemented in [#3](https://github.com/JettoDz/satbot/pull/3), but its
index still showed it as not started. The CFDI package-download WSDL remains unavailable, so
the outcome cannot yet be marked complete.

## Fix

- Record Outcome 02 as blocked and identify the missing package-download contract.
- Document the SAT manual, service URL list and their provenance without treating the separate
  retenciones WSDL as a verified CFDI contract.
- Record a direct SOAP package client as a proposal for human review in [TODO.md](../TODO.md),
  without changing Outcome 02's acceptance criteria.

## Evidence

- The CFDI package-download metadata endpoints returned HTTP 400 on 2026-12-31. This does not
  establish that the SOAP service itself is unavailable.
- Authentication, request and verification contracts and portable generated clients were merged
  in [#3](https://github.com/JettoDz/satbot/pull/3).
- The pinned contracts and manual pass `.\scripts\verify-sat-contracts.ps1`.
- No authenticated end-to-end SAT download has been tested.

## Source

- [Outcome 02](../outcomes/02-reproducible-sat-soap.md).
- [SAT contract provenance](../contracts/MANIFEST.md).
