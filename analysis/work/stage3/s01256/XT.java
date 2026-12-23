package net.badlion.a;
import mc.*;

public enum XT {
   OVERWORLD(0, LC.cW("Overworld")),
   NETHER(-1, LC.cW("Nether")),
   END(1, LC.cW("End")),
   UNKNOWN(Integer.MIN_VALUE, LC.cW("Unknown"));

   private final int id;
   private final String display;

   private XT(int var3, String var4) {
      this.id = var3;
      this.display = var4;
   }

   public int getId() {
      return this.id;
   }

   public String getDisplay() {
      return LC.translate(this.display);
   }

   public static XT fromMinecraftId(int var0) {
      switch (var0) {
         case -1:
            return NETHER;
         case 0:
            return OVERWORLD;
         case 1:
            return END;
         default:
            return UNKNOWN;
      }
   }

   public static XT fromMinecraftId(String var0) {
      switch (var0) {
         case "overworld":
            return OVERWORLD;
         case "the_nether":
            return NETHER;
         case "the_end":
            return END;
         default:
            return UNKNOWN;
      }
   }
}
