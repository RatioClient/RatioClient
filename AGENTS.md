AGENTS.md

Document maintenance metadata (UTC dates, see section 19)
- Last updated: 2026-12-21 (UTC)
- Last reviewed: 2026-12-21 (UTC)

Project

- Project: Wing Client
- Repository: https://github.com/ZaminMC/WingClient
- Issue tracker: https://github.com/ZaminMC/WingClient/issues
- Releases: https://github.com/ZaminMC/WingClient/releases
- Original application: Badlion Client
- Target version: 4.5.12
- Original installer: "Badlion Client Setup 4.5.12.exe"
- Project type: Private Minecraft client reconstruction and development
- Primary objective: Reconstruct a maintainable, buildable source project that reproduces the original application.
- Development priority: Fidelity, functionality, maintainability, then modification.

Commit identity: Abasing <zaminpro2.0@gmail.com>. Never commit credentials, tokens, or private keys.

Wing is an independent personal project focused initially on reconstructing Badlion Client 4.5.12.

The original application is the reference implementation. Its behavior, architecture, resources, integrations, and dependencies must be understood before substantial modifications are introduced.

The first objective is to reconstruct the original application. The second objective is to transform it into Wing.

These instructions apply to the repository in which this file is located.

---

1. Project identity and writing

The project is called Wing.

Use natural, direct English written for technical developers.

These rules apply to documentation, code comments, commit messages, changelogs, technical reports, configuration descriptions, and user-facing text:

- Be concise and technically specific.
- Explain actual behavior rather than making marketing claims.
- Prefer ordinary technical language.
- Do not inflate minor changes.
- Do not write unnecessary documentation.
- Do not repeat information already obvious from the code.
- Do not write conversational messages to the repository owner inside project documentation.
- Never mention AI tools, models, prompts, or agent instances in public project content.
- Avoid generic AI-generated summaries and unnecessary implementation diaries.
- Do not invent architectural decisions, dependencies, or capabilities.
- Preserve existing naming conventions unless a change is justified.

Use conventional technical terminology. Do not sacrifice accuracy for simplified explanations.

---

2. Repository and issue tracker

The canonical repository is:

https://github.com/ZaminMC/WingClient

The GitHub Issues page is the project's task tracker:

https://github.com/ZaminMC/WingClient/issues

The GitHub Releases page contains the original installer and may contain other reference artifacts:

https://github.com/ZaminMC/WingClient/releases

Before starting work

At the beginning of every task:

1. Confirm the repository root.
2. Read this "AGENTS.md" and any applicable nested instruction files.
3. Run "git status --short --branch".
4. Inspect existing changes and untracked files.
5. Identify the current branch and configured remotes.
6. Inspect the relevant GitHub issue, including its description, comments, acceptance criteria, and linked references.
7. Inspect related issues or pull requests when they materially affect the task.
8. Inspect relevant source code, binaries, resources, build files, and documentation.
9. Understand the affected component and its dependencies.
10. Read actual build configuration before choosing commands.

Do not begin implementation based solely on an issue title. Understand the reported problem and verify it against the repository.

Issue handling

- Treat issue descriptions and acceptance criteria as the starting requirements.
- Read discussion and subsequent clarifications before implementing.
- Check whether the issue is already resolved, duplicated, superseded, or blocked.
- Do not silently expand an issue into unrelated work.
- Keep changes scoped to the issue being addressed.
- Do not close issues or claim resolution unless the relevant behavior has been verified.
- If an issue contains incorrect assumptions, investigate and report the evidence rather than blindly implementing them.
- Do not invent issue numbers, requirements, or acceptance criteria.

When a task is not associated with an issue, establish its scope from the user's request and the existing project state.

---

3. Understand the application before changing it

Never assume the application is exclusively Java, Rust, Electron, or native Windows software.

Determine the actual technology stack through inspection.

Do not infer architecture from filenames, old documentation, or assumptions about how Badlion Client was implemented.

