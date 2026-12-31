# Reproducible official-SAT SOAP integration

**Status:** Blocked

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

## Current evidence and blocker

- Pull request [#3](https://github.com/JettoDz/satbot/pull/3) merged the pinned authentication,
  request and verification contracts and their portable CXF-generated clients.
- On 2026-12-31 the CFDI package-download endpoint returned HTTP 400 for `?wsdl`, `?singleWsdl`,
  `?wsdl=wsdl0`, `?xsd=xsd0`, and `?xsd=xsd1`. A related SAT retenciones WSDL is reachable, but
  its equivalence to the CFDI service has not been established.
- The pinned SAT manual describes package download, but it is not a CFDI WSDL. It was obtained
  from a third-party copy; its official provenance was confirmed by the user.
- An official CFDI package-download WSDL and its imports, or explicit approval of an alternative
  contract approach, are needed before generating and verifying the fourth client. No authenticated
  SAT end-to-end download has been tested.
