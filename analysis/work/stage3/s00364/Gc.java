package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.util.Map;
import java.util.Map.Entry;

public class Gc extends zu<Gc> {
   private static final String ahe = db.jl.a("sba-island-warp", "skyblockaddons", "portal.png", true, true, true, false);
   private static final int ahf = 200;
   private final aps island;
   private final apu ahg;
   private final Map<apt, apu> ahh;
   private boolean Hx = false;
   private long ahi;

   public Gc(aps var1, apu var2, Map<apt, apu> var3) {
      this.island = var1;
      this.ahg = var2;
      this.ahh = var3;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_HOVER, Kc.MOUSE_CLICK, Kc.CURSOR_TYPE});
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         if (this.Hx) {
            this.ahi = System.currentTimeMillis();
         }

         this.Hx = false;
         return false;
      } else {
         float var4 = this.EP();
         Gc.a var5 = this.aH(var4);
         boolean var6 = net.badlion.clientcommon.util.ap.b(var1, var2, var5.x, var5.y, var5.width, var5.height);
         if (var6) {
            var6 = false;
            if (this.island.getBufferedImage() != null) {
               BufferedImage var7 = this.island.getBufferedImage();
               int var8 = Math.round((var1 - var5.x) * (var7.getWidth() / var5.width));
               int var9 = Math.round((var2 - var5.y) * (var7.getHeight() / var5.height));

               try {
                  int var10 = this.island.getBufferedImage().getRGB(var8, var9);
                  int var11 = (var10 & 0xFF000000) >> 24;
                  if (var11 != 0) {
                     var6 = true;
                  }
               } catch (IndexOutOfBoundsException var12) {
               }
            } else {
               var6 = true;
            }
         }

         if (this.Hx != var6) {
            this.ahi = System.currentTimeMillis();
            this.Hx = var6;
         }

         return this.Hx;
      }
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (this.Hx && var3 == 0) {
         apt var4 = this.ab(var1, var2);
         if (var4 != null) {
            db.minecraft.UP().dP("/warp " + var4.getWarpName());
            db.getInstance().fI().zW();
            return true;
         } else {
            return false;
         }
      } else {
         return false;
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      if (!this.Hx) {
         return null;
      } else {
         apt var3 = this.ab(var1, var2);
         return var3 != null ? gG.a.HAND : null;
      }
   }

   @Override
   public void a(IR var1) {
      if (db.jl.lZ(this.island.getTextureKey())) {
         db.iW.adT();
         db.iW.adZ();
         if (this.EO()) {
            if (this.ahg == apu.IN_COMBAT) {
               db.iW.color(1.0F, 0.6F, 0.6F, 1.0F);
            } else if (this.Hx) {
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
            } else {
               db.iW.color(0.9F, 0.9F, 0.9F, 1.0F);
            }
         } else {
            db.iW.color(0.3F, 0.3F, 0.3F, 1.0F);
         }

         float var2 = this.EP();
         Gc.a var3 = this.aH(var2);
         gI.a(var3.x, var3.y, 0.0F, 0.0F, var3.width, var3.height, var3.width, var3.height);

         for (Entry var5 : this.ahh.entrySet()) {
            apt var6 = (apt)var5.getKey();
            if (var6.getIsland() == this.island && (!var6.isAdvanced() || ((oE)this.Hv).ty().booleanValue())) {
               apu var7 = (apu)var5.getValue();
               boolean var8 = var7 == apu.UNLOCKED || var7 == apu.IN_COMBAT;
               if (db.jl.lZ(ahe)) {
                  db.iW.adT();
                  db.iW.adZ();
                  if (var8) {
                     if (this.Hx) {
                        db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                     } else {
                        db.iW.color(1.0F, 1.0F, 1.0F, 0.6F);
                     }
                  } else if (this.EO()) {
                     db.iW.color(0.3F, 0.3F, 0.3F, 1.0F);
                  } else {
                     db.iW.color(0.3F, 0.3F, 0.3F, 0.6F);
                  }

                  Gc.b var9 = this.a(var2, var3, var6);
                  gI.a(var9.x, var9.y, 0.0F, 0.0F, var9.width, var9.height, var9.width, var9.height);
                  if (this.Hx) {
                     db.iW.aes();
                     float var10 = 1.8F;
                     var10 *= var2;
                     db.iW.r(var10, var10, 1.0F);
                     float var11 = (var2 - 1.0F) / 0.1F;
                     var11 = Math.max(var11, 0.015686275F);
                     int var12;
                     if (var8) {
                        var12 = net.badlion.clientcommon.util.W.o(16777215, var11);
                     } else {
                        var12 = net.badlion.clientcommon.util.W.o(10066329, var11);
                     }

                     db.iW.s(0.0F, 0.0F, 1.0F);
                     this.b(var6.getLabel(), (var9.x + var9.width / 2.0F) / var10 - this.cq(var6.getLabel()) / 2.0F, (var9.y - 20.0F) / var10, var12);
                     db.iW.s(0.0F, 0.0F, -1.0F);
                     db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                     db.iW.aet();
                  }
               }
            }
         }

         db.iW.aes();
         float var13 = 1.8F;
         var13 *= var2;
         db.iW.r(var13, var13, 1.0F);
         float var15 = 1.0F - (var2 - 1.0F) / 0.1F;
         var15 = Math.max(var15, 0.015686275F);
         int var17;
         if (this.EO()) {
            var17 = net.badlion.clientcommon.util.W.o(16777215, var15);
         } else {
            var17 = net.badlion.clientcommon.util.W.o(10066329, var15);
         }

         float var18 = this.x + this.width / 2.0F;
         float var19 = this.y + this.height / 2.0F;
         this.b(this.island.getLabel(), var18 / var13 - this.cq(this.island.getLabel()) / 2.0F, var19 / var13, var17);
         if (this.ahg != apu.UNLOCKED) {
            this.b(this.ahg.getMessage(), var18 / var13 - this.cq(this.ahg.getMessage()) / 2.0F, (var19 + 20.0F) / var13, var17);
         }

         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.aet();
      }
   }

   private void b(String var1, float var2, float var3, int var4) {
      ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var5.fancyFont.isTrue()) {
         db.badlionFontRenderer.a(Math.round(var2), Math.round(var3 - 2.0F), var1, 12.0F, net.badlion.clientcommon.util.h.a.TEXT, new aCN(var4));
      } else if (db.getInstance().fr().is1_17AndUp()) {
         float var6 = net.badlion.clientcommon.util.cb.bCT();
         float var7 = 4.0F / var6 * var6;
         net.badlion.clientcommon.util.aF.glPushMatrix();
         net.badlion.clientcommon.util.aF.glTranslated(var2, var3, 0.0);
         net.badlion.clientcommon.util.aF.glScalef(1.0F / var7, 1.0F / var7, 1.0F);
         db.customFontManager.a(MT.MINECRAFT, 0.0F, 0.0F, 32.0F, var1, new aCN(var4), true);
         net.badlion.clientcommon.util.aF.glPopMatrix();
      } else {
         db.minecraft.UO().c(var1, var2, var3, var4, true);
      }
   }

   private int cq(String var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var2.fancyFont.isTrue() ? db.badlionFontRenderer.a(var1, 12.0F, net.badlion.clientcommon.util.h.a.TEXT) : db.minecraft.UO().cq(var1);
   }

   private boolean EO() {
      return this.ahg == apu.UNLOCKED || this.ahg == apu.IN_COMBAT;
   }

   private float EP() {
      float var1 = 0.0F;
      if (this.EO()) {
         if (this.Hx) {
            var1 = (float)(System.currentTimeMillis() - this.ahi);
            if (var1 > 200.0F) {
               var1 = 200.0F;
            }
         } else {
            var1 = (float)(this.ahi - System.currentTimeMillis() + 200L);
            if (var1 < 0.0F) {
               var1 = 0.0F;
            }
         }
      }

      return 1.0F + var1 / 200.0F * 0.1F;
   }

   private Gc.a aH(float var1) {
      Gc.a var2 = new Gc.a(null);
      var2.width = this.width * var1;
      var2.height = this.height * var1;
      var2.ahj = (var2.width - this.width) / 2.0F;
      var2.ahk = (var2.height - this.height) / 2.0F;
      var2.x = this.x - var2.ahj;
      var2.y = this.y - var2.ahk;
      return var2;
   }

   private Gc.b a(float var1, Gc.a var2, apt var3) {
      Gc.b var4 = new Gc.b(null);
      float var5 = 0.0390625F * db.minecraft.UI();
      float var6 = var5 / 81.0F * 100.0F;
      var4.width = var5 * var1;
      var4.height = var6 * var1;
      var4.ahj = (var4.width - var5) / 2.0F;
      var4.ahk = (var4.height - var6) / 2.0F;
      float var7 = var2.width - var2.ahj * 2.0F;
      float var8 = var2.height - var2.ahk * 2.0F;
      var4.x = var2.x + var7 * var3.getX() + var2.ahj - var4.ahj;
      var4.y = var2.y + var8 * var3.getY() + var2.ahk - var4.ahk;
      return var4;
   }

   private apt ab(int var1, int var2) {
      float var3 = this.EP();
      Gc.a var4 = this.aH(var3);

      for (Entry var6 : this.ahh.entrySet()) {
         apt var7 = (apt)var6.getKey();
         if (var7.getIsland() == this.island) {
            apu var8 = (apu)var6.getValue();
            boolean var9 = var8 == apu.UNLOCKED || var8 == apu.IN_COMBAT;
            if (var9) {
               Gc.b var10 = this.a(var3, var4, var7);
               if (net.badlion.clientcommon.util.ap.b(var1, var2, var10.x, var10.y, var10.width, var10.height)) {
                  ais var11 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
                  if (var11.fancyWarpMenuDoubleWarp.isTrue()) {
                     oE.a(var7);
                  }

                  return var7;
               }
            }
         }
      }

      return null;
   }

   @Override
   public void f(float var1, float var2, float var3, float var4) {
   }

   private static class a {
      private float ahj;
      private float ahk;
      private float x;
      private float y;
      private float width;
      private float height;

      private a() {
      }
   }

   private static class b {
      private float ahj;
      private float ahk;
      private float x;
      private float y;
      private float width;
      private float height;

      private b() {
      }
   }
}
