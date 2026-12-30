# Product Requirements: CFDI Self-Service Finance Import

> Status: Draft for human review
> Governed by: [AGENTS.md](./AGENTS.md)
> Source: User request, prior SAT documentation/WSDL research, and the repository's stated CFDI retrieval purpose.

## Scope Baseline

- **Discovery method**: Prompt-defined product direction, prior SAT documentation/WSDL research, and the repository's stated CFDI retrieval purpose.
- **Inventory note**: No source-file feature inventory was performed; scope is defined by this draft and must be confirmed by a human before implementation.
- **In scope**: Importing a person's authorized CFDI XML files, preserving originals, and making the fiscal information useful for personal-finance review.
- **Out of scope for the initial product**: Tax filing or advice, CFDI issuance, and bank-account aggregation.

## Product direction

Give a person a private, understandable way to collect their own CFDI XML files and review the income and expenses represented by those documents. Keep the original XML available as the source document; summaries and categories are derived views, not substitutes for it.

The retrieval workflow will be implemented within this project and will use the official SAT services as its source. The initial MVP will run locally to support prototyping and organic feature enrichment. Before release to users, the product will transition to a private-first operating model: users can run it as a containerized deployment in an environment they control, either on a home server or in their own cloud subscription. The product will not rely on a centrally hosted shared application service.

## User Scenarios & Testing

### User Story 1 - Import my CFDIs (Priority: P1)

As a person who has authorized access to an RFC, I want to request my emitted and received CFDIs for a period so that I can bring my fiscal records into one place.

**Why this priority**: Import is the foundation for every later finance view.

**Independent Test**: Use sanitized XML and simulated SAT responses to verify request-state handling; verify the live SAT flow separately only with explicit authorization and a real e.firma.

**Acceptance Scenarios**:

1. **Given** a valid authorized RFC and supported period, **When** the user requests emitted or received CFDIs, **Then** the request and its progress are visible.
2. **Given** the SAT reports a pending, rejected, expired, or failed request, **When** the user checks progress, **Then** the application shows that state and does not report a completed download.
3. **Given** a request produces no documents, **When** processing completes, **Then** the user sees a successful empty result rather than an error or fabricated document.

### User Story 2 - Keep and retrieve original XML (Priority: P1)

As a user, I want to retrieve the exact CFDI XML that came from the source so that I can inspect, archive, or use it elsewhere.

**Why this priority**: The user explicitly wants actual XML files and already understands them; originals are the durable evidence behind the product's parsed views.

**Independent Test**: Import a known XML, export it again, and compare the bytes with the input.

**Acceptance Scenarios**:

1. **Given** an imported XML, **When** the user exports it, **Then** the exported file is byte-for-byte identical to the retained original.
2. **Given** an XML whose UUID has already been imported, **When** it is imported again, **Then** no duplicate finance record is created and the original remains accessible.
3. **Given** a CFDI is later identified as cancelled, **When** its status is updated, **Then** the original is retained and the changed status is visible.

### User Story 3 - Understand my fiscal activity (Priority: P2)

As a user, I want to filter and summarize my CFDIs by period, emitted/received role, and category so that I can understand what the documents say about my finances.

**Why this priority**: The aggregator is the user-facing value beyond bulk file retrieval.

**Independent Test**: Load a small, known XML fixture set and verify each filtered list and total against independently calculated expected results.

**Acceptance Scenarios**:

1. **Given** imported documents across multiple periods and roles, **When** the user selects a period and role, **Then** only matching records and totals are shown.
2. **Given** an expense or income record, **When** the user assigns or changes a category, **Then** that category is reflected in the relevant summaries.
3. **Given** a CFDI or payment complement, **When** the user reviews a summary, **Then** the interface distinguishes document amounts from verified bank cash movement and does not imply that an invoice alone proves payment.

### Edge Cases

- Expired, revoked, malformed, or mismatched e.firma files; authorization failure.
- SAT downtime, slow asynchronous processing, repeated status checks, partial packages, or expired package links.
- Duplicate UUIDs, overlapping date ranges, multiple packages, and empty results.
- Cancelled CFDIs, credit notes, payment complements, and differences between XML availability and metadata status.
- Malformed or unsupported CFDI versions, namespaces, currencies, or complements.
- Large imports, interrupted exports, insufficient storage, and user-requested deletion.

## Requirements

### Functional Requirements