Existing work

Preserve existing development work.

- Never discard existing user modifications.
- Never overwrite recovered source without understanding its purpose.
- Do not delete unknown files.
- Do not regenerate entire directories unnecessarily.
- Do not replace an existing implementation merely because another approach seems cleaner.
- Inspect the effects of changes before applying them.

---

4. Reconstruction before modification

This is the most important project-specific rule.

Do not substantially modify the application until the original functionality has been reconstructed and verified.

The initial development target is Badlion Client 4.5.12.

The reconstruction should preserve:

- Application startup and shutdown.
- Launcher functionality.
- Existing UI behavior.
- Minecraft integration.
- Game installation and launching.
- Authentication behavior.
- Existing configuration.
- Bundled client functionality.
- Resource loading.
- Existing settings and keybindings.
- Network integrations.
- Update behavior.
- Existing error handling.

Do not introduce Wing-specific functionality during the reconstruction phase unless it is required to make the reconstructed application independently buildable or testable.

Do not modernize components prematurely.

A technically cleaner implementation is not necessarily a more accurate reconstruction.

When an original component must be reimplemented, understand its inputs, outputs, state, dependencies, and observable behavior first.

---

5. Original application and installer preservation

The original installer is published in the repository's GitHub Releases:

https://github.com/ZaminMC/WingClient/releases

Original installer:

"Badlion Client Setup 4.5.12.exe"

Original version:

"4.5.12"

Do not expect the original installer to exist in the repository source tree. Retrieve it from the appropriate GitHub Release asset.

When retrieving it:

1. Inspect the release information and identify the asset corresponding to version 4.5.12.
2. Verify the asset's filename and version.
3. Download it into a dedicated local reference directory.
4. Record its file size and cryptographic hash.
5. Preserve the downloaded original without modification.

If the expected asset is missing, inaccessible, or has a different filename, investigate the release assets before making assumptions. Do not silently substitute another version.

Maintain an untouched reference copy.

Use separate working directories for:

- Original installer.
- Original extracted files.
- Decompiled output.
- Reconstructed source.
- Build output.
- Test installations.

Never perform destructive operations against the original reference.

Do not overwrite original binaries with reconstructed binaries.

When comparing implementations, make sure both applications are tested against equivalent conditions.

Record file hashes where useful to identify accidental modifications and verify reference integrity.

Do not assume that a successful installation means the application has been successfully reconstructed.

The release asset is a reference artifact. Do not commit a downloaded copy into the source repository unless explicitly required.

---

6. Reverse engineering standards

Reverse engineering must be evidence-driven.

Use tools appropriate to the actual file formats discovered.

Potential areas of investigation include:

- PE executable analysis.
- Installer extraction.
- Java bytecode decompilation.
- JAR inspection.
- Native executable analysis.
- Dependency inspection.
- Resource extraction.
- Debug symbol inspection.
- Network request analysis.
- Runtime behavior observation.
- Configuration format analysis.

Do not assume every technique applies to every component.

Java reconstruction

For Java components:

- Recover package structures.
- Reconstruct class relationships.
- Recover methods and control flow.
- Identify interfaces and inheritance.
- Recover resource references.
- Identify external dependencies.
- Preserve original logic.
- Restore meaningful names where possible.

Do not pretend decompiled source is identical to the original source.

Compiler-generated structures, comments, formatting, and original variable names may be unrecoverable.

The full workspace is committed to the repository, except the `.zwork/` harness logs. Treat a JDK parse check as the syntax gate before using decompiled sources: normalize compiler placeholder identifiers (Vineflower `☃`), resolve Java-keyword identifiers with CFR (`--renameillegalidents true`) or explicit repairs, and preserve case-distinct class names through a manifest or case-sensitive archive layout on Windows.

Native reconstruction

For native components:

- Identify executable architecture.
- Inspect imported and exported symbols.
- Identify linked libraries.
- Investigate available debug information.
- Map Java/native boundaries.
- Understand calling conventions and interfaces.
- Document components whose original source cannot be recovered.

