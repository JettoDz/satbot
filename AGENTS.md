# Agent workflow and repository guardrails

## Read before work

1. Read this file, [PRD.md](./PRD.md), and [TODO.md](./TODO.md).
2. `TODO.md` is a proposal for human review, not an approved task queue. Do not execute its items until a human promotes them into the task queue or explicitly authorizes the work. Tasks are available in the [outcomes folder](./outcomes/).
3. Treat the Java implementation files present at commit `46f2c20a109d72a83294252afbc72475f167a1e8` as the immutable legacy baseline.

## Branch and pull-request workflow

- Never work directly on `main`. Before editing, verify the worktree and create a dedicated branch from the approved base (Usually HEAD), such as `feat/<task>-<short-name>` or `fix/<task>-<short-name>`.
- Keep each branch focused on one approved task. Push the branch and open a pull request for review; do not merge it, bypass review, or rewrite shared history.
- Do not overwrite pre-existing work. If the worktree is dirty or the requested change conflicts with existing changes, stop and ask for direction.

## Legacy implementation is protected; additive extension is allowed

- Preserve every pre-existing method, constructor, field, initializer, and type from the protected baseline exactly: do not change, delete, rename, move, reorder, or reformat existing declarations or their behavior.
- An approved task may add new methods to a baseline Java file when the new behavior naturally belongs in that class. For example, a new `singleXMLDownload()` method may be added to `TalkerService.java` while all existing methods remain unchanged. Add only the imports and supporting declarations required by the new method; do not modify existing imports or declarations.
- If the new behavior does not fit cleanly without changing an existing declaration or implementation, add a separate service/class in a new file instead. The SAT SOAP implementation must not replace or call existing Selenium methods.
- Build files, dependency manifests, CI, and documentation may be changed only when strictly required by an approved upgrade, security fix, or new implementation. Keep such changes minimal, preserve existing behavior, and continue to build/test the legacy sources where feasible.
- Do not remove legacy Selenium code or its dependencies as cleanup. If an approved task appears to require changing a pre-existing declaration/implementation or deleting a legacy dependency, stop and request explicit human approval first.

## Security and verification

- Never commit, log, or expose e.firma keys, passwords, PFX files, access tokens, or real CFDI XML. Use synthetic or sanitized fixtures; do not use personal credentials for tests.
- Be explicit about SAT integration limits: generated clients or reachable WSDLs do not prove an authenticated end-to-end download works. Report the exact validation performed and any live-test limitation.
- Run the smallest relevant build, test, and vulnerability checks for each approved task. Report failures and any baseline findings that cannot be safely fixed without changing the protected implementation.
- Keep user-visible errors truthful; do not turn SAT errors, pending packages, or failed downloads into success results.

## Documentation and language

- JavaDocs must be written in Spanish.
- Follow as example the JavaDocs from the legacy baseline. 
- Version is to be set as per the `pom.xml` version
- Methods added by agents that directly target a given feature, fix, or requirement will include the `@category` annotation with the relevant feature, fix, or requirement name (ie, `@category - REQ-001`). This is not necessary for utility methods, and if a method must be changed to accommodate a new feature, that feature/requirement's ID will be appended to the `@category` (ie., `@category - REQ-001, REQ-012, FIX-008`), with the latest change ID last. Changes that do not majorly change the behavior (ie., a FIX that updated from `new` to a factory instantiation) do not need to be appended.
- Short methods may skip a JavaDoc if the method signature and code is very easily understood, unless it has a caveat. For example, a setter method that could default to something else on call will require a JavaDoc explaining the default and the rationale; a sorting algorithm or comparator may skip its JavaDoc if internal operations are irrelevant to the need they satisfy.