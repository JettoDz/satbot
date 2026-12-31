# Reproducible official-SAT SOAP integration

**Status:** In progress

## Outcome

Apache CXF and pinned official-SAT WSDL contracts provide a reproducible SOAP client path for authentication, request, verification, and package download.

## Evidence

- Authentication, request, verification, and package-download contract sources are pinned with provenance or equivalent checksums.
- Generated clients can be rebuilt from repository-defined commands.
- Clean builds consume the same generated contracts.
- Reachable WSDL or generated clients are not described as proof of a live authenticated download.

## Constraints

- Implement additively.
- Do not replace or call existing Selenium methods.
- Separate new SAT classes/services from protected legacy declarations.

## Source

- PRD REQ-011.
- TODO foundation and SAT retrieval decisions.
