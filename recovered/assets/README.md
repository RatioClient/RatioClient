# Recovered window assets

Provenance for the launcher window resources copied from the original 4.5.12
extraction (`reference/asar/app/`, extracted from the released installer) into
`reconstructed/launcher/resources/`. The goal is the original window shell —
markup, stylesheets, and exactly the media those files reference — without
blob-copying the 41 MB runtime media tree into Git.

## Scope

The four window markup files and their css were copied, and the media set was
derived mechanically: every `url()` / `@import` target in the copied css plus
every `link`/`img`/`source` target in the copied markup, resolved relative to
the original layout and intersected with `asset-manifest.json`. All 66
css-referenced media files appear in the manifest; `favicon.webp` is referenced
directly by all four markup files. The `static/` tree layout is mirrored, so
the original relative paths (`./static/css/...`,
`../../static/media/...`) resolve unchanged under `resources/`; no path
rewrites were required.

Scripts (`app.js`, `chat.js`, `updater.js`, `static/js/*`) are not assets and
are not copied: the renderer and integration lanes own that JavaScript.

## Window markup

| file | original path | sha256 (16) | bytes | referenced-by |
| --- | --- | --- | --- | --- |
| `index.html` | `index.html` | `0f29775b3fcc58da…` | 522 | not loaded by original background.js (CRA dev entry); boot window in reconstructed src/main.ts |
| `app.html` | `app.html` | `31b029422d30800b…` | 8823 | background.js main window loadFile |
| `chat.html` | `chat.html` | `b8e0054a6a953a03…` | 9791 | background.js chat window loadFile |
| `updater.html` | `updater.html` | `9e644612c0f7cef7…` | 8645 | background.js boot/updater window loadFile |

Markup adaptations (kept minimal):

- `index.html`, `app.html`: the launcher-lane `<link rel="stylesheet"
  href="./renderer.css">` and `<script src="./renderer.js"></script>` tags are
  preserved in the copies so the reconstructed renderer slice keeps working
  alongside the original css. The original script tags (`app.js`,
  `static/js/main.a563641a.js`) are left in place; swapping them is the
  integration lane's decision. These two copies intentionally differ from the
  originals, so their table hashes identify the committed files; the untouched
  originals hash to `bb4538cf99dc80bb…` (439 bytes) and
  `c67e0a4300f017fa…` (8758 bytes) in the reference tree.
- `chat.html`, `updater.html`: byte-identical copies, no adaptation. The
  reconstructed launcher does not open these windows yet, and `renderer.js`
  does not distinguish them (`isBootWindow` checks only for `index.html`), so
  adding the tag would change their behavior rather than preserve it.

## Stylesheets

| file | original path | sha256 (16) | bytes | referenced-by |
| --- | --- | --- | --- | --- |
| `static/css/main.7efd2447.css` | `static/css/main.7efd2447.css` | `51412ca9bf397e87…` | 632124 | link rel=stylesheet in index.html, app.html, chat.html |
| `static/css/main.3a8b3213.css` | `static/css/main.3a8b3213.css` | `829cbc06d0abca5e…` | 809 | link rel=stylesheet in updater.html |

`static/css/main.7efd2447.css` pulls in 66 SVGs via relative
`url(../../static/media/...)` references; `static/css/main.3a8b3213.css`
(updater window reset) references none. `stylesheets/main.css` from the
reference tree is not copied — see the not-copied table.

## Media referenced by the windows

67 files, 685.4 KB total. All 66 css-referenced SVGs
appear in `asset-manifest.json` (verified by intersecting the resolved
references with the manifest entries). `favicon.webp` is referenced directly
by all four markup files and is not a webpack-emitted asset, so it is not in
the manifest.

