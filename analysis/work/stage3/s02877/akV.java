package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.lwjgl.opengl.GL11;

public class akV {
   private static final aCN brp = new aCN(-16711936);
   private static final aCN btS = new aCN(-12770018);
   private final ArrayList<akX> btT;
   private final akZ btU;
   private final akW btV;
   private final net.badlion.clientcommon.util.p btW = new net.badlion.clientcommon.util.p(0.0, net.badlion.clientcommon.util.p.a.SIN_OUT);
   private int btX = 0;
   public double btY = 1.0;
   private long btZ = 0L;
   private List<String> lore = null;
   private long bua = 0L;
   private long bub = 0L;
   private alj buc = null;
   private alB bud = null;

   public akV() {
      this.btT = new ArrayList<>();
      this.btT.add(new ala(this));
      this.btT.add(this.btU = new akZ(this));
      this.btT.add(new ald(this));
      this.btV = new akW(this);
   }

   public void a(alj var1, alw var2, double var3, double var5, double var7, double var9, double var11) {
      this.a(var1, var2);
      if (!var1.showInBoss.isFalse() || !this.aKq()) {
         db.iW.adY();
         this.btY = var7;
         var3 /= var7;
         var5 /= var7;
         var9 /= var7;
         var11 /= var7;
         this.lore = null;
         if (db.minecraft.US() != null && db.minecraft.US().afU()) {
            this.btW.d(15.0, 250L);
         } else {
            this.btW.d(0.0, 250L);
            if (!this.btW.zE() && this.bua != 0L) {
               this.bua = 0L;
               this.bub = 0L;
               var2.M(0L);
            }
         }

         ale.aKu();
         this.c(var1, var2, var3, var5, var9, var11);
         ale.aKv();
         this.e(var1, var2, var3, var5, var9, var11);
         this.f(var3 + var1.aKz(), var5 + var1.aKz(), 100.0 - var1.aKz() * 2.0, 100.0 - var1.aKz() * 2.0);
         this.btT.get(this.btX).h(var1, var2, var3, var5, var9, var11);
         this.aKm();
         this.b(var1, var2, var3, var5, var9, var11);
         this.a(var1, var2, var3, var5, var9, var11);
         if (var1.currentRoomInfo.getValue() != alr.OFF && var2.aKV() != null && var2.aKV().aLk() != null) {
            List var13 = var2.aKV().aLk().aKl();
            if (var1.currentRoomInfo.getValue() == alr.RIGHT) {
               alg.a((var3 + 100.0) * this.btY - 8.0, var5 * this.btY + 16.0, var13);
            } else {
               int var14 = 0;

               for (String var16 : var13) {
                  int var17 = db.minecraft.UO().cq(var16);
                  if (var17 > var14) {
                     var14 = var17;
                  }
               }

               alg.a(var3 * this.btY - 15.0 - var14, var5 * this.btY + 16.0, var13);
            }
         }

         if (this.lore != null && !var1.aKE()) {
            int var22 = 0;

            for (String var24 : this.lore) {
               int var25 = db.minecraft.UO().cq(var24);
               if (var25 > var22) {
                  var22 = var25;
               }
            }

            if (var9 * this.btY + var22 + 12.0 > db.minecraft.UJ()) {
               alg.a(var9 * this.btY - var22 - 24.0, var11 * this.btY, this.lore);
            } else {
               alg.a(var9 * this.btY, var11 * this.btY, this.lore);
            }
         }

         db.iW.adX();
      }
   }

