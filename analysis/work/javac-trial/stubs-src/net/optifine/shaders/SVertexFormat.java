package net.optifine.shaders;

import mc.bmu;

// Compile-surface stub for OptiFine's net.optifine.shaders.SVertexFormat
// (1.8.9): the real class ships in the OptiFine jar at runtime. Signatures
// follow the call surface verified against the original bms bytecode:
// makeDefVertexFormatBlock() / makeDefVertexFormatItem() are NO-ARG and
// return mc.bmu (VertexFormat); copy/duplicate/setDefBakedFormat take bmu.
public class SVertexFormat {
   public static bmu makeDefVertexFormatBlock() { return null; }
   public static bmu makeDefVertexFormatItem() { return null; }
   public static void setDefBakedFormat(bmu vf) {}
   public static bmu copy(bmu src, bmu dst) { return dst; }
   public static bmu duplicate(bmu src) { return src; }
}
