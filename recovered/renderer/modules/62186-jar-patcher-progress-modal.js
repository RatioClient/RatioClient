/**
 * Recovered module 62186 — jar-patcher progress modal.
 * Source: app/static/js/main.a563641a.js (Badlion Client 4.5.12), webpack module 62186.
 *
 * Evidence:
 * - Imports 34205 (phase tables) and 65094 (jar-update controller); registers
 *   its callbacks through 65094's exports `sz` (progress) and `v` (reset), so
 *   this component is the consumer behind the "jar-patcher" modal shown by
 *   `showModal("jar-patcher")` in the checkForJarUpdates flow.
 * - The progress-bar math walks `34205.C` phases in declaration order and
 *   applies the `repeated: 3` multiplier of the `patchFiles` phase once per
 *   already-completed file (`completedFiles` starts with "BLClient.jar").
 * - Phase labels are rendered rotated (-45deg) above tick marks; the current
 *   phase label is highlighted gold (`colorDark: "gold"`).
 *
 * Provenance: manually de-minified. String literals, numeric constants and
 * control flow are unchanged; identifier names are evidence-based, `m_` marks
 * unverified names. React module (50016) param renamed `react` from
 * createElement/useState/useEffect usage.
 */
var webpackModule62186 = {
  62186: (e, t, n) => {
    "use strict";
    n.a(e, (async (e, r) => {
      try {
        n.d(t, { A: () => JarPatcherModal });
        var react = n(50016);
        var ui = n(82998);
        var phases = n(34205);
        var jarUpdateController = n(65094);
        var l = e([jarUpdateController]);
        jarUpdateController = (l.then ? (await l)() : l)[0];
        const resetState = { message: "", progressBar: 0, step: "", progressStep: "baseCheck" };
        const JarPatcherModal = () => {
          const [state, setState] = (0, react.useState)({
            ...resetState,
            completedParentSteps: [],
            completedSubSteps: [],
            completedFiles: ["BLClient.jar"],
          });
          (0, react.useEffect)(() => {
            (0, jarUpdateController.sz)(onProgress);
            (0, jarUpdateController.v)(resetProgress);
          }, []);
          const resetProgress = () => {
            setState({
              ...resetState,
              completedParentSteps: [],
              completedSubSteps: [],
              completedFiles: ["BLClient.jar"],
            });
          };
          const onProgress = (message, patcherState, fileName) => {
            const phase = phases.S[patcherState];
            const subSteps = [...state.completedSubSteps];
            const parentSteps = [...state.completedParentSteps];
            const files = [...state.completedFiles];
            if (fileName && !files.includes(fileName)) {
              files.push(fileName);
              for (let e = 0; e < phases.C[phase].types.length; e += 1) {
                const t = subSteps.indexOf(phases.C[phase].types[e]);
                -1 !== t && subSteps.splice(t, 1);
              }
            }
            let progressBar;
            if (subSteps.includes(patcherState)) {
              progressBar = state.progressBar;
            } else {
              const phaseKeys = Object.keys(phases.C);
              const phaseCount = phaseKeys.length - 1;
              const perPhaseShare = 1 / phaseCount;
              const phaseIndex = phaseKeys.indexOf(phase) / phaseCount;
              const repeats = phases.C[phase].repeated || 1;
              const types = phases.C[phase].types;
              const totalSteps = types.length * repeats;
              const typeIndex = types.indexOf(patcherState);
              let fileOffset = 0;
              files.length > 1 && (fileOffset = (files.length - 1) * types.length);
              progressBar = 100 * (phaseIndex + (typeIndex + fileOffset) / totalSteps * perPhaseShare);
            }
            if (subSteps.includes(patcherState) || subSteps.push(patcherState), !parentSteps.includes(phase)) {
              const phaseKeys = Object.keys(phases.C);
              for (let t = 0; t < phaseKeys.length && phaseKeys[t] !== phase; t += 1)
                parentSteps.includes(phaseKeys[t]) || parentSteps.push(phaseKeys[t]);
              parentSteps.push(phase);
            }
            setState({
              message,
              step: patcherState,
              progressStep: phase,
              progressBar,
              completedSubSteps: subSteps,
              completedParentSteps: parentSteps,
              completedFiles: files,
            });
          };
          return react.createElement(
            ui.Block,
            { p: "lg" },
            react.createElement(
              ui.Flex,
              { fontSize: "xs", mt: "md" },
              Object.keys(phases.C).map((phaseKey) =>
                react.createElement(
                  ui.Block,
                  { key: phaseKey, flexGrow: !0, width: `${Number(100 / Object.keys(phases.C).length)}%` },
                  react.createElement(
                    ui.Block,
                    {
                      height: "fit-content",
                      textAlign: "center",
                      colorDark: state.completedParentSteps.includes(phaseKey) ? "blue" : "white",
                      transform: "rotate(-45deg)",
                      maxWidth: "50px",
                      css: "\n                word-wrap: normal;\n                margin-left: 20%;\n              ",
                    },
                    phases.C[phaseKey].label
                  ),
                  react.createElement(
                    ui.Block,
                    {
                      height: "30px",
                      width: "4px",
                      circle: !0,
                      backgroundColorDark: state.completedParentSteps.includes(phaseKey) ? "blue" : "white",
                      mt: "md",
                      css: "\n                margin-left: 47%;\n              ",
                    }
                  )
                )
              )
            ),
            react.createElement(
              ui.Block,
              { circle: !0, height: "8px", backgroundColorDark: "white", mt: "-sm", width: "89.45%", mx: "auto" },
              react.createElement(
                ui.Block,
                {
                  circle: !0,
                  height: "8px",
                  backgroundColorDark: "blue",
                  transition: "background-color 200ms linear",
                  width: `${state.progressBar}%`,
                }
              )
            ),
            react.createElement(
              ui.Flex,
              { mt: "lg", display: state.message ? "flex" : "none", sm: 12, mx: "auto" },
              react.createElement(
                ui.Block,
                { colorDark: "gold", fontWeight: "semibold", mr: "md" },
                phases.C[state.progressStep].label,
                ":"
              ),
              react.createElement(
                ui.Block,
                { css: "word-break: break-all;", maxWidth: "500px" },
                state.message
              )
            )
          );
        };
        r();
      } catch (u) {
        r(u);
      }
    }));
  },
};
