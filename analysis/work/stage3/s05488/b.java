package net.badlion.clientcommon.mods.render.crosshair;
import mc.*;

import net.badlion.a.LC;

public enum b {
   AUTO(LC.cW("Auto")),
   SMALL(LC.cW("Small")),
   MEDIUM(LC.cW("Medium")),
   LARGE(LC.cW("Large"));

   final String niceName;

   private b(String var3) {
      this.niceName = var3;
   }

   @Override
   public String toString() {
      return LC.translate(this.niceName);
   }
}
