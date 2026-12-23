package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class arL {
   private transient ArrayList<UI> bUf = new ArrayList<>();
   private transient boolean bUg = true;
   private transient boolean bUh = false;
   private transient int bUi = -1;
   private transient int bUj = -1;
   private transient int bUk = -1;
   private transient int bUl = -1;
   private transient boolean bUm = false;

   public void tick() {
      UP var1 = db.minecraft.UP();
      Yc var2 = db.minecraft.kA();
      if (var2 != null && var1 != null) {
         int var3 = this.gD((int)var1.lO());
         int var4 = this.gD((int)var1.lQ());
         if (!this.bUf.isEmpty() && this.aZu() && this.bUh) {
            UI var5 = this.bUf.get(0);
            if (var5.isDead()) {
               this.aZs();
            }
         }

         if (var3 != this.bUk || var4 != this.bUl || this.bUm) {
            this.aZt();
            this.bUm = false;
         }

         this.bUk = var3;
         this.bUl = var4;
      }
   }

   public void aZs() {
      this.bUm = true;
   }

   public void aZt() {
      UP var1 = db.minecraft.UP();
      Yc var2 = db.minecraft.kA();
      if (var2 != null && var1 != null) {
         int var3 = this.gD((int)var1.lO());
         int var4 = this.gD((int)var1.lQ());
         this.c(var2, var1);
         if (!this.bUh) {
            this.bUk = var3;
            this.bUl = var4;
         } else {
            boolean var5 = !this.bUf.isEmpty();
            this.bUf.clear();

            for (UI var7 : var2.getEntities()) {
               if (var7.WQ() && this.W(var7) && !var7.isDead()) {
                  this.bUf.add(var7);
               }
            }

            Collections.sort(this.bUf, new arM(this));
            if (this.bUf.isEmpty() && var5 && var3 == this.bUi && var4 == this.bUj) {
               ais var8 = db.getInstance().getActiveModProfile().getSkyblockAddons();
               var8.aDi().aXp();
            }
         }
      }
   }

   public void cM(float var1) {
      if (this.bUf.size() > 0 && this.aZu() && this.bUh) {
         UI var2 = this.bUf.get(0);
         this.a(var2, var1, this.aZv(), this.bUg ? "Biggest" : "Smallest", this.aZv());
         if (this.aZx() || this.bUf.size() == 1) {
            return;
         }

         this.a(this.bUf.get(1), var1, this.aZw(), "", this.aZw());
         ais var3 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (var3.blazeSolverRenderLine.isTrue()) {
            this.a(this.bUf.get(0), this.bUf.get(1), this.aZv());
         }

         if (this.bUf.size() == 2) {
            return;
         }

         if (var3.blazeSolverRenderLine.isTrue()) {
            this.a(this.bUf.get(1), this.bUf.get(2), this.aZw());
         }
      }
   }

   private void c(Yc var1, UP var2) {
      int var3 = this.gD((int)var2.lO()) + 17 - 43 + 8;
      int var4 = this.gD((int)var2.lQ()) + 16 - 43 + 8;
      byte var5 = 18;
      byte var6 = 68;
      Xk var7 = db.minecraft.Vr().T(var3, var5, var4);
      if (var1.k(var7).alW().akr()) {
         this.bUg = true;
         this.bUh = true;
         this.bUi = this.gD((int)var2.lO());
         this.bUj = this.gD((int)var2.lQ());
      }

      Xk var8 = db.minecraft.Vr().T(var3, var6, var4);
      if (var1.k(var8).alW().akr()) {
         this.bUg = false;
         this.bUh = true;
         this.bUi = this.gD((int)var2.lO());
         this.bUj = this.gD((int)var2.lQ());
      }
   }

   private void a(UI var1, float var2, aCN var3, String var4, aCN var5) {
      Wf var6 = db.ja;
      double var7 = var1.Xu() + (var1.lO() - var1.Xu()) * var2;
      double var9 = var1.Xv() + (var1.lP() - var1.Xv()) * var2;
      double var11 = var1.Xw() + (var1.lQ() - var1.Xw()) * var2;
      Vector3dc var13 = db.ja.afe();
      double var14 = var13.x();
      double var16 = var13.y();
      double var18 = var13.z();
      float var20 = 2.0F;
      float var21 = (float)(var7 - 0.5 - var14);
      float var22 = (float)(var7 + 0.5 - var14);
      float var23 = (float)(var9 - var16);
      float var24 = (float)(var9 + var20 - var16);
      float var25 = (float)(var11 - 0.5 - var18);
      float var26 = (float)(var11 + 0.5 - var18);
      int var27 = (int)(var3.bqZ() * 255.0F);
      int var28 = (int)(var3.bra() * 255.0F);
      int var29 = (int)(var3.brb() * 255.0F);
      int var30 = (int)(var3.getAlpha() * 255.0F);
      db.iW.aen();
      db.iW.adS();
      db.iW.aej();
      boolean var31 = this.aZy() == arL.a.OUTLINE;
      if (var31) {
         db.iW.ci(5.0F);
         GL11.glPolygonMode(1032, 6913);
      }

      db.iW.adX();
      db.iW.dM(false);
      db.iW.aea();
      this.a(var6, var21, var22, var23, var24, var25, var26, var27, var28, var29, var30);
      if (var31) {
         db.iW.ci(1.0F);
         GL11.glPolygonMode(1032, 6914);
      }

      if (!this.aZx() && !var4.equals("")) {
         this.a(var1.lO(), var1.lP() + var20, var1.lQ(), var4, var5);
      }

      db.iW.adY();
      db.iW.dM(true);
      db.iW.adT();
      db.iW.aei();
      db.iW.aem();
   }

   private void a(UI var1, UI var2, aCN var3) {
      Vector3dc var4 = db.ja.afe();
      double var5 = var4.x();
      double var7 = var4.y();
      double var9 = var4.z();
      int var11 = (int)(var3.bqZ() * 255.0F);
      int var12 = (int)(var3.bra() * 255.0F);
      int var13 = (int)(var3.brb() * 255.0F);
      int var14 = (int)(var3.getAlpha() * 255.0F);
      double var15 = var1.lO() - var5;
      double var17 = var1.lP() - var7 + 0.5;
      double var19 = var1.lQ() - var9;
      double var21 = var2.lO() - var5;
      double var23 = var2.lP() - var7 + 0.5;
      double var25 = var2.lQ() - var9;
      Wf var27 = db.ja;
      db.iW.aen();
      db.iW.adS();
      db.iW.aej();
      db.iW.ci(5.0F);
      GL11.glPolygonMode(1032, 6913);
      db.iW.adX();
      db.iW.dM(false);
      db.iW.aea();
      var27.a(1, Wf.a.POSITION_COLOR);
      var27.A(var15, var17, var19).p(var11, var12, var13, var14).endVertex();
      var27.A(var21, var23, var25).p(var11, var12, var13, var14).endVertex();
      var27.RH();
      db.iW.ci(1.0F);
      GL11.glPolygonMode(1032, 6914);
      db.iW.adY();
      db.iW.dM(true);
      db.iW.adT();
      db.iW.aei();
      db.iW.aem();
   }

   private void a(double var1, double var3, double var5, String var7, aCN var8) {
      Vw var9 = db.minecraft.getRenderManager();
      Vt var10 = db.minecraft.UO();
      int var11 = var10.cq(var7) / 2;
      double var12 = var1 - var9.acs();
      double var14 = var3 - var9.act();
      double var16 = var5 - var9.acu();
      float var18 = -var9.getPlayerViewY();
      float var19 = var9.getPlayerViewX();
      float var20 = 180.0F;
      db.iW.aes();
      db.iW.aem();
      db.iW.z(var12, var14 + 1.0, var16);
      db.iW.A(var18, 0.0F, 1.0F, 0.0F);
      db.iW.A(var19, 1.0F, 0.0F, 0.0F);
      db.iW.A(var20, 0.0F, 0.0F, 1.0F);
      db.iW.r(0.05F, 0.05F, 0.05F);
      db.iW.adY();
      var10.a(var7, -var11, 0, var8, true, false);
      db.iW.dM(true);
      db.iW.aea();
      db.iW.aet();
   }

   private void a(Wf var1, float var2, float var3, float var4, float var5, float var6, float var7, int var8, int var9, int var10, int var11) {
      var1.a(7, Wf.a.POSITION_COLOR);
      var1.A(var2, var4, var7).p(var8, var9, var10, var11).endVertex();
      var1.A(var2, var5, var7).p(var8, var9, var10, var11).endVertex();
      var1.A(var3, var5, var7).p(var8, var9, var10, var11).endVertex();
      var1.A(var3, var4, var7).p(var8, var9, var10, var11).endVertex();
      var1.A(var2, var5, var6).p(var8, var9, var10, var11).endVertex();
      var1.A(var2, var4, var6).p(var8, var9, var10, var11).endVertex();
      var1.A(var3, var4, var6).p(var8, var9, var10, var11).endVertex();
      var1.A(var3, var5, var6).p(var8, var9, var10, var11).endVertex();
      var1.A(var3, var5, var6).p(var8, var9, var10, var11).endVertex();
      var1.A(var3, var4, var6).p(var8, var9, var10, var11).endVertex();
      var1.A(var3, var4, var7).p(var8, var9, var10, var11).endVertex();
      var1.A(var3, var5, var7).p(var8, var9, var10, var11).endVertex();
      var1.A(var2, var4, var7).p(var8, var9, var10, var11).endVertex();
      var1.A(var2, var4, var6).p(var8, var9, var10, var11).endVertex();
      var1.A(var2, var5, var6).p(var8, var9, var10, var11).endVertex();
      var1.A(var2, var5, var7).p(var8, var9, var10, var11).endVertex();
      var1.A(var3, var5, var6).p(var8, var9, var10, var11).endVertex();
      var1.A(var3, var5, var7).p(var8, var9, var10, var11).endVertex();
      var1.A(var2, var5, var7).p(var8, var9, var10, var11).endVertex();
      var1.A(var2, var5, var6).p(var8, var9, var10, var11).endVertex();
      var1.A(var3, var4, var6).p(var8, var9, var10, var11).endVertex();
      var1.A(var3, var4, var7).p(var8, var9, var10, var11).endVertex();
      var1.A(var2, var4, var7).p(var8, var9, var10, var11).endVertex();
      var1.A(var2, var4, var6).p(var8, var9, var10, var11).endVertex();
      var1.RH();
   }

   private int gD(int var1) {
      return (int)Math.floor((var1 + 8) / 32) * 32 - 8;
   }

   private boolean aZu() {
      UP var1 = db.minecraft.UP();
      return var1 == null ? false : this.W(var1);
   }

   private boolean W(UI var1) {
      int var2 = this.gD((int)var1.lO());
      int var3 = this.gD((int)var1.lQ());
      return var2 == this.bUi && var3 == this.bUj;
   }

   private aCN aZv() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.blazeLargeTextColor;
   }

   private aCN aZw() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.blazeSmallTextColor;
   }

   private boolean aZx() {
      return db.getInstance().getActiveModProfile().getSkyblockAddons().blazeSolverSimpleMode.booleanValue();
   }

   private arL.a aZy() {
      return db.getInstance().getActiveModProfile().getSkyblockAddons().blazeSolverMode;
   }

   public void reset() {
      this.bUf = new ArrayList<>();
      this.bUg = true;
      this.bUh = false;
      this.bUi = -1;
      this.bUj = -1;
      this.bUk = -1;
      this.bUl = -1;
   }

   public static enum a {
      OUTLINE,
      CUBE;
   }
}
