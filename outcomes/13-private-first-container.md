# Private-first container deployment

**Status:** Not started

## Outcome

The local MVP can be run in a user-controlled OCI container with a Compose example, preserving local secrets and source storage without a centrally hosted shared service.

## Evidence

- Container build succeeds.
- Compose starts the application with synthetic configuration.
- Secrets and originals use user-controlled mounts or volumes.
- Export and deletion behavior works in the container.
- Live SAT authentication limitations remain explicitly documented.

## Constraints

- Registry publication and distribution are deferred.
- The deployment does not rely on a centrally hosted shared application service.

## Source

- PRD REQ-013.
- Approved chat packaging decision.
