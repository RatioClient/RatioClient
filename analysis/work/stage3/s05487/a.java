package net.badlion.clientcommon.mods.render.crosshair;
import mc.*;

import net.badlion.a.LC;

public enum a {
   CUSTOM(LC.cW("Custom")),
   PRESET(LC.cW("Preset")),
   CANVAS(LC.cW("Canvas"));

   final String niceName;

   private a(String var3) {
      this.niceName = var3;
   }

   public boolean isPreset() {
      return this == PRESET;
   }

   @Override
   public String toString() {
      return LC.translate(this.niceName);
   }
}
