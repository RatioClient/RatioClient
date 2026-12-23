package net.badlion.clientcommon.mods.render.keystrokes.animations;
import mc.*;

import net.badlion.a.LC;

public enum b {
   SYNCED(LC.cW("Synced")),
   STACKED(LC.cW("Stacked"));

   private final String name;

   private b(String var3) {
      this.name = var3;
   }

   public String getName() {
      return LC.translate(this.name);
   }
}