   private void a(alj var1, alw var2, double var3, double var5, double var7, double var9) {
      double var11 = this.btW.getValue();
      if (var11 != 0.0) {
         byte var13 = 100;
         if (var1.scoreInfo.getValue() != als.NONE) {
            var13 += 15;
         }

         long var14 = System.currentTimeMillis();
         if (this.buc == var1) {
            if (db.minecraft.cG(0)) {
               double var16 = XG.E((var7 - 11.5 - var3) / 77.0, 0.0, 1.0);
               if (var16 == 1.0) {
                  this.bua = 0L;
                  this.bub = 0L;
               } else {
                  this.bua = (long)(var2.aLb() - var16 * (var2.aLb() - System.currentTimeMillis()));
                  this.bub = var14;
               }

               var2.M(this.bua);
            } else {
               this.buc = null;
            }
         }

         if (this.bub != 0L) {
            var2.M(this.bua + var14 - this.bub);
         }

         double var18 = (var2.aLb() - (this.bua + var14 - this.bub)) / (var2.aLb() - System.currentTimeMillis());
         if (this.bua == 0L) {
            var18 = 1.0;
         }

         if (!(var11 - var1.aKz() < 0.0)) {
            this.f(var3, var5 + var13, 100.0, var11 - var1.aKz());
            ale.aKu();
            this.b(var3 + 10.0, var5 + 4.0 + var13, 80.0, 3.0, btS);
            this.b(var3 + 10.0 + 77.0 * var18, var5 + var13, 3.0, 10.0, brp);
            ale.aKv();
            this.aKm();
         }
      }
   }

   private void a(alj var1, double var2, double var4, double var6, double var8) {
      double var10 = this.btW.getValue();
      if (var10 != 0.0) {
         byte var12 = 100;
         if (var1.scoreInfo.getValue() != als.NONE) {
            var12 += 15;
         }

         if (var6 >= var2 && var6 <= var2 + 100.0 && var8 >= var4 + var12 && var8 <= var4 + var12 + 10.0 && var8 <= var4 + var12 + var10 - var1.aKz()) {
            this.buc = var1;
         }
      }
   }

   private void b(alj var1, alw var2, double var3, double var5, double var7, double var9) {
      if (var1.scoreInfo.getValue() == als.SIMPLIFIED) {
         this.btV.f(var1, var2, var3, var5 + 100.0, var7, var9);
      }

      if (var1.scoreInfo.getValue() == als.LEGAL_MAP) {
         this.btV.g(var1, var2, var3, var5 + 100.0, var7, var9);
      }
   }

   private void a(alj var1, alw var2) {
      long var3 = System.currentTimeMillis();
      if (var3 - this.btZ > 1000L) {
         for (akX var6 : this.btT) {
            var6.c(var1, var2);
         }

         this.btZ = var3;
      }
   }

   private void c(alj var1, alw var2, double var3, double var5, double var7, double var9) {
      int var11 = 100 + (int)this.btW.getValue();
      if (var1.scoreInfo.getValue() != als.NONE) {
         var11 += 15;
      }

      this.b(var3 + var1.aKz(), var5 + var1.aKz(), 100.0 - var1.aKz() * 2.0, var11 - var1.aKz() * 2.0, var1.backgroundColor);
      this.btT.get(this.btX).c(var1, var2, var3, var5, var7, var9);
      this.b(var3, var5 + var1.aKz(), var1.aKz(), var11 - var1.aKz(), var1.borderColor);
      this.b(var3 + 100.0 - var1.aKz(), var5 + var1.aKz(), var1.aKz(), var11 - var1.aKz(), var1.borderColor);
      this.d(var1, var2, var3, var5, var7, var9);
      this.b(var3 + var1.aKz(), var5 + var11 - var1.aKz(), 100.0 - var1.aKz() * 2.0, var1.aKz(), var1.borderColor);
   }

