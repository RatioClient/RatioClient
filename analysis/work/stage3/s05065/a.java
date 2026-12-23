package net.badlion.clientcommon.emotes.emotes;
import mc.*;

import net.badlion.a.WJ;
import net.badlion.a.db;

public class a {
   public static final a qr = new a(db.jd.dY("blc/textures/slideout/emotes/emote-icon.png"), 53, 85);
   public static Integer qs = 1;
   private final WJ qt;
   private final int width;
   private final int height;
   private String iconKey;
   private boolean loaded = false;

   public a(WJ var1, int var2, int var3) {
      this.qt = var1;
      this.width = var2;
      this.height = var3;
   }

   public String kr() {
      if (this.iconKey == null) {
         StringBuilder var10001 = new StringBuilder().append("emote_icon_");
         Integer var1 = qs;
         qs = qs + 1;
         this.iconKey = var10001.append(var1).toString();
      }

      if (!this.loaded) {
         db.jl.ad(this.iconKey, this.qt.ais());
         this.loaded = true;
      }

      return this.iconKey;
   }

   public String ks() {
      if (this.iconKey == null) {
         StringBuilder var10001 = new StringBuilder().append("emote_icon_");
         Integer var1 = qs;
         qs = qs + 1;
         this.iconKey = var10001.append(var1).toString();
      }

      return this.iconKey;
   }

   public void render(int var1, int var2) {
      if (this.jH()) {
         if (this.jI()) {
            db.iW.adZ();
            db.iY.c(var1, var2, 0.0F, 0.0F, this.width, this.height, this.width, this.height);
         }
      }
   }

   public void render(int var1, int var2, float var3) {
      if (this.jH()) {
         int var4 = (int)(this.width * var3);
         int var5 = (int)(this.height * var3);
         if (this.jI()) {
            db.iW.adZ();
            db.iY.c(var1 - var4 / 2, var2, 0.0F, 0.0F, var4, var5, var4, var5);
         }
      }
   }

   protected boolean jH() {
      return this.qt != null;
   }

   public boolean jI() {
      return db.jl.lZ(this.kr());
   }
}
