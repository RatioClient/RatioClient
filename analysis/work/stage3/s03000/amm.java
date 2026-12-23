package net.badlion.a;
import mc.*;

public enum amm {
   PARTICLES(LC.cW("Particles")),
   LINE(LC.cW("Lines")),
   ARROW(LC.cW("Arrows")),
   LINE_DASHED(LC.cW("Dashed Lines")),
   ARROW_DASHED(LC.cW("Dashed Arrows")),
   NONE(LC.cW("Disabled"));

   private final String displayName;

   private amm(String var3) {
      this.displayName = var3;
   }

   public String getDisplayName() {
      return LC.translate(this.displayName);
   }
}
