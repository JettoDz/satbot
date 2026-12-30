# Java 25 and Spring Boot 4 runtime

**Status:** Complete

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

## Completion record

- Pull request: [#2](https://github.com/JettoDz/satbot/pull/2), merged into `main`.
- Merge commit: `e420cca`.
- Verification: `.\mvnw.cmd -q clean test` and `.\mvnw.cmd -q package -DskipTests` passed on Java 25.
- Resolved runtime metadata verified Spring Boot `4.0.0`; Maven Wrapper `3.9.11` and CI use Java `25`.
- Protected Java sources were not modified; Selenium dependencies were pinned to preserve the legacy APIs required by those sources.
