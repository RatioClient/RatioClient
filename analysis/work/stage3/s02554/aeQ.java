package net.badlion.a;
import mc.*;

import java.util.Locale;

public enum aeQ {
   ATTACK("sword.png"),
   DEFEND("shield.png"),
   LOOT("chest.png"),
   DANGER("hazard.png"),
   LOCATION("location.png");

   private final String fileName;
   private String textureKey;

   private aeQ(String var3) {
      this.fileName = var3;
   }

   public String getTextureKey() {
      if (this.textureKey == null) {
         this.textureKey = db.jl.ad("mod-marker-" + this.name().toLowerCase(Locale.ROOT), "blc/textures/mod/marker/" + this.fileName);
      }

      return this.textureKey;
   }
}
