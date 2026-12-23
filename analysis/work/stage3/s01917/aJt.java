package net.badlion.a;
import mc.*;

public enum aJt {
   DEFAULT(LC.cW("Default"), "default", gP.wS),
   SUPERFLAT(LC.cW("Superflat"), "flat", gP.wW),
   LARGE_BIOMES(LC.cW("Large Biomes"), "largeBiomes", gP.wV),
   AMPLIFIED(LC.cW("AMPLIFIED"), "amplified", gP.wU),
   CUSTOMIZED(LC.cW("Customized"), "customized", gP.wT);

   private final String name;
   private final String mcName;
   private final gN iconLocation;

   private aJt(String var3, String var4, gN var5) {
      this.name = var3;
      this.mcName = var4;
      this.iconLocation = var5;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public String getMcName() {
      return this.mcName;
   }

   public gN getIconLocation() {
      return this.iconLocation;
   }

   public static aJt getTypeFromMcName(String var0) {
      for (aJt var4 : values()) {
         if (var0.equals(var4.mcName)) {
            return var4;
         }
      }

      return DEFAULT;
   }
}