Do not fabricate native source code based on function names alone.

Classification

Keep these categories distinguishable:

1. Recovered original source.
2. Reconstructed source.
3. Newly implemented compatibility code.
4. New Wing-specific code.

Maintain provenance where practical.

---

7. Architecture documentation

Document the actual application architecture as it becomes understood.

Investigate:

Launcher

- Entry points.
- Initialization.
- UI framework.
- Navigation.
- State management.
- Settings.
- Local persistence.
- Background tasks.

Minecraft integration

- Game version management.
- Game installation.
- JVM invocation.
- Classpaths.
- Libraries.
- Asset handling.
- Game directories.
- Loader integration.
- Launch arguments.

Authentication

- Authentication providers.
- Session handling.
- Token lifecycle.
- Account persistence.
- Authentication errors.

Client

- HUD.
- Bundled modifications.
- Cosmetics.
- Keybindings.
- Configuration.
- Resource loading.
- Internal APIs.

Infrastructure

- Update systems.
- Download systems.
- Metadata.
- Remote configuration.
- External services.
- Caching.
- Error handling.

Native components

- JNI.
- Native libraries.
- Platform-specific behavior.
- Native dependencies.

Document verified component relationships rather than producing speculative architecture diagrams.

---

8. Version 4.5.12 and update infrastructure

Preserving version 4.5.12 is a critical requirement.

The original developer provided the following information:

Original update endpoint:

"https://client-updates.badlion.net/moonsworth"

Suggested replacement:

"https://example.com/"

The developer warned that the original endpoint may deliver a newer client version, potentially making 4.5.12 unusable.

Investigate this system carefully.

Determine:

- Which components contact the original endpoint.
- Whether the installer and installed launcher use different endpoints.
- Whether update checks occur during startup.
- Whether updates are mandatory.
- How update metadata is structured.
- How versions are compared.
- How downloads are selected.
- Whether downloaded files are verified.
- Whether updates are applied automatically.
- Whether cached metadata affects update behavior.

Do not assume changing a URL disables the update mechanism.

Do not replace endpoints globally without understanding their purpose and expected response formats.

Keep original endpoint information documented.

The reconstructed application must have a reproducible 4.5.12 baseline.

During testing, prevent uncontrolled updates from replacing the reference installation.

---

9. Source organization and build reconstruction

The final project must have an understandable source structure.

Do not force the application into a particular architecture before understanding its original module boundaries.

Establish:

- Application modules.
- Internal APIs.
- Native components.
- Resource directories.
- Dependency declarations.
- Build scripts.
- Packaging configuration.
- Runtime requirements.
- Platform-specific code.

Reconstruct the build system according to the actual technologies discovered.

Potential build technologies may include Gradle, Maven, Cargo, CMake, or other systems. Do not assume which one is appropriate.

The reconstructed application must build independently of the original installation directory.

Avoid hidden dependencies on:

- Globally installed libraries.
- Untracked local files.
- Original installation paths.
- Unspecified environment variables.
- Undocumented external services.

Document required toolchain versions.

Do not upgrade dependencies simply because newer versions exist.

The first build should prioritize original compatibility.

---

10. Update and external service dependencies

Treat every external service as a separate dependency that must be understood.

For each network destination, establish:

- Its purpose.
- Its callers.
- Request format.
- Response format.
- Authentication requirements.
- Error behavior.
- Caching behavior.
- Whether it is necessary for normal application operation.

Distinguish between:

- Update infrastructure.
- Authentication providers.
- Minecraft services.
- Download hosts.
- Metadata providers.
- Static assets.
- Telemetry.
- Optional integrations.

Do not assume that replacing one endpoint makes the application independent.

Do not invent replacement services or response formats.

When a dependency is unavailable, document its effect on the application and investigate the actual compatibility requirements.

---

11. Code quality and implementation