| file | original path | sha256 (16) | bytes | referenced-by |
| --- | --- | --- | --- | --- |
| `static/media/3-columns.752b06bea81aba7a7134.svg` | `static/media/3-columns.752b06bea81aba7a7134.svg` | `89cce8b933f88794…` | 388 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/arrow-clockwise.743c0d4fbd2572ddd648.svg` | `static/media/arrow-clockwise.743c0d4fbd2572ddd648.svg` | `2a5cb2408fb21a1f…` | 325 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/arrow-counterclockwise.87a46318349be40f2910.svg` | `static/media/arrow-counterclockwise.87a46318349be40f2910.svg` | `7bfcc1980a07270d…` | 332 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/bg-color.6b65f7b48e8bc22a3fff.svg` | `static/media/bg-color.6b65f7b48e8bc22a3fff.svg` | `507cd4d9d8971053…` | 626 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/card-checklist.2859a66bcfa841320395.svg` | `static/media/card-checklist.2859a66bcfa841320395.svg` | `4b2c9bb6ea387ce0…` | 703 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/caret-right-fill.4173cda638fd6f0200ca.svg` | `static/media/caret-right-fill.4173cda638fd6f0200ca.svg` | `a00c19e820a89e35…` | 244 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/chat-square-quote.4a9fd2d2a70b2b5c6a80.svg` | `static/media/chat-square-quote.4a9fd2d2a70b2b5c6a80.svg` | `11c47cee8f35dd97…` | 708 | static/css/main.7efd2447.css url() (2 refs) |
| `static/media/check-circle-fill.0b9c18ec86f78e0186de.svg` | `static/media/check-circle-fill.0b9c18ec86f78e0186de.svg` | `cb43398c66b8d700…` | 341 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/chevron-down.545359f389ab23c1b197.svg` | `static/media/chevron-down.545359f389ab23c1b197.svg` | `7ab1bec29e2b5bd9…` | 266 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/close.a87afa475bc4e464e7b3.svg` | `static/media/close.a87afa475bc4e464e7b3.svg` | `5a175ff641ef196e…` | 610 | static/css/main.7efd2447.css url() (2 refs) |
| `static/media/code.4986f3680c6d6c6553cb.svg` | `static/media/code.4986f3680c6d6c6553cb.svg` | `211c00f3346febf8…` | 338 | static/css/main.7efd2447.css url() (3 refs) |
| `static/media/copy.3badc832b653c9706bd2.svg` | `static/media/copy.3badc832b653c9706bd2.svg` | `0a3485863690d441…` | 412 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/diagram-2.f2d65cfe6f79ce01eaf2.svg` | `static/media/diagram-2.f2d65cfe6f79ce01eaf2.svg` | `109ff72d5e4b8e6a…` | 782 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/download.325288f8e7b6b8c39557.svg` | `static/media/download.325288f8e7b6b8c39557.svg` | `86c52f355fde4b6a…` | 400 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/draggable-block-menu.5544845e4e37878ca327.svg` | `static/media/draggable-block-menu.5544845e4e37878ca327.svg` | `a5121e96bf62cab2…` | 344 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/dropdown-more.5dc91a6811ed6139b55a.svg` | `static/media/dropdown-more.5dc91a6811ed6139b55a.svg` | `e77cf0f54f059a2e…` | 1247 | static/css/main.7efd2447.css url() (1 refs) |
| `favicon.webp` | `favicon.webp` | `4403c4985b34ce97…` | 4458 | app.html, chat.html, index.html, updater.html (4 refs) |
| `static/media/figma.aecc794d31c06389052c.svg` | `static/media/figma.aecc794d31c06389052c.svg` | `73378f91ea562099…` | 1369 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/file-image.54657a52e32b5adda641.svg` | `static/media/file-image.54657a52e32b5adda641.svg` | `92c4290c559f1d68…` | 367 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/file-play.5ef00d908de83a91f88e.svg` | `static/media/file-play.5ef00d908de83a91f88e.svg` | `9bedca88aba6b11f…` | 325 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/filetype-gif.ad57d5cb24a3883a82d8.svg` | `static/media/filetype-gif.ad57d5cb24a3883a82d8.svg` | `6c82f677569cc824…` | 1051 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/font-color.3901a96ecf0cd2e950c6.svg` | `static/media/font-color.3901a96ecf0cd2e950c6.svg` | `babef7e0261f2d86…` | 223 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/font-family.02051f3c165f8479774b.svg` | `static/media/font-family.02051f3c165f8479774b.svg` | `6d11828a22f33344…` | 333 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/horizontal-rule.fa8be1e083d8cd1eadca.svg` | `static/media/horizontal-rule.fa8be1e083d8cd1eadca.svg` | `f2611cd6715b9e83…` | 348 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/indent.33f45c268349272cb230.svg` | `static/media/indent.33f45c268349272cb230.svg` | `9b11e20c64ddc404…` | 493 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/justify.350561b9bd7c94c1ef27.svg` | `static/media/justify.350561b9bd7c94c1ef27.svg` | `e3d375bb676b6eca…` | 390 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/link.26e24b3c1e3e0b986762.svg` | `static/media/link.26e24b3c1e3e0b986762.svg` | `dabc7da541e62bff…` | 376 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/list-ol.868adecaef4f8038c7a8.svg` | `static/media/list-ol.868adecaef4f8038c7a8.svg` | `03c2349bccb7b03d…` | 956 | static/css/main.7efd2447.css url() (2 refs) |
| `static/media/list-ul.f300c42c9bb0c37cee4d.svg` | `static/media/list-ul.f300c42c9bb0c37cee4d.svg` | `d6a7f4bab00e9f8b…` | 423 | static/css/main.7efd2447.css url() (2 refs) |
| `static/media/markdown.88b50539f6779859aa22.svg` | `static/media/markdown.88b50539f6779859aa22.svg` | `5082cb8fe7841265…` | 635 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/mic.f035bd1d9f2886f4fb52.svg` | `static/media/mic.f035bd1d9f2886f4fb52.svg` | `507b1f72b312bd2a…` | 379 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/outdent.cb1e7cf4c9708db6a053.svg` | `static/media/outdent.cb1e7cf4c9708db6a053.svg` | `b795c01fb22fb0ed…` | 479 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/paint-bucket.c84326d11a7431f391ba.svg` | `static/media/paint-bucket.c84326d11a7431f391ba.svg` | `407066eed87ad508…` | 1541 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/palette.0457b930183890842ee7.svg` | `static/media/palette.0457b930183890842ee7.svg` | `a72cd2c3b8e10756…` | 768 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/pencil-fill.bac5081fb1167fe07dee.svg` | `static/media/pencil-fill.bac5081fb1167fe07dee.svg` | `633b2c8d2ab0e736…` | 565 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/plus-slash-minus.eee934aa8db5da8d9727.svg` | `static/media/plus-slash-minus.eee934aa8db5da8d9727.svg` | `6e1f16e9e4ebe914…` | 360 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/plus.34c72edbb4021339aa20.svg` | `static/media/plus.34c72edbb4021339aa20.svg` | `cc33d03965240309…` | 221 | static/css/main.7efd2447.css url() (3 refs) |
| `static/media/prettier-error.11758017dbee7e149452.svg` | `static/media/prettier-error.11758017dbee7e149452.svg` | `0ed0d492dd53e66b…` | 1806 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/prettier.04f5f37fb2485a22b361.svg` | `static/media/prettier.04f5f37fb2485a22b361.svg` | `6c905155eb70c742…` | 1777 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/scissors.81c90a79bd5f50c34740.svg` | `static/media/scissors.81c90a79bd5f50c34740.svg` | `2ea487d5d8185131…` | 476 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/send.fc992e2bd4a926b73ee1.svg` | `static/media/send.fc992e2bd4a926b73ee1.svg` | `3616a21915555afa…` | 360 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/square-check.89eeafc325169a2e2846.svg` | `static/media/square-check.89eeafc325169a2e2846.svg` | `f45435612a0264f2…` | 435 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/sticky.779caf71b60c2b7a2a8b.svg` | `static/media/sticky.779caf71b60c2b7a2a8b.svg` | `35cbc445f4cfa322…` | 409 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/success-alt.9f68fb5ad4d1a7e0f7db.svg` | `static/media/success-alt.9f68fb5ad4d1a7e0f7db.svg` | `33b01110cd5fdb90…` | 253 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/success.442c9e03411ee92e3c3a.svg` | `static/media/success.442c9e03411ee92e3c3a.svg` | `e7e6caa5b6bfee3e…` | 256 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/table.84faa1ae685207ecaba5.svg` | `static/media/table.84faa1ae685207ecaba5.svg` | `5b3460979f608fd7…` | 347 | static/css/main.7efd2447.css url() (3 refs) |
| `static/media/text-center.2ac250c6918479aefb2e.svg` | `static/media/text-center.2ac250c6918479aefb2e.svg` | `3b97a1ce77692f04…` | 392 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/text-left.ceba973e74d05674c284.svg` | `static/media/text-left.ceba973e74d05674c284.svg` | `37eb3c079db98650…` | 388 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/text-paragraph.d43b4a3551a5fd2382fc.svg` | `static/media/text-paragraph.d43b4a3551a5fd2382fc.svg` | `f17ec370a44aad11…` | 393 | static/css/main.7efd2447.css url() (2 refs) |
| `static/media/text-right.c19b6fbc93cfc1ba548f.svg` | `static/media/text-right.c19b6fbc93cfc1ba548f.svg` | `69b7b3bf05f85c52…` | 391 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/trash.bd8adea2e06b4e820916.svg` | `static/media/trash.bd8adea2e06b4e820916.svg` | `e93c6b1b85a98c06…` | 546 | static/css/main.7efd2447.css url() (2 refs) |
| `static/media/tweet.6b260be7c9f07845d77c.svg` | `static/media/tweet.6b260be7c9f07845d77c.svg` | `9fbf15645758321f…` | 616 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/type-bold.d35d70c1617552379440.svg` | `static/media/type-bold.d35d70c1617552379440.svg` | `1f17e5dab0c40125…` | 446 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/type-h1.e090cf9e7ad66c1732fe.svg` | `static/media/type-h1.e090cf9e7ad66c1732fe.svg` | `83dd5e3b3a624a28…` | 258 | static/css/main.7efd2447.css url() (2 refs) |
| `static/media/type-h2.714c8beca0b06625515e.svg` | `static/media/type-h2.714c8beca0b06625515e.svg` | `bb6b6d69ec36e4d3…` | 458 | static/css/main.7efd2447.css url() (2 refs) |
| `static/media/type-h3.11973082b88efb1d2d95.svg` | `static/media/type-h3.11973082b88efb1d2d95.svg` | `27eb870ef6f0622e…` | 622 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/type-h4.f59000a779ecec6af1b1.svg` | `static/media/type-h4.f59000a779ecec6af1b1.svg` | `b9ba31db4076484e…` | 304 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/type-h5.50836bff359a623f15a8.svg` | `static/media/type-h5.50836bff359a623f15a8.svg` | `f6d2d205b3e8b094…` | 595 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/type-h6.dccaa4b971b2a3693155.svg` | `static/media/type-h6.dccaa4b971b2a3693155.svg` | `34dc2c461972a11e…` | 1111 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/type-italic.6d77581fa1fa24f43d94.svg` | `static/media/type-italic.6d77581fa1fa24f43d94.svg` | `f9cdcec58eee1675…` | 327 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/type-strikethrough.efdbbf7793312bbd342d.svg` | `static/media/type-strikethrough.efdbbf7793312bbd342d.svg` | `ea22e2f6c2e131d8…` | 555 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/type-subscript.1f0f9489ed265a98e8a1.svg` | `static/media/type-subscript.1f0f9489ed265a98e8a1.svg` | `84ecc6bbd97a00b4…` | 725 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/type-superscript.8f2b76122110388d9612.svg` | `static/media/type-superscript.8f2b76122110388d9612.svg` | `fd5795bcbf2d25cf…` | 717 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/type-underline.cc385ad05667bc0872ee.svg` | `static/media/type-underline.cc385ad05667bc0872ee.svg` | `9639e1cd0d346d18…` | 310 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/upload.4d70e53c7b91ca5402bb.svg` | `static/media/upload.4d70e53c7b91ca5402bb.svg` | `0365f49cb7e42f2d…` | 397 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/user.65db7e8569bcafd78ad3.svg` | `static/media/user.65db7e8569bcafd78ad3.svg` | `085d4653c31a103a…` | 544 | static/css/main.7efd2447.css url() (1 refs) |
| `static/media/youtube.57b8a911d35691a85148.svg` | `static/media/youtube.57b8a911d35691a85148.svg` | `42d173dd1e4d4c51…` | 900 | static/css/main.7efd2447.css url() (1 refs) |