   private void d(alj var1, alw var2, double var3, double var5, double var7, double var9) {
      if (var1.showTabs.isFalse()) {
         this.b(var3, var5, 100.0, var1.aKz(), var1.borderColor);
      } else {
         double var11 = 0.0;

         for (akX var14 : this.btT) {
            var11 += var14.aKt();
         }

         double var25 = (100.0 - var11) / (this.btT.size() - 1);
         double var15 = 0.0;
         int var17 = 0;

         for (akX var19 : this.btT) {
            boolean var20 = this.btX == var17;
            if (var15 > 0.0) {
               this.b(var3 + var15, var5, var25, var1.aKz(), var1.borderColor);
               var15 += var25;
            }

            double var21 = var19.aKt();
            double var23 = var19.aKs();
            this.b(var3 + var15 + var1.aKz(), var5 - var23 + var1.aKz(), var21 - var1.aKz() * 2.0, var23 - (var20 ? 0.0 : var1.aKz()), var1.backgroundColor);
            this.b(var3 + var15, var5 - var23 + var1.aKz(), var1.aKz(), var23, var1.borderColor);
            this.b(var3 + var15, var5 - var23, var21, var1.aKz(), var1.borderColor);
            if (!var20) {
               this.b(var3 + var15 + var1.aKz(), var5, var21 - var1.aKz() * 2.0, var1.aKz(), var1.borderColor);
            }

            var15 += var21;
            this.b(var3 + var15 - var1.aKz(), var5 - var23 + var1.aKz(), var1.aKz(), var23, var1.borderColor);
            var17++;
         }

         this.b(var3 + var15, var5, 100.0 - var15, var1.aKz(), var1.borderColor);
      }
   }

   private void e(alj var1, alw var2, double var3, double var5, double var7, double var9) {
      if (!var1.showTabs.isFalse()) {
         double var11 = 0.0;

         for (akX var14 : this.btT) {
            var11 += var14.aKt();
         }

         double var26 = (100.0 - var11) / (this.btT.size() - 1);
         double var15 = 0.0;
         int var17 = 0;

         for (akX var19 : this.btT) {
            boolean var20 = this.btX == var17;
            if (var15 > 0.0) {
               var15 += var26;
            }

            double var21 = var19.aKt();
            double var23 = var19.aKs();
            boolean var25 = var7 > var3 + var15 && var7 < var3 + var15 + var21 && var9 > var5 - var23 && var9 < var5;
            this.f(var3 + var15 + var1.aKz(), var5 - var23 + var1.aKz(), var21 - var1.aKz() * 2.0, var23);
            this.a((!var20 && !var25 ? WY.GRAY : "") + var19.getName(), var3 + var15 + var21 / 2.0, var5 + var1.aKz() - 5.0, 0.65, alf.a.BORDER);
            this.aKm();
            var15 += var21;
            var17++;
         }
      }
   }

   public void a(alj var1, alw var2, double var3, double var5, double var7, double var9, double var11, int var13) {
      if (var13 == 0) {
         var3 /= var7;
         var5 /= var7;
         var9 /= var7;
         var11 /= var7;
         this.e(var3, var5, var9, var11);
         this.a(var1, var3, var5, var9, var11);
      }
   }

   private void e(double var1, double var3, double var5, double var7) {
      double var9 = 0.0;

      for (akX var12 : this.btT) {
         var9 += var12.aKt();
      }

      double var23 = (100.0 - var9) / (this.btT.size() - 1);
      double var13 = 0.0;
      int var15 = 0;

      for (akX var17 : this.btT) {
         if (var13 > 0.0) {
            var13 += var23;
         }

         double var18 = var17.aKt();
         double var20 = var17.aKs();
         boolean var22 = var5 > var1 + var13 && var5 < var1 + var13 + var18 && var7 > var3 - var20 && var7 < var3;
         if (var22) {
            this.btX = var15;
         }

         var13 += var18;
         var15++;
      }
   }

   public void a(String var1, double var2, double var4, double var6, alf.a var8) {
      double var9 = db.minecraft.UO().cq(var1) * var6;
      this.b(var1, var2 - var9 / 2.0, var4 - 5.0 * var6, var6, var8);
   }

