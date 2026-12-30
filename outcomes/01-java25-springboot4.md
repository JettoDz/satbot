# Java 25 and Spring Boot 4 runtime

## Outcome

The project builds and runs with Java 25 and Spring Boot 4 while every protected Java declaration and legacy Selenium behavior remains unchanged and compilable.

Upgrade the Java version first. The Java upgrade may break a clean implementation of the framework or Selenium (ie., in case of dependency to a `javax` package class). Assess first the impact of the Java upgrade and validate if working next on Selenium or SpringBoot is less disruptive, then proceed in the best order possible.

Given the nature of this task, the protective nature of the legacy code may be at risk. If so, prompt for guidance.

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
