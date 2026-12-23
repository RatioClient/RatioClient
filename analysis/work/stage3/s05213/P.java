package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import net.badlion.a.AS;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.Kb;
import net.badlion.a.Kc;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.Wk;
import net.badlion.a.Wr;
import net.badlion.a.aBS;
import net.badlion.a.ais;
import net.badlion.a.aoH;
import net.badlion.a.arP;
import net.badlion.a.asw;
import net.badlion.a.dF;
import net.badlion.a.db;
import net.badlion.a.nX;
import net.badlion.a.ny;
import net.badlion.a.oE;
import net.badlion.a.yM;
import net.badlion.a.zI;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class P extends yM {
   private static final Logger LOGGER = LogManager.getLogger(P.class);
   private final P.c[] bIs = new P.c[]{
      new P.c(this, 0.0, -93.0, P.d.AROUND_INVENTORY, P.b.HORIZONTAL_CENTER, 7, 0),
      new P.c(this, 0.0, 93.0, P.d.AROUND_INVENTORY, P.b.HORIZONTAL_CENTER, 7, 1),
      new P.c(this, -100.0, 0.0, P.d.AROUND_INVENTORY, P.b.VERTICAL_CENTER, 7, 2),
      new P.c(this, 100.0, 0.0, P.d.AROUND_INVENTORY, P.b.VERTICAL_CENTER, 7, 3),
      new P.c(this, 20.0, 20.0, P.d.FROM_CORNER, P.b.HORIZONTAL_LEFT, 5, 4),
      new P.c(this, -20.0, 20.0, P.d.FROM_CORNER, P.b.HORIZONTAL_RIGHT, 5, 5),
      new P.c(this, 20.0, -20.0, P.d.FROM_CORNER, P.b.HORIZONTAL_LEFT, 5, 6),
      new P.c(this, -20.0, -20.0, P.d.FROM_CORNER, P.b.HORIZONTAL_RIGHT, 5, 7),
      new P.c(this, 0.5, 20.0, P.d.FROM_CORNER, P.b.HORIZONTAL_CENTER, 5, 8),
      new P.c(this, 0.5, -20.0, P.d.FROM_CORNER, P.b.HORIZONTAL_CENTER, 5, 9),
      new P.c(this, 20.0, 0.5, P.d.FROM_CORNER, P.b.VERTICAL_CENTER, 5, 10),
      new P.c(this, -20.0, 0.5, P.d.FROM_CORNER, P.b.VERTICAL_CENTER, 5, 11)
   };
   private boolean bIt;
   private int bIu = 0;
   private int bIv = 0;

   public P(boolean var1) {
      this.bIt = var1;
      this.bQ("skyblock-inventory-buttons");
      if (this.bIt) {
         this.zy().be(true);
      }

      this.init();
      this.aG(false);
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void tick() {
      if (db.minecraft.UP() != null && db.minecraft.UP().Zb() != null) {
         int var1 = db.minecraft.UP().Zb().ZV();
         if (db.minecraft.US() != null && db.minecraft.US().afO()) {
            var1 += 100;
         }

         if (this.bIu != var1) {
            this.bIu = var1;
            this.aUf();
         }

         boolean var2 = db.getInstance().fI().p(oE.class);
         boolean var3 = db.minecraft.US() != null && (db.minecraft.US().afN() || db.minecraft.US().afR());
         boolean var4 = !var3
            || var2
            || !asw.isOnSkyblock()
            || db.minecraft.kA() == null
            || db.getInstance().fI().p(nX.class)
            || db.getInstance().fI().p(ny.class)
            || !ais.bia.C(P.class);
         if (var4 && db.getInstance().fI().p(P.class)) {
            db.getInstance().fI().o(P.class);
         }

         super.tick();
      }
   }

   @Override
   public void I(int var1, int var2) {
      super.I(var1, var2);
      this.aUf();
   }

   @Override
   public boolean tj() {
      return true;
   }

   public void aUf() {
      for (P.c var4 : this.bIs) {
         var4.aUl();
         var4.aUf();
      }
   }

   public static void aUg() {
      ais var0 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (!var0.inventoryButtonsEnabled.isFalse()) {
         if (ais.bia.C(P.class)) {
            Wr var1 = db.minecraft.US();
            boolean var2 = db.getInstance().fI().p(oE.class);
            boolean var3 = db.getInstance().fI().p(nX.class) || db.getInstance().fI().p(ny.class);
            boolean var4 = var2 || var3;
            if (var1 != null && (var1.afJ() == Wk.CONTAINER || var1.afJ().isInventoryType()) && !var4 && !db.getInstance().fI().p(P.class)) {
               if (arP.c(var1.afP())) {
                  return;
               }

               db.getInstance().fI().d(new P(false));
            }
         }
      }
   }

   public class a extends Ab {
      private zI WU;
      private String bIw;
      private String bIx;
      private yM bIy;
      private boolean Hx;
      private AS Hy;
      private int bIz;
      private int bIA = 5;

      public a(yM var2, String var3, String var4, int var5) {
         this.bIy = var2;
         this.bIz = var5;
         this.bT("sib-menu-item");
         this.c(Kc.MOUSE_CLICK);
         this.c(Kc.MOUSE_HOVER);
         this.iR(var4);
         this.iQ(var3);
         if (var2 instanceof P) {
            this.bIy.p(this);
            this.k(this.bIy);
         }
      }

      public P.a aUh() {
         return P.this.new a(this.bIy, this.bIw, this.bIx, this.bIz);
      }

      public P.a m(yM var1) {
         return P.this.new a(var1, this.bIw, this.bIx, this.bIz);
      }

      @Override
      public boolean m(int var1, int var2, int var3) {
         if (!(this.bIy instanceof P)) {
            return false;
         } else if (!this.H(var1, var2)) {
            return false;
         } else if (P.this.bIt) {
            db.getInstance().fI().a(new Q(this, P.this), true);
            return true;
         } else {
            UP var4 = db.minecraft.UP();
            if (var4 == null) {
               return true;
            } else {
               var4.dP(this.bIx);
               return true;
            }
         }
      }

      @Override
      public boolean d(int var1, int var2, boolean var3) {
         if (this.bIx.length() <= 1) {
            return false;
         } else if (var3) {
            this.Hx = false;
            this.sU();
            return false;
         } else {
            this.Hx = this.H(var1, var2);
            this.sU();
            return this.Hx;
         }
      }

      private void sU() {
         if (this.Hv.tj() && this.Hx) {
            if (this.Hy == null) {
               this.Hy = new AS().Ba().bT("sib-chat-hover");
               if (this.Hy.getLayer() == 0) {
                  this.Hy.aH(this.bIA);
               }

               this.y(this.Hy);
               this.Hy.y(new Ah(this.bIx).bT("sim-menu-item-lore"));
               this.Hy.k(this.bIy);
               this.Bl();
            }
         } else {
            this.sY();
         }
      }

      private void sY() {
         if (this.Hy != null) {
            this.Hy.rE();
            this.x(this.Hy);
            this.Hy = null;
            this.Bl();
         }
      }

      public void iQ(String var1) {
         this.bIw = var1;
         if (P.this.bIt && this.bIy instanceof P && this.bIx.length() <= 1) {
            this.Bi();
            if (this.WU != null) {
               this.WU.bj(true);
               this.WU = null;
            }
         } else {
            aoH var2 = ais.bhx.aFK().get(this.bIw);
            if (var2 == null) {
               if ("BARRIER".equals(var1)) {
                  P.LOGGER.error("Cant find barrier in items list for inventory buttons!");
               } else {
                  this.iQ("BARRIER");
               }
            } else {
               Vg var3 = var2.BB();
               this.Bi();
               if (this.WU != null) {
                  this.WU.bj(true);
                  this.WU = null;
               }

               this.WU = new zI(var3).bT("sib-menu-item-item");
               this.y(this.WU);
            }
         }
      }

      public void iR(String var1) {
         this.bIx = var1;
      }

      public void D(float var1, float var2, float var3) {
         if (!P.this.bIt) {
            this.bj(this.bIx.length() <= 1);
         }

         this.m(var1 - var3 * 10.0F, var2 - var3 * 10.0F);
         Kb var4 = db.getInstance().fu().hy();
         this.p(var3 * 20.0F / var4.getScaleFactor(), var3 * 20.0F / var4.getScaleFactor());
         this.Bl();
      }

      public int aUi() {
         return this.bIz;
      }

      public P.a gr(int var1) {
         this.bIA = var1;
         return this;
      }
   }

   private static enum b {
      HORIZONTAL_LEFT,
      HORIZONTAL_CENTER,
      HORIZONTAL_RIGHT,
      VERTICAL_TOP,
      VERTICAL_CENTER,
      VERTICAL_BOTTOM;
   }

   private class c {
      private final int bIC;
      private final int bID;
      private double x;
      private double y;
      private P.d bIE;
      private P.b bIF;
      private ArrayList<P.a> bIG = new ArrayList<>();
      private int aJA;
      private P bIH;

      public c(P var2, double var3, double var5, P.d var7, P.b var8, int var9, int var10) {
         this.bID = var10;
         this.x = var3;
         this.y = var5;
         this.bIE = var7;
         this.bIF = var8;
         this.aJA = var9;
         this.bIH = var2;
         this.bIC = P.this.bIv;
         P.this.bIv = P.this.bIv + var9;
         this.aUl();
         this.aUf();
      }

      public ArrayList<P.a> aUj() {
         return this.bIG;
      }

      public int aUk() {
         return this.bIG.size();
      }

      public void aUl() {
         for (P.a var2 : this.bIG) {
            var2.rE();
            var2.bIy.getElements().remove(var2);
         }

         ais var7 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         ArrayList var8 = new ArrayList(this.aJA);

         for (int var3 = 0; var3 < this.aJA; var3++) {
            int var4 = var3 + this.bIC;

            while (var7.inventoryButtonItems.size() <= var4) {
               var7.inventoryButtonItems.add("");
            }

            while (var7.inventoryButtonCommands.size() <= var4) {
               var7.inventoryButtonCommands.add("");
            }

            String var5 = var7.inventoryButtonItems.get(var4);
            String var6 = var7.inventoryButtonCommands.get(var4);
            var8.add(P.this.new a(this.bIH, var5, var6, var4));
         }

         this.bIG = var8;
      }

      public void aUf() {
         if (db.minecraft.US() != null) {
            float var1 = (float)db.minecraft.UH() / db.minecraft.US().getWidth();
            this.g(db.minecraft.UH(), db.minecraft.UI(), var1);
         }
      }

      public void g(int var1, int var2, float var3) {
         int var4 = this.aUk();
         double var5;
         double var7;
         if (this.bIE == P.d.AROUND_INVENTORY) {
            var5 = var1 / 2.0 + this.x * var3;
            var7 = var2 / 2.0 + this.y * var3;
            double var9 = Math.floor(db.minecraft.UP().Zb().ZV() / 9 - 4);
            if (!db.minecraft.US().afN()) {
               var9 = 0.3;
            } else {
               var9 -= 2.0;
            }

            if (this.y > 0.0) {
               var7 += 8.0F * var3 * var9;
            } else if (this.y < 0.0) {
               var7 -= 8.0F * var3 * var9;
            }

            if (db.minecraft.US().afO()) {
               var5 += 77.0F * var3;
            }

            if (db.getInstance().fr() == aBS.v1_8
               && !db.minecraft.US().afN()
               && !db.minecraft.UP().YJ().isEmpty()
               && db.getInstance().getActiveModProfile().getBetterframesConfig().getCenteredPotionInventory().isFalse()
               && db.getInstance().getActiveModProfile().getPotionStatus().bfi()) {
               var5 += 60.0F * var3;
            }
         } else {
            double var14 = this.x;
            double var11 = this.y;
            if (Math.abs(var14) < 1.0) {
               var14 *= var1;
            } else {
               var14 *= var3;
            }

            if (Math.abs(var11) < 1.0) {
               var11 *= var2;
            } else {
               var11 *= var3;
            }

            if (var14 >= 0.0) {
               var5 = var14;
            } else {
               var5 = var1 + var14;
            }

            if (var11 >= 0.0) {
               var7 = var11;
            } else {
               var7 = var2 + var11;
            }
         }

         if (this.bIF == P.b.HORIZONTAL_CENTER) {
            var5 -= 12 * (var4 - 1) * var3;
         }

         if (this.bIF == P.b.HORIZONTAL_RIGHT) {
            var5 -= 24 * (var4 - 1) * var3;
         }

         if (this.bIF == P.b.VERTICAL_CENTER) {
            var7 -= 12 * (var4 - 1) * var3;
         }

         if (this.bIF == P.b.VERTICAL_BOTTOM) {
            var7 -= 24 * (var4 - 1) * var3;
         }

         for (P.a var10 : this.bIG) {
            var10.D((float)var5, (float)var7, var3);
            if (this.bIF != P.b.HORIZONTAL_LEFT && this.bIF != P.b.HORIZONTAL_CENTER && this.bIF != P.b.HORIZONTAL_RIGHT) {
               var7 += 24.0F * var3;
            } else {
               var5 += 24.0F * var3;
            }
         }

         if (db.minecraft.US().afO() && this.bID == 2) {
            for (P.a var22 : this.bIG) {
               var22.bj(true);
            }
         }

         if (db.getInstance().getActiveModProfile().getSkyblockAddons().enableItemsUi.isTrue() && (this.bID == 5 || this.bID == 7 || this.bID == 11)) {
            for (P.a var23 : this.bIG) {
               var23.bj(true);
            }
         }

         if (db.getInstance().getActiveModProfile().getBetterframesConfig().getWatermarkLocation() == dF.h.ABOVE_INVENTORY && this.bID == 0) {
            for (P.a var24 : this.bIG) {
               var24.bj(true);
            }
         }

         if (db.getInstance().getActiveModProfile().getBetterframesConfig().getWatermarkLocation() == dF.h.UNDER_INVENTORY && this.bID == 1) {
            for (P.a var25 : this.bIG) {
               var25.bj(true);
            }
         }

         if (db.getInstance().getActiveModProfile().getBetterframesConfig().getWatermarkLocation() == dF.h.BOTTOM_RIGHT && this.bID == 7) {
            for (P.a var26 : this.bIG) {
               var26.bj(true);
            }
         }
      }
   }

   private static enum d {
      AROUND_INVENTORY,
      FROM_CORNER;
   }
}
