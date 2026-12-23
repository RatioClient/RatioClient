# External libraries (exact versions from BLClient.json manifest)

These 50 jars are the exact external dependencies declared by the original
Badlion Client 3.x `BLClient.json` for Minecraft 1.8.9. They were fetched from
Maven Central / Mojang libraries and are required to compile the reconstructed
`reconstructed/java-client` sources:

```
javac -cp "analysis/work/mc-relocated-dat/mc-1.8.9-dat-relocated.jar:analysis/out/client/BLClient-1.8.9.decrypted.zip:analysis/out/client/BLClient-1.8.9-bin.decrypted.zip:third-party/libs/*" ...
```

Notes:
- `mc-1.8.9-dat-relocated.jar` (in `analysis/work/mc-relocated-dat/`) is the
  Badlion-patched (dat) 1.8.9 client relocated to the `mc/` package with the
  vanilla jar filling classes the dat variant lacks. Built with the repo's
  ASM-based `RelocateMcJar` tool (dat as PRIMARY, vanilla as override).
- NOT included (unobtainable from Maven):
  - OptiFine 1.8.9 HD U M5 (installer-only distribution) - blocks net.optifine.* refs in Config.java/ConnectedTextures.java
  - net.badlion:odinwrapper-0.1.2 (private, unpublished) - blocks net.badlion.odin.* refs
  - jcefmaven native binaries (me.friwi.jcefmaven) - blocks the 3 cef classes