## Not copied

Everything else under `reference/asar/app/`, partitioned with the copied set
(counts and bytes verified against the full tree):

| category | files | bytes | reason |
| --- | --- | --- | --- |
| `static/media/` unreferenced | 47 | 41951623 | loaded at runtime by the React bundle (react-player preview videos, gifs, ttf fonts, unused icons); no markup/css reference |
| `static/js/` bundles and chunks | 18 | 9997341 | renderer bundle scope, not html/css media |
| root scripts (`app.js`, `chat.js`, `updater.js`, `background.js`, `preload.js`, `webview-preload.js`, `child-process.js`) | 7 | 121751 | process/bootstrap JavaScript owned by the launcher and renderer lanes |
| `stylesheets/main.css` | 1 | 273 | zero references found anywhere in the asar (orphan build leftover); inventoried only |
| window icons (`icon.png`, `icon.ico`, `64x64.png`, `large/`, `small/`) | 17 | 260236 | set by the Electron main process for windows/taskbar, not referenced by window markup |
| build/web metadata (`asset-manifest.json`, `robots.txt`, `sitemap.xml`) | 3 | 11999 | CRA build catalog used here as analysis input; web leftovers, no runtime reference |

Totals: 73 files / 701806 bytes copied,
93 files / 52343223 bytes not copied
(reference tree: 166 files, 53045029 bytes).

## Verification

`scripts/asset_reference_check.py` re-parses the copied markup and css,
resolves every referenced path (excluding script sources, which belong to the
renderer/integration lanes), and asserts each one exists under
`reconstructed/launcher/resources/`.
