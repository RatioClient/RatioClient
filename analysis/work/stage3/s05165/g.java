package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.Xk;
import net.badlion.a.aCN;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.asp;
import net.badlion.a.ass;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.eM;
import org.apache.commons.lang3.EnumUtils;
import org.joml.Vector3dc;

public class g extends aiP {
   private final List<g.c> bke = new ArrayList<>();
   private g.b bkf = null;
   private g.a bkg = null;
   @aiG
   private final ajZ.a bkh = new ajZ.a().aHW().a(ake.CONTAINS, "You placed a crystal!").aHU().a((var1, var2) -> db.jp.a(this::aEF, 300L));

   public void aEE() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         asw var2 = asw.getCurrentLocation();
         if (var2 == asw.ISLAND) {
            ArrayList var3 = new ArrayList();

            for (g.c var5 : this.bke) {
               if (var5.getTime() + 3000L <= System.currentTimeMillis()) {
                  var3.add(var5);
                  if (var5.aEG() == g.b.BEACON_BUFF) {
                     this.bkg = null;
                  }
               } else if (var5.aEG() == g.b.BEACON_BUFF && this.bkg == null) {
                  var3.add(var5);
               } else {
                  int var6 = var5.aEG() == g.b.BEACON_BUFF ? this.bkg.getRange() : var5.aEG().getRange();
                  this.a(var5.getX(), var5.getY(), var5.lg(), var6);
               }
            }

            for (g.c var12 : var3) {
               this.bke.remove(var12);
            }

            Vg var11 = var1.YF().abm();
            if (!var11.isEmpty()) {
               String var13 = asp.ad(var11);
               if (var13 != null) {
                  g.b var14 = null;
                  g.a var7 = null;
                  String var8 = WY.getTextWithoutFormattingCodes(var11.getDisplayName());
                  if (var11.kC().aad()) {
                     if ("MITHRIL_CRYSTAL".equals(var13)) {
                        var14 = g.b.MYTHRIL_CRYSTAL;
                        this.bkf = var14;
                     } else if ("FARM_CRYSTAL".equalsIgnoreCase(var13)) {
                        var14 = g.b.FARMING_CRYSTAL;
                        this.bkf = var14;
                     }
                  } else if (var13.startsWith("BEACON_") && Character.isDigit(var13.charAt(var13.length() - 1))) {
                     var14 = g.b.BEACON_BUFF;
                     this.bkg = var7 = (g.a)EnumUtils.getEnum(g.a.class, var8.split("Beacon ")[1]);
                  }

                  if (var14 != null) {
                     int var9;
                     if (var14 == g.b.BEACON_BUFF) {
                        if (var7 == null) {
                           return;
                        }

                        var9 = var7.getRange();
                     } else {
                        var9 = var14.getRange();
                     }

                     this.a(var1.lO(), var1.lP(), var1.lQ(), var9);
                  }
               }
            }
         }
      }
   }

   @aiG
   private void a(eM var1) {
      if (var1.kC().aax() && this.bkg != null) {
         Xk var2 = var1.kB();
         this.bke.add(new g.c(var2.getX() + 0.5, var2.getY() + 1, var2.getZ() + 0.5, g.b.BEACON_BUFF));
      }
   }

   public void aEF() {
      UP var1 = db.minecraft.UP();
      if (var1 != null && this.bkf != null) {
         g.c var2 = null;
         int var3 = (int)var1.lO();
         int var4 = (int)var1.lP();
         int var5 = (int)var1.lQ();

         for (UI var7 : db.minecraft.kA().e(var3 - 5, var4 - 5, var5 - 5, var3 + 5, var4 + 5, var5 + 5)) {
            if (var7.WL() && var7.XB() != null) {
               String var8 = asp.X(var7);
               if (var8 != null && var8.equals(this.bkf.getTexture())) {
                  var2 = new g.c(var7.lO(), var7.lP(), var7.lQ(), this.bkf);
                  this.bkf = null;
                  break;
               }
            }
         }

         if (var2 != null) {
            for (g.c var10 : this.bke) {
               if (var10.getX() == var2.getX() && var10.lg() == var2.lg()) {
                  return;
               }
            }

            this.bke.add(var2);
         }
      }
   }

   private void a(double var1, double var3, double var5, int var7) {
      db.iW.aes();
      db.iW.dM(false);
      db.iW.adY();
      db.iW.adZ();
      db.iW.n(770, 771, 1, 0);
      db.iW.adT();
      db.iW.aen();
      Wf var8 = db.ja;
      Vector3dc var9 = db.ja.afe();
      ass var10 = new ass(var1 - var7 - 0.5, var3 + 0.05, var5 - var7 - 0.5, var1 + var7 + 0.5, var3 + 0.05, var5 + var7 + 0.5)
         .W(0.002F, 0.002F, 0.002F)
         .X(-var9.x(), -var9.y(), -var9.z());
      aCN var11 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().radiusShowcaseColor;
      var8.a(7, Wf.a.POSITION_COLOR);
      var8.A(var10.maxX, var10.minY, var10.maxZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.maxX, var10.maxY, var10.maxZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.minX, var10.maxY, var10.maxZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.minX, var10.minY, var10.maxZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.minX, var10.minY, var10.minZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.minX, var10.maxY, var10.minZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.maxX, var10.maxY, var10.minZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.maxX, var10.minY, var10.minZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.minX, var10.maxY, var10.minZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.minX, var10.maxY, var10.maxZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.maxX, var10.maxY, var10.maxZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.maxX, var10.maxY, var10.minZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.minX, var10.minY, var10.maxZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.minX, var10.minY, var10.minZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.maxX, var10.minY, var10.minZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.maxX, var10.minY, var10.maxZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.maxX, var10.minY, var10.maxZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.maxX, var10.minY, var10.minZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.maxX, var10.maxY, var10.minZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.maxX, var10.maxY, var10.maxZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.minX, var10.minY, var10.minZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.minX, var10.minY, var10.maxZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.minX, var10.maxY, var10.maxZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.A(var10.minX, var10.maxY, var10.minZ).B(var11.bqZ(), var11.bra(), var11.brb(), var11.getAlpha()).endVertex();
      var8.RH();
      db.iW.aem();
      db.iW.adY();
      db.iW.dM(true);
      db.iW.aea();
      db.iW.aet();
   }

   public static enum a {
      I(120),
      II(125),
      III(130),
      IV(135),
      V(140);

      private final int range;

      private a(int var3) {
         this.range = var3;
      }

      public int getRange() {
         return this.range;
      }
   }

   public static enum b {
      MYTHRIL_CRYSTAL(
         40,
         "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvMzdjYmEyMzNmZmM0NTdiMzMwNTIyOGIyNWYzNWMwMjMzNTYxMWM5ZWZiNzY2OThiNWU5NGMwZDU0MWI1ZjQifX19"
      ),
      FARMING_CRYSTAL(
         8,
         "eyJ0ZXh0dXJlcyI6eyJTS0lOIjp7InVybCI6Imh0dHA6Ly90ZXh0dXJlcy5taW5lY3JhZnQubmV0L3RleHR1cmUvZDY2YTgyYWUxOTEwODNmODE3OGY0MjUwZjVlNzNlNDAwOGFiMDk4ZjBlZGUxYzBhZTVmNmE3ZjI2MTM2MzBjZiJ9fX0="
      ),
      BEACON_BUFF(120, null);

      private final int range;
      private final String texture;

      private b(int var3, String var4) {
         this.range = var3;
         this.texture = var4;
      }

      public int getRange() {
         return this.range;
      }

      public String getTexture() {
         return this.texture;
      }
   }

   public static class c {
      private final double x;
      private final double y;
      private final double z;
      private final g.b bki;
      private final long time;

      public c(double var1, double var3, double var5, g.b var7) {
         this.x = var1;
         this.y = var3;
         this.z = var5;
         this.bki = var7;
         this.time = System.currentTimeMillis();
      }

      public double getX() {
         return this.x;
      }

      public double getY() {
         return this.y;
      }

      public double lg() {
         return this.z;
      }

      public g.b aEG() {
         return this.bki;
      }

      public long getTime() {
         return this.time;
      }
   }
}
