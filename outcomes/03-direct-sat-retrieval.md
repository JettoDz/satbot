# Direct SAT request and download flow

**Status:** Not started

## Outcome

An authorized user can request emitted or received CFDIs for an RFC and period, then authenticate, submit, monitor, and download the official-SAT result without using a third-party provider.

## Evidence

- Sanitized fixtures cover authentication, request submission, status checks, and package download.
- Emitted and received requests retain their RFC and requested period.
- Authorized live testing is available only with explicit credentials and is separately documented.
- Package-download limitations are reported truthfully.

## Constraints

- RFC authorization must be validated before a request.
- No real e.firma material or personal CFDI payload is used in fixtures or source control.
- Third-party provider adapters are not included.

## Additional information

- Review blockers for Outcome 02 and Fix 01; Direct SOAP client for the actual download may be necessary.

## Source

- PRD REQ-001, REQ-002, REQ-011, REQ-012.
- PRD User Story 1.
