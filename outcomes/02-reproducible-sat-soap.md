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
- The [SAT service URL list supplied by the user](https://ampocdevbuk01a.s3.us-east-1.amazonaws.com/0_UR_Ls_WS_Descarga_Masiva_V1_5_VF_33e2cca681.pdf)
  identifies the same CFDI package service URL, but does not list a WSDL. Its SHA-256 is
  `9BCC731344CC31DBC2CD2E0AC83A0DE660793680F3894AEE5E7641C44342A8CC`. Metadata exchange attempts
  returned HTTP 415 for SOAP 1.2 and HTTP 500 for SOAP 1.1; neither produced a WSDL.
- An official CFDI package-download WSDL and its imports, or explicit approval of an alternative
  contract approach, are needed before generating and verifying the fourth client. No authenticated
  SAT end-to-end download has been tested.
