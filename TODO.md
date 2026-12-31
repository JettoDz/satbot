# Proposed work items — human review required

These are not an approved task queue. Review scope, dependencies, and privacy choices before promoting items into queued tasks. Agents must follow [AGENTS.md](./AGENTS.md); do not remove or rewrite the protected legacy implementation.

## Foundation

- [x] Use Java 25 and Spring Boot 4; upgrade build/dependency management and CI while preserving and compiling the protected Java sources.
- [ ] Add Apache CXF to the new SAT integration path and make WSDL client generation reproducible.
- [ ] Run an initial dependency and code security assessment; patch actionable findings within approved build/new-module scope. Do not spend this pass fixing the known test-only hardcoded-path rough edge unless evidence establishes a real vulnerability. Escalate any fix that would alter a pre-existing implementation or require deleting legacy dependencies.

## SAT XML retrieval

- [ ] Verify and pin the current SAT WSDL contracts for authentication, request, verification, and package download; regenerate the relevant classes from those contracts.
  - The request service returns a request ID; verification returns package IDs; a separate download service retrieves the packages. See the [SAT manual](./contracts/paquetes-manual.pdf), pages 3 and 7.
  - The CFDI package-download WSDL returned HTTP 400; this does not establish that its SOAP service is unavailable. For human review: consider a direct SOAP package client based on the documented contract if the WSDL remains unavailable. Test with synthetic responses and validate any live flow separately with authorization. This alternative does not change Outcome 02's current acceptance criteria.
- [ ] Implement the SAT e.firma authentication and SOAP request → status verification → package download flow additively. New methods may be added to existing classes when they fit without altering pre-existing declarations; otherwise use new service/classes. Test parsing/signature behavior with sanitized fixtures and separately document any required authorized live test.
- [ ] Preserve the SAT-provided ZIP/XML originals, deduplicate by UUID, surface pending/failure/empty states, and handle retries, package expiry, and cancellation metadata without false success.
- [ ] Validate that no e.firma material or real XML is logged, committed, or persisted in plaintext; document local storage, export, and deletion behavior.

## Product and provider decisions

- [x] Human review the PRD's local-first and personal-RFC assumptions; decide target UI/runtime, supported users, categories, and data-retention defaults.
- [x] The initial user is an individual acting for their own RFC or an RFC they are authorized to represent.
- [x] The target UI/runtime is CLI/library only.
- [x] Categories use built-in Mexican finance categories plus user-created custom categories.
- [x] Original XML retention is configurable: an empty value means retain until user deletion, and a number means retention in days.
- [x] Direct official-SAT retrieval is approved for REQ-011; third-party providers and provider adapters are out of scope.
- [x] Cancelled CFDIs are excluded from active totals but remain available with cancellation status.
- [x] Credit notes subtract from period totals and are clearly labeled.
- [x] Payment complements provide traceability only and are never counted as invoice totals or verified bank cash movement.
- [x] Provider comparison and provider-adapter work are removed: use direct official-SAT retrieval and do not implement Fiscalapi, Facturapi, Prodigia, or another third-party adapter.
- [x] Define emitted/received, cancelled, credit-note, and payment-complement summary behavior; invoice amounts are never described as verified bank transactions.
- [x] Define stable import/result contracts for request ID, lifecycle status, saved path or export handle, document count, and typed failures before exposing a public library or service API.
- [x] The public CLI/library contract will be stable and documented.
- [x] Define release packaging for the new integration while keeping all pre-existing Selenium implementations intact and unchanged.
- [x] Private-first release packaging uses an OCI container plus a Compose example.
- [ ] Distribution and registry publication are deferred.