   public void f(double var1, double var3, double var5, double var7) {
      GL11.glEnable(3089);
      GL11.glScissor(
         (int)(var1 * net.badlion.clientcommon.util.cb.bCT() * this.btY),
         (int)((db.minecraft.UK() - var3 * this.btY - var7 * this.btY) * net.badlion.clientcommon.util.cb.bCT()),
         (int)(var5 * net.badlion.clientcommon.util.cb.bCT() * this.btY),
         (int)(var7 * net.badlion.clientcommon.util.cb.bCT() * this.btY)
      );
   }

   public void aKm() {
      GL11.glDisable(3089);
   }

   public void b(String var1, double var2, double var4, double var6, alf.a var8) {
      alf.c(var1, var2 * this.btY, var4 * this.btY, var6 * this.btY, var8);
   }

   public void b(double var1, double var3, double var5, double var7, aCN var9) {
      if (var9.brj()) {
         while (var5 > 5.0) {
            this.b(var1, var3, 5.0, var7, var9);
            var5 -= 5.0;
            var1 += 5.0;
         }

         while (var7 > 5.0) {
            this.b(var1, var3, var5, 5.0, var9);
            var7 -= 5.0;
            var3 += 5.0;
         }
      }

      ale.b(var1 * this.btY, var3 * this.btY, (var1 + var5) * this.btY, (var3 + var7) * this.btY, var9);
   }

   public void a(double var1, double var3, float var5, float var6, float var7, float var8, float var9, float var10, float var11, float var12) {
      var1 *= this.btY;
      var3 *= this.btY;
      var5 = (float)(var5 * this.btY);
      var6 = (float)(var6 * this.btY);
      float var13 = 1.0F / var11;
      float var14 = 1.0F / var12;
      Wf var15 = db.ja;
      var15.a(7, Wf.a.POSITION_TEX);
      var15.A(var1, var3 + var6, 0.0).b(var7 * var13, (var8 + var10) * var14).endVertex();
      var15.A(var1 + var5, var3 + var6, 0.0).b((var7 + var9) * var13, (var8 + var10) * var14).endVertex();
      var15.A(var1 + var5, var3, 0.0).b((var7 + var9) * var13, var8 * var14).endVertex();
      var15.A(var1, var3, 0.0).b(var7 * var13, var8 * var14).endVertex();
      var15.RH();
   }

   public void a(double var1, double var3, float var5, float var6, int var7, int var8, double var9, double var11, float var13, float var14) {
      db.iY.drawScaledCustomSizeModalRect(var1 * this.btY, var3 * this.btY, var5, var6, var7, var8, var9 * this.btY, var11 * this.btY, var13, var14);
   }

   public void a(alh var1, double var2, double var4, double var6, double var8, double var10) {
      db.iW.aes();
      db.iW.z(var2 * this.btY, var4 * this.btY, 0.0);
      db.iW.A((float)var10, 0.0F, 0.0F, 1.0F);
      db.iW.adT();
      db.minecraft.UM().q(var1.getImage());
      this.a(
         -var6 / 2.0,
         -var8 / 2.0,
         (float)var6,
         (float)var8,
         0.0F,
         0.0F,
         (float)var1.getTextureWidth(),
         (float)var1.getTextureHeight(),
         (float)var1.getTextureWidth(),
         (float)var1.getTextureHeight()
      );
      db.iW.adS();
      db.iW.aet();
   }

   public void ad(List<String> var1) {
      this.lore = var1;
   }

   public void a(akX var1) {
      this.btX = this.btT.indexOf(var1);
   }

   public void aKn() {
      if (!this.btT.get(this.btX).aKr()) {
         int var1 = 0;
         int var2 = 0;

         for (akX var4 : this.btT) {
            if (var4.aKr()) {
               var2 = var1;
            }

            var1++;
         }

         this.btX = var2;
      }
   }

   public void a(alB var1) {
      this.bud = var1;
   }

   public alB aKo() {
      return this.bud;
   }

   public boolean aKp() {
      return this.bua != 0L;
   }

   public boolean aKq() {
      return this.btU.aKr();
   }
}
