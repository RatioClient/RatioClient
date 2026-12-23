# Wing Client

Wing is an independent personal project that reconstructs **Badlion Client 4.5.12** into a maintainable, independently buildable source project. The original application is the reference implementation: the current milestone is a faithful reconstruction, and Wing-specific development begins only after it.

[![Reconstruction progress](https://zaminmc.github.io/WingClient/progress-badge.svg)](https://zaminmc.github.io/WingClient/progress.html)
[![Verify](https://github.com/ZaminMC/WingClient/actions/workflows/verify.yml/badge.svg?branch=integration)](https://github.com/ZaminMC/WingClient/actions/workflows/verify.yml?query=branch%3Aintegration)
[![Progress deployment](https://github.com/ZaminMC/WingClient/actions/workflows/progress.yml/badge.svg?branch=integration)](https://github.com/ZaminMC/WingClient/actions/workflows/progress.yml?query=branch%3Aintegration)

## Status

**Stage: reconstruction.** The launcher shell, renderer application, gRPC protocol layer, native-core bridge and the cross-package contract suite are reconstructed and exercised by executed test suites; CI gates every push to `integration`. Flows that depend on not-yet-reconstructed components (the Microsoft token exchange below the OAuth windows, launch execution inside the native core, live backend transport) reject with explicit errors instead of faking behavior. The reconstructed application cannot yet be packaged and run end-to-end; unresolved components are documented in [LIMITATIONS.md](documentation/LIMITATIONS.md).

Reconstruction progress is tracked from an evidence-backed component inventory in which every tracked repository file is claimed by exactly one component:

- [Progress dashboard](https://zaminmc.github.io/WingClient/progress.html) — per-component recovery, implementation and verification states with evidence links, executed test results per package, outstanding and blocked work.
- [Progress history](https://zaminmc.github.io/WingClient/history.html) — dated snapshots keyed to commits.

The percentage counts the engineering components whose implementation is reconstructed and whose verification is an executed check. It never uses LOC, file counts or commit counts as proxies; full measurement definitions are on the dashboard.

## Objectives

1. Reconstruct the original Badlion Client 4.5.12 application from the published installer.
2. Understand its architecture, dependencies, and update infrastructure.
3. Produce a source project that builds independently and reproduces the original behavior.
4. Only after the reconstruction milestone: implement Wing-specific changes.

## Architecture

The original client is an Electron shell that drives a Windows native core and a runtime-downloaded Java client. The verified component relationships, boot flow and full IPC surface are documented in [reconnaissance/ARCHITECTURE.md](reconnaissance/ARCHITECTURE.md):

- The Electron main process manages the main UI, updater gate and chat windows over a whitelisted IPC bridge and drives the update system (`client-updates.badlion.net`).
- A forked child process hosts the native `launcher.node` (C++ N-API core): Minecraft launch workers, Java management and gRPC stubs.
- The Minecraft JVM process runs the Java client (`net.badlion.client.*`) with JNI bridges for rendering and a JVM TI agent.
- Launcher and backend communicate over gRPC; the recovered service definitions are the contract source for the reconstructed protocol layer.

## Reference artifact

The original installer is preserved as a GitHub release asset and is not stored in the source tree:

- Release: [`V4.5.12`](https://github.com/ZaminMC/WingClient/releases/tag/V4.5.12)
- Asset: `Badlion.Client.Setup.4.5.12.exe` (155,026,640 bytes)
- SHA-256: `2ad2ab5c346b84bcb66ac319a2b40644c4288e528e89948079708239d65440ce`
- PE version metadata: `ProductName = Badlion Client`, `FileVersion = 4.5.12`

## Repository layout

```
reconnaissance/   Installer, architecture, network and renderer findings
recovered/        Recovered source and resources (provenance documented)
reconstructed/    Reconstructed buildable source: grpc, launcher, native-core, renderer, e2e
scripts/          Extraction and analysis tooling
tools/            Progress tracker: component inventory, generator, verification manifest
docs/             Progress dashboards (GitHub Pages) and generated site data
documentation/    Progress, limitations, engineering decisions
```

## Documentation

| Document | Contents |
| --- | --- |
| [Progress dashboard](https://zaminmc.github.io/WingClient/progress.html) | Live reconstruction progress with per-component evidence links |
| [Progress history](https://zaminmc.github.io/WingClient/history.html) | Dated progress snapshots keyed to commits |
| [reconnaissance/INVENTORY.md](reconnaissance/INVENTORY.md) | Complete inventory of the original application |
| [reconnaissance/ARCHITECTURE.md](reconnaissance/ARCHITECTURE.md) | Verified component relationships and IPC surface |
| [reconnaissance/NETWORK.md](reconnaissance/NETWORK.md) | Discovered network destinations and update-system behavior |
| [documentation/PROGRESS.md](documentation/PROGRESS.md) | Narrative status: completed milestones, current focus, blockers |
| [documentation/LIMITATIONS.md](documentation/LIMITATIONS.md) | Unresolved components and incomplete functionality |
| [documentation/DECISIONS.md](documentation/DECISIONS.md) | Engineering decisions and their reasoning |

## Development

Reconstructed packages (standalone Node.js / TypeScript projects):

- `reconstructed/grpc` — protocol layer over the recovered service definitions.
- `reconstructed/launcher` — Electron main process, preload bridge, window and OAuth surface.
- `reconstructed/native-core` — native bridge host, streams/auth/broker surface.
- `reconstructed/renderer` — recovered UI application (zero-dependency test harness).
- `reconstructed/e2e` — cross-package contract suite.

Verified commands (the CI workflow executes exactly these):

```
npm ci --prefix reconstructed/<package>      # packages with a lockfile
npm test --prefix reconstructed/<package>    # all five packages
npm run typecheck --prefix reconstructed/grpc    # and launcher, native-core
python3 scripts/verify_integration.py        # full lane ancestry + suite gate
```

The e2e suite builds its sibling packages from source first; see `.github/workflows/verify.yml` for the exact sequence.

CI workflows:

- **Verify** — package type-checks and test suites plus the lane ancestry gate, on every push. This is the repository's build and test status.
- **Progress** — executes the suites, regenerates the progress data and badge, records the history ledger and deploys the dashboards to GitHub Pages from `integration`.

The dashboards and the progress badge are generated deterministically by `tools/progress.py` from `tools/component_inventory.json` and `tools/verification.json`; the history ledger is `tools/history.json`. Regenerate locally with `python3 tools/progress.py`.

Development branches are merged into `integration`; the dashboards and progress badge deploy from it.

## Issues

The GitHub issue tracker is the project's task list: [Issues](https://github.com/ZaminMC/WingClient/issues). Templates are provided for bug reports, build problems, and reconstruction findings.

## Acknowledgements

[Badlion Client](https://www.badlion.net/) 4.5.12 is the reference implementation; the original installer is preserved as a release asset and all recovered material documents its provenance. Wing is an independent personal project, not affiliated with or endorsed by the Badlion Client developers. No license has been published yet.