- **REQ-001**: The user MUST be able to request emitted and received CFDI data only for an RFC they own or are authorized to represent.
- **REQ-002**: The user MUST be able to select a supported date range and see the requested range and RFC associated with each import.
- **REQ-003**: The application MUST expose each request's state, including pending, completed, empty, rejected, failed, and expired outcomes when available from the source.
- **REQ-004**: The application MUST preserve the original XML and allow the user to retrieve it without rewriting or normalizing its content.
- **REQ-005**: The application MUST identify documents by CFDI UUID and avoid duplicate finance records when the same XML is imported repeatedly or through overlapping periods.
- **REQ-006**: The application MUST retain a document when its cancellation status changes and MUST distinguish source status from the document's continued archival availability.
- **REQ-007**: The application MUST make parsed fields traceable to their source XML and identify unsupported or invalid documents without silently discarding them.
- **REQ-008**: The user MUST be able to browse and filter imported documents by period, emitted/received role, counterparty, document type, status, and user-assigned category.
- **REQ-009**: The application MUST distinguish invoice/document amounts from confirmed cash movement; payment complements may inform a view but MUST NOT be presented as a bank feed.
- **REQ-010**: The user MUST be able to export original XML files and a useful tabular summary of selected records.
- **REQ-011**: The application MUST implement the CFDI retrieval workflow within this project by integrating with the official SAT services.
- **REQ-012**: The initial MVP MUST run locally for prototyping and feature enrichment; it MUST keep e.firma private keys and passwords within the user-controlled runtime.
- **REQ-013**: Before release to users, the application MUST support a private-first deployment model in which users can run it in a container on a home server or in their own cloud subscription.
- **REQ-014**: The application MUST never place e.firma secrets, access tokens, or personal CFDI content in logs, source control, or error messages.
- **REQ-015**: The initial user experience MUST be available in Spanish and use Mexican fiscal vocabulary consistently.
- **REQ-016**: The application MUST provide a clear, user-initiated way to delete retained source files and associated parsed records.

### Key Entities

- **Taxpayer profile**: RFC and user-controlled authorization context for a person whose records are imported.
- **Import request**: Requested period and role, SAT source, lifecycle state, errors, and package references.
- **Original CFDI**: Immutable XML file, UUID, source, import time, and current known fiscal status.
- **Finance record**: Parsed and traceable financial fields, role, counterparty, amounts, currency, document type, complement references, and user category.
- **Category**: User-managed label used to group records in finance views.

## Assumptions and Constraints

- The initial user is an individual acting for their own RFC; broader delegated and multi-tenant access requires a separate security review.
- The SAT service is asynchronous and its availability, limits, and supported history must be confirmed against current official materials when implementation begins.
- The SAT provides CFDI XML, not a bank transaction feed. A CFDI amount is not necessarily proof of payment.
- The initial MVP is local-first for prototyping and organic feature enrichment. Before release to users, the product must support private-first deployment in an environment controlled by the user, either containerized on a home server or in the user's cloud subscription. No specific desktop or browser UI platform is selected by this PRD.
- Existing Selenium methods and other pre-existing declarations at the protected baseline remain unchanged. New retrieval behavior may be added as new methods in an existing class when it fits without altering existing declarations; otherwise, implement it in a new service/class. It must not replace or call existing Selenium methods.

## Research References (checked 2026-12-28)

- [SAT: Consulta y recuperación de comprobantes](https://wwwmat.sat.gob.mx/consultas/42968/consulta-y-recuperacion-de-comprobantes-(nuevo)) states that e.firma can enable the web service and describes XML recovery and service limits.
- Current SAT [authentication WSDL](https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/Autenticacion/Autenticacion.svc?wsdl), [request WSDL](https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/SolicitaDescargaService.svc?wsdl), and [verification WSDL](https://cfdidescargamasivasolicitud.clouda.sat.gob.mx/VerificaSolicitudDescargaService.svc?wsdl) returned WSDL documents when checked. A simple GET of the separate package-download WSDL returned HTTP 400, so this is not end-to-end validation.

## Success Criteria

### Measurable Outcomes

- **SC-001**: Every imported XML selected for export matches its retained source bytes exactly.
- **SC-002**: Re-importing the same UUID creates zero additional finance records.
- **SC-003**: For the agreed test fixture set, every displayed period/role total equals an independently verified expected total.
- **SC-004**: Every simulated unsuccessful or pending import is shown with a non-success state; none is represented as a completed download.
- **SC-005**: Repository and log inspection finds zero e.firma secrets, access tokens, or real personal CFDI payloads.
- **SC-006**: A user can locate and export an original XML from the summary view without losing the association to its UUID and source status.