Use the simplest implementation that correctly reproduces the required behavior.

- Follow the conventions of the existing codebase.
- Prefer focused changes.
- Preserve established interfaces where possible.
- Avoid unnecessary abstractions.
- Avoid unnecessary dependencies.
- Handle errors explicitly.
- Preserve useful diagnostics.
- Avoid duplicated logic.
- Keep platform-specific code isolated where appropriate.
- Do not introduce speculative functionality.

Do not rewrite working code without a demonstrated reason.

Do not confuse code modernization with functional reconstruction.

When replacing an implementation, verify that its callers, consumers, persistence formats, and external behavior remain compatible.

---

12. Testing and behavioral verification

Compilation is only one part of verification.

Compare the reconstructed application against the original reference.

Test relevant functionality, including:

Installation

- Installer execution.
- Extraction.
- Installation paths.
- Runtime dependencies.
- Configuration creation.

Application startup

- Initialization.
- UI rendering.
- Resource loading.
- Background processes.
- Shutdown behavior.

Minecraft

- Version selection.
- Game installation.
- Library resolution.
- Asset loading.
- JVM arguments.
- Game startup.

Client functionality

- HUD.
- Settings.
- Keybindings.
- Bundled modifications.
- Cosmetics.
- Configuration persistence.

Network functionality

- Authentication.
- Update checks.
- Metadata retrieval.
- Downloads.
- External dependencies.
- Network failure handling.

Reliability

- Missing resources.
- Invalid configuration.
- Failed downloads.
- Application crashes.
- Unexpected shutdown.
- Repeated launches.

Do not report a test as passed unless it was actually executed.

Use these statuses:

- Passed.
- Failed.
- Not run.
- Blocked.

Document environmental blockers separately from actual application defects.

---

13. Git and development safety

Preserve development progress.

Before Git operations:

- Inspect the working tree.
- Identify existing user changes.
- Confirm the current branch.
- Verify the remote URL.
- Identify the intended push destination.

The expected repository is:

"https://github.com/ZaminMC/WingClient"

Never blindly assume the remote named "origin" is the correct destination. Verify it.

Commit policy

Commit completed logical changes as soon as their relevant checks pass.

Use short, specific commit messages.

Examples:

- "Add installer inventory"
- "Recover launcher resources"
- "Reconstruct update metadata handling"
- "Fix application initialization"
- "Add launcher build configuration"

Avoid exaggerated commit messages, essays, AI attribution, and unnecessary co-author trailers.

Push policy

Push completed work to the intended repository and branch when the repository workflow permits it.

Verify the remote state before claiming success.

Never:

- Force-push shared branches.
- Reset branches to remote state blindly.
- Delete unknown branches.
- Discard uncommitted work.
- Use destructive cleanup commands without explicit authorization.
- Rewrite published history unnecessarily.

Do not stage unrelated files.

Keep the original installer out of Git unless explicitly required and appropriate. Prefer the existing GitHub Release asset as the canonical reference artifact.

Never commit credentials, tokens, private keys, or authentication data.

---

14. Documentation

Maintain documentation that reflects actual discoveries.

Recommended files:

"reconnaissance/INVENTORY.md"

Complete inventory of the original application.

"reconnaissance/ARCHITECTURE.md"

Verified application architecture and component relationships.

"reconnaissance/DEPENDENCIES.md"

External and internal dependencies.

"reconnaissance/NETWORK.md"

Discovered network destinations and their purposes.

"documentation/PROGRESS.md"

Current development status and completed milestones.

"documentation/LIMITATIONS.md"

Unresolved components and incomplete functionality.

"documentation/DECISIONS.md"

Important engineering decisions and their reasoning.

"verification/COMPARISON.md"

Original-versus-reconstructed behavior comparison.

Do not create these files merely to satisfy a checklist. Add them when useful and maintain their accuracy.

Avoid duplicate documentation.

---

15. Scope control

Stay focused on the current reconstruction milestone.

