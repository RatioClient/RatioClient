#!/usr/bin/env python3
"""Produce the round-3 recovered/renderer/modules files.

Each file is the prettier-formatted module entry from the scratch directory
(reference/renderer-scratch/extracted/<id>.formatted.js), wrapper variable
renamed to the established webpackModule<id> form, prepended with a short
JSDoc header in the style of the existing recovered files. The detailed
per-module annotations live in recovered/renderer/README.md (Round-3
section). Formatting never touches literals; renderer_verify.py re-checks
the literal sequence and number multiset against the original bundle.
"""

import os
import subprocess
import sys

REPO = os.path.dirname(os.path.dirname(os.path.abspath(__file__)))
SCRATCH = os.path.join(REPO, "reference", "renderer-scratch", "extracted")
MODULES = os.path.join(REPO, "recovered", "renderer", "modules")

# (id, slug, header lines after the first)
MODULES_20 = [
    (10194, "launcher-banner", [
        "Launcher banner and play-section shell. Exports A (the component) and Q",
        "(numeric BLC version enum {BLC2:2, BLC3:3, BLC4:4}). The banner <video>",
        "elements are constructed here (offsets 1831105 fallback pair, 1833205",
        "carousel map) with the launcher_play_animation display toggling, the",
        "window-focus/minecraft_start/minecraft_stop receive pair, the RUNNING",
        "persist effect and the minecraft-running-modal toggle gate. Reconstructed",
        "as plain DOM in reconstructed/renderer/src/banner.js.",
    ]),
    (82998, "ui-kit-barrel", [
        "UI-kit re-export barrel (function-form declaration at offset 5511621):",
        "Object.defineProperty getters re-exporting DarkModal, DarkBox, Block, Flex,",
        "Heading, Button, Icon, Alert, Accordion, AffiliateProgramBanner and the",
        "other kit components from their dep modules (3671..14020). No component",
        "bodies live here.",
    ]),
    (71039, "jar-patcher-modal", [
        "Jar-patcher modal (DarkModal name \"jar-patcher\", offset 1766494 for the",
        "premium banner video): \"Update Available\" title, Minecraft Version line,",
        "the hideJarPatcherModal checkbox (client_hide_jar_patching) and the",
        "store.badlion.net premium link with the JarPatcher utm parameters.",
    ]),
    (57141, "home-data-slice", [
        "Premium home data slice: HOME_DATA_REQUEST/ERROR/SUCCESS types, the OO",
        "thunk calling BL.grpc.premium.Home.getData({exclude_blogs: true}), the cd",
        "selector (e.premium.home), the AQ reducer with default state",
        "{requesting: false, error: \"\", news: [], recent: [], active_banners: []}",
        "and the ZJ numeric button-type enum {MICRO:0, SUB:1, OTHER:2}.",
    ]),
    (11006, "launch-container-barrel", [
        "Launch-container re-export barrel: F5 -> 34380.A (version select),",
        "Nu -> 55928.A (play panel), Y9 -> 10194.A (banner).",
    ]),
    (92451, "banner-arrow", [
        "Carousel prev/next arrow presenter: a positioned Block with the",
        "storeLeftArrow/storeRightArrow 60px kit icons, fill rgba(70,70,70,1),",
        "hover scale 1.2.",
    ]),
    (92593, "banner-dot", [
        "Carousel dot indicator: 70px x 6px rounded bar, active color",
        "var(--launcher-accent-colour, #1dc3ff), inactive #464646, scaleY(1.5)",
        "when active.",
    ]),
    (4201, "launch-status-dropdown", [
        "Launch-container status dropdown (click-outside handling, getDropdown",
        "selector, 81839 background-patching selectors j9/A$/tU). One of the",
        "isBLCLaunchedOnBoot-adjacent surfaces; its menu items drive the",
        "jar-patcher and update modals.",
    ]),
    (55928, "play-panel", [
        "Play panel (11006 Nu): wires the launch orchestrator (63016), closeClient",
        "(7643), presence selectors (81839) and the updater slice (69448); one of",
        "the setAdditionalArgs call sites (memory/args from 44743 defaults).",
    ]),
    (34380, "version-select", [
        "Version select (11006 F5): fetches the version list via",
        "invokeLaunchAppMethod(\"getAvailableVersions\"), gates on the isTester",
        "selector, defaults to module 56492's \"1.8.9\".",
    ]),
    (26463, "version-compare", [
        "Version utilities: gn comparator (prefix-dash check then numeric",
        "localeCompare with caseFirst \"upper\"), W5 text truncation, Bx color hex.",
        "Reconstructed in reconstructed/renderer/src/server-list.js.",
    ]),
    (18755, "quick-launch-error-tables", [
        "Quick-launch error tables: s (12 server-error strings incl.",
        "VERSION_DOES_NOT_EXIST / BLC3_IN_USE) and r (4 icon-error \"will use",
        "placeholder image.\" strings). Rendered by the 15174 modal as",
        "table[code] || code; reconstructed in src/server-list.js.",
    ]),
    (81839, "presence-actions", [
        "Presence/status slice: $4 enum {IDLE, PATCHING, LAUNCHING, RUNNING}, the",
        "MINECRAFT_* action types and creators (RC launchCancelled, hu minecraft-",
        "Start, Vw minecraftStop, nV launching, Ts/Bj patching, background-patch",
        "set), the e.minecraft selectors and the reducer default. Reconstructed in",
        "src/broker-events.js.",
    ]),
    (32777, "error-message-table", [
        "Server error-message table (export A): ERR_CANT_PARSE and",
        "ERR_CANT_CONTACT_MOJANG among ~50 codes; consumed by the register modal",
        "(63293) and reconstructed in src/accounts.js.",
    ]),
    (36916, "version-slice-barrel", [
        "Version-slice re-export barrel: Bn/Kq/Pg from 73891 and CA/HF/QL/su/tn",
        "from 68462 (the selectors and version actions used by the slot components",
        "40703/86376/94523 and the version select 34380).",
    ]),
    (10050, "modal-actions", [
        "Modal redux actions: showModal/hideModal/clearModals dispatching",
        "UI_MODAL_SHOW/HIDE/CLEAR (type strings from module 76315).",
    ]),
    (25073, "modal-reducer", [
        "Modal reducer (ModalState = []): UI_MODAL_SHOW prepends and dedupes,",
        "UI_MODAL_HIDE removes, UI_MODAL_CLEAR empties - a modal stack, matching",
        "the showModal/hideModal(name) call sites across the recovered components.",
    ]),
    (14563, "auth-selectors", [
        "Auth/account selectors: getJwt, getMicrosoftJWT, getUuid, getUsername,",
        "getPermissions, hasPermission, the role flags (isPremium, isTester,",
        "isInsider, isNDATester, isPartner, isStoreAdmin, isSocial, isPremiumPlus),",
        "hasBlc2/3/4Access, getBirthdateError, getSsoTokens. The reconstructed",
        "surfaces take jwt/microsoftJwt through controller options pending a store.",
    ]),
    (36863, "minecraft-status-actions", [
        "Parallel minecraft status action creators (minecraftPatchingStarted/Failed",
        "/Launching/Started/Stopped) mapping to ClientLauncherState values",
        "(module 91633) and the 96176 action-type table; complements 81839.",
    ]),
    (55799, "bl-utils-barrel", [
        "BL/utils barrel: the BL gRPC namespace, jsonStorage (64294 singleton),",
        "RunAsType, currency, browser/OS detection, popupCenter,",
        "prettyTimestamp, secsToDigital/timeToDigital, camelToUnderscore - the",
        "module every recovered component imports jsonStorage and BL through.",
    ]),
]


def main():
    written = []
    for mid, slug, header_lines in MODULES_20:
        src = os.path.join(SCRATCH, "%d.formatted.js" % mid)
        if not os.path.exists(src):
            print("missing scratch file for %d; run renderer_format.py first" % mid)
            return 1
        body = open(src, encoding="utf-8").read()
        wrapper = "var __wm = {"
        if wrapper in body:
            body = body.replace(wrapper, "var webpackModule%d = {" % mid, 1)
        header = "/**\n * Recovery of module %d (main.a563641a.js) - formatted copy.\n" % mid
        for line in header_lines:
            header += " * %s\n" % line
        header += " */\n"
        dest = os.path.join(MODULES, "%d-%s.js" % (mid, slug))
        with open(dest, "w", encoding="utf-8") as fh:
            fh.write(header + body)
        written.append(dest)
    for dest in written:
        proc = subprocess.run(["node", "--check", dest], capture_output=True, text=True)
        if proc.returncode != 0:
            print("SYNTAX FAIL %s: %s" % (dest, proc.stderr[:200]))
            return 1
    print("wrote %d module files, all pass node --check" % len(written))
    return 0


if __name__ == "__main__":
    sys.exit(main())
