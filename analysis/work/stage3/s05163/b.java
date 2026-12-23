package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing;
import mc.*;

import net.badlion.a.LC;

public enum b {
   EXCLAMATION_MARK(LC.cW("Exclamation Marker")),
   NUMBERS(LC.cW("Distance Marker"));

   private final String name;

   private b(String var3) {
      this.name = var3;
   }

   public String getName() {
      return LC.translate(this.name);
   }
}