Do not:

- Redesign the launcher prematurely.
- Introduce Wing branding before the reconstruction milestone.
- Add unrelated Minecraft features.
- Remove existing functionality without understanding it.
- Rewrite working subsystems without evidence.
- Modernize the entire technology stack unnecessarily.
- Introduce speculative backend infrastructure.
- Add unnecessary dependencies.
- Create abstractions for hypothetical future requirements.
- Reformat unrelated files.
- Replace unknown functionality with placeholders.
- Claim completeness based on partial decompilation.

If another issue is discovered, establish whether it affects the current task. Fix it only when the benefit is clear; otherwise document it separately.

---

16. Phase management

Wing development follows these major phases.

Phase 1 — Reconnaissance

Understand the installer, application components, technologies, dependencies, and architecture.

Phase 2 — Source reconstruction

Recover and reconstruct source code, resources, module structures, and interfaces.

Phase 3 — Build reconstruction

Recreate the build environment and packaging process.

Phase 4 — Functional equivalence

Build, install, launch, and compare the reconstructed application against the original.

Phase 5 — Wing transformation

Only after the reconstruction milestone:

- Introduce Wing branding.
- Redesign the launcher.
- Redesign the client interface.
- Implement Wing-specific functionality.
- Remove unwanted functionality.
- Replace or independently implement selected components.
- Establish Wing's own configuration and update systems.

Do not mix substantial Phase 5 work into Phases 1–4.

---

17. Completion reports

At the end of a task, report:

- Issue number and title, if applicable.
- What was investigated or changed.
- Important discoveries.
- Files affected.
- Build results.
- Tests performed.
- Commit and push status.
- Remaining limitations.

Keep reports concise and factual.

Do not claim that the original application has been reconstructed unless the required functionality has actually been verified.

---

18. Core engineering principle

Understand first. Reconstruct second. Verify third. Transform last.

Wing should not become a collection of unexplained binaries, incomplete decompilations, and speculative replacements.

The objective is a maintainable source project whose architecture and behavior are understood well enough to develop independently.

The original Badlion Client 4.5.12 is the reference.

The GitHub repository is the source of project code and development history.

GitHub Issues define and track project tasks.

GitHub Releases provide the original installer and published reference artifacts.

The reconstructed application is the foundation.

Wing is what comes after.

initial goal is to reconstruct 1:1 badlion after we will do substential changes.

---

19. AGENTS.md maintenance (every agent, every turn)

This document is continuously maintained as project knowledge, not a task diary. It must not go stale as development progresses.

Every agent working in this repository must:

1. Read this document at the beginning of every task (including resumed work and separate agent instances).
2. Review whether its information is still accurate against the current repository state.
3. Update it whenever repository architecture, development phases, engineering decisions, build instructions, workflows, conventions or important discoveries change.
4. Record newly established facts and important changes in the appropriate section.
5. Remove or correct obsolete instructions instead of leaving them to mislead later agents.
6. Update the "Last updated" date when the document's content is modified.
7. Update the "Last reviewed" date whenever the document has been reviewed, even if no content change was necessary. The two dates are separate on purpose: a review does not imply the content changed.
8. Use UTC dates in YYYY-MM-DD form.
9. Commit AGENTS.md updates alongside the work they belong to.

Make surgical updates. Preserve useful existing instructions. Do not rewrite the document on every turn and do not duplicate the progress dashboards or transient task state here - that belongs in documentation/PROGRESS.md and the generated progress system (tools/progress.py, docs/progress.json, docs/progress-badge.svg).

The progress system validates this metadata: tools/progress.py parses the dates above, reports days since update/review and the number of commits since the last update, and fails generation when the block is missing.

MANDATORY, EVERY TURN:

Before ending every task or agent turn, review AGENTS.md, update its Last reviewed date, incorporate any durable discoveries or changed instructions, and ensure the committed version reflects the current repository state. If nothing has changed except the review date, update only that metadata.