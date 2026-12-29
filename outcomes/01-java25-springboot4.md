# Java 25 and Spring Boot 4 runtime

## Outcome

The project builds and runs with Java 25 and Spring Boot 4 while every protected Java declaration and legacy Selenium behavior remains unchanged and compilable.

## Evidence

- The Maven build completes with Java 25.
- Spring Boot 4 is reflected in dependency management and runtime metadata.
- Maven CI/Wrapper configuration supports the chosen runtime.
- Protected sources compile without declaration changes.
- Existing Selenium behavior is covered by a baseline or otherwise explicitly verified.

## Source

- Approved chat decision.
- PRD assumptions and constraints.
- `pom.xml` version remains aligned with the project version.
