package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

@Deprecated
public class gD {
   @aBP
   private boolean adjustable = true;
   @aBP
   private Map<String, gD.a> lockedMods = new HashMap<>();
   @aBP
   private Map<String, gD.a> snappedMods = new HashMap<>();

   public Map<String, gD.a> nc() {
      return this.snappedMods;
   }

   public Map<String, gD.a> nd() {
      return this.lockedMods;
   }

   public static enum a {
      TOP(false, true, 0.0),
      LEFT(true, false, 0.0),
      RIGHT(true, false, 1.0),
      BOTTOM(false, true, 1.0),
      CENTER_HORIZONTAL(false, true, 0.5),
      CENTER_VERTICAL(true, false, 0.5),
      NONE(false, false, 0.0);

      public boolean x;
      public boolean y;
      public double sizeMult;

      private a(boolean var3, boolean var4, double var5) {
         this.x = var3;
         this.y = var4;
         this.sizeMult = var5;
      }
   }
}
