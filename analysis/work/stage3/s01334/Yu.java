package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.clientcommon.util.Pair;

public class Yu {
   private static final int padding = 12;
   private static final int fontSize = 24;
   private static final int aRh = 8;
   private static int aRi;
   private static int aRj = 0;
   private final String description;
   private final Map<Yu.a, String> aRk = new HashMap<>();
   private final Map<Yu.a, Pair<Integer, Integer>> aRl = new HashMap<>();
   private int aRm;
   private int aRn;
   private int aRo;

   public Yu(String var1) {
      this.description = var1;
   }

   public Yu a(Yu.a var1, String var2) {
      this.aRk.put(var1, var2);
      return this;
   }

   public String getDescription() {
      return LC.translate(this.description);
   }

   public Map<Yu.a, String> anE() {
      return this.aRk;
   }

   public void render(int var1, int var2, int var3, int var4) {
      int var5 = db.badlionFontRenderer.a(this.description, 24.0F, net.badlion.clientcommon.util.h.a.TITLE);
      this.aRm = 24 + var5;
      int var6 = var3 - (int)Math.floor(this.aRm / 2.0F);
      int var7 = var4 + 8;
      this.aRn = var6;
      this.aRo = var7;
      net.badlion.clientcommon.util.aP.T(var6, var7, this.aRm, aRi);
      var7 += 12;
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.badlionFontRenderer.a(var6 + 12, var7, LC.translate(this.description), 24.0F, net.badlion.clientcommon.util.h.a.TITLE);
      int var8 = (this.aRk.size() - 1) * 12;

      for (Yu.a var10 : this.aRk.keySet()) {
         var8 += var10.getTextureWidth();
      }

      var7 += 36;
      int var16 = var3 - (int)Math.floor(var8 / 2.0F);

      for (Yu.a var13 : Yu.a.values()) {
         if (this.aRk.containsKey(var13)) {
            var13.render(var1, var2, var16, var7);
            this.aRl.put(var13, new Pair<>(var16, var7));
            var16 += 12 + var13.getTextureWidth();
         }
      }
   }

   public boolean q(int var1, int var2, int var3) {
      if (net.badlion.clientcommon.util.ap.l(var1, var2, this.aRn, this.aRo, this.aRm, aRi)) {
         for (Entry var5 : this.aRl.entrySet()) {
            Yu.a var6 = (Yu.a)var5.getKey();
            Pair var7 = (Pair)var5.getValue();
            if (net.badlion.clientcommon.util.ap.l(var1, var2, (Integer)var7.getA(), (Integer)var7.getB(), var6.getTextureWidth(), var6.getTextureHeight())) {
               db.minecraft.dI(this.aRk.get(var6));
            }
         }

         return true;
      } else {
         return false;
      }
   }

   static {
      for (Yu.a var3 : Yu.a.values()) {
         int var4 = Math.max(aRj, var3.getTextureHeight());
         if (var4 > aRj) {
            aRj = var4;
         }
      }

      aRi = 60 + aRj;
   }

   public static enum a {
      TWITTER(20, 17, "blc/textures/mod/credits/social-twitter-icon.png"),
      YOUTUBE(25, 17, "blc/textures/mod/credits/social-youtube-icon.png"),
      GITHUB(20, 20, "blc/textures/mod/credits/social-github-icon.png");

      private final int textureWidth;
      private final int textureHeight;
      private final String resourceLocation;
      private String textureKey;

      private a(int var3, int var4, String var5) {
         this.textureWidth = var3;
         this.textureHeight = var4;
         this.resourceLocation = var5;
      }

      public String getTextureKey() {
         if (this.textureKey == null) {
            this.textureKey = db.jl.ad("mod-credits-" + this.name() + "-icon", this.resourceLocation);
         }

         return this.textureKey;
      }

      public void render(int var1, int var2, int var3, int var4) {
         if (net.badlion.clientcommon.util.ap.l(var1, var2, var3, var4, this.getTextureWidth(), this.getTextureHeight())) {
            db.iW.color(0.8F, 0.8F, 0.8F, 1.0F);
         } else {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         }

         db.iW.adZ();
         if (db.jl.lZ(this.getTextureKey())) {
            db.iY.c(var3, var4, 0.0F, 0.0F, this.textureWidth, this.textureHeight, this.textureWidth, this.textureHeight);
         }
      }

      public int getTextureWidth() {
         return this.textureWidth;
      }

      public int getTextureHeight() {
         return this.textureHeight;
      }
   }
}
