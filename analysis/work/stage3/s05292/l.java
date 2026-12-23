package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.awt.Color;
import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.VF;
import net.badlion.a.VH;
import net.badlion.a.Vw;
import net.badlion.a.Wf;
import net.badlion.a.XH;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.Xl;
import net.badlion.a.YQ;
import net.badlion.a.Ze;
import net.badlion.a.Zh;
import net.badlion.a.Zj;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.alo;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fY;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.joml.Vector3d;
import org.lwjgl.opengl.GL11;

public class l {
   @aBP
   public aCN creeperLineColor = new aCN(-1);
   @aBP
   public MutableDouble creeperLineWidth = new MutableDouble(3.0);
   @aBP
   public MutableBoolean doCreeperRoom = new MutableBoolean(false);
   @aBP
   public l.b mode = l.b.BOTH;
   transient UI bGw;
   final transient List<Pair<Vector3d, Vector3d>> bGx = new ArrayList<>();
   transient int bGy = 0;
   transient double bGz = 2.147483647E9;
   transient double bGA = -2.1474836E9F;

   public void a(YQ var1) {
      var1.a(
         new alo(
               new Zh(
                  LC.b("Creeper Room Solver"),
                  this.doCreeperRoom,
                  var0 -> db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().refreshSettingsPage()
               ),
               "sba_solvers_creeperroom",
               () -> db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().refreshSettingsPage()
            )
            .b(
               this.doCreeperRoom.isTrue(),
               new Zj(LC.b("Creeper Line Color"), this.creeperLineColor).aoK(),
               new Zl(LC.b("Creeper Line Thickness"), this.creeperLineWidth, 1.0F, 10.0F, 0.1F),
               new Ze<>(LC.b("Creeper Draw Mode"), this.mode, l.b.values(), var1x -> this.mode = var1x)
            )
      );
   }

   public void onEvent(Event var1) {
      if (asw.isInDungeon()) {
         if (var1 instanceof fT) {
            VF var2 = db.minecraft.UY();
            if (var2 != null) {
               List var3 = var2.acT();
               boolean var4 = false;

               for (VH var6 : var3) {
                  Xl var7 = var6.YU();
                  boolean var8 = db.getInstance().fr().is1_16AndUp();
                  if (var7 != null && (var8 || var7.ajx()) && var7.ajq().toLowerCase(Locale.ROOT).contains("creeper beams")) {
                     var4 = true;
                     String var9 = var7.ajq();
                     if (var9.contains("✔")) {
                        if (this.bGw != null) {
                           this.bGw = null;
                           this.bGx.clear();
                        }

                        return;
                     }
                  }
               }

               if (!var4) {
                  if (this.bGw != null) {
                     this.bGw = null;
                     this.bGx.clear();
                  }

                  return;
               }
            }

            if (this.bGw == null) {
               this.tick();
            } else {
               this.bGy++;
               if (this.bGy > 50) {
                  this.bGw = null;
                  this.bGx.clear();
                  this.bGy = 0;
                  db.jp.l(() -> this.tick());
               }
            }

            this.creeperLineColor.awq();
         }

         if (var1 instanceof fY) {
            this.render();
         }
      }
   }

   private void tick() {
      if (db.minecraft.kA() != null) {
         for (UI var3 : db.minecraft.kA().getEntities()) {
            if (var3.Xy()) {
               if (var3.lP() < 74.0 || var3.lP() > 80.0) {
                  continue;
               }

               for (int var4 = -1; var4 < 2; var4++) {
                  for (int var5 = -1; var5 < 3; var5++) {
                     for (int var6 = -1; var6 < 2; var6++) {
                        XH var7 = new XH();
                        var7.dW((int)var3.lO() + var4);
                        var7.dX((int)var3.lP() - var5);
                        var7.dY((int)var3.lQ() + var6);
                        XX var8 = db.minecraft.kA().k(var7);
                        if (var8.alW().akS() || var8.alW().akT()) {
                           this.bGw = var3;
                           this.aTg();
                           break;
                        }
                     }
                  }
               }
            }

            if (this.bGw != null) {
               break;
            }
         }
      }
   }

   private void aTg() {
      if (this.bGw != null) {
         int var1 = (int)this.bGw.lO() - 15;
         int var2 = (int)this.bGw.lP() - 15;
         int var3 = (int)this.bGw.lQ() - 15;
         int var4 = var1 + 30;
         int var5 = var2 + 30;
         int var6 = var3 + 30;
         XH var7 = new XH();

         ArrayList var8;
         for (var8 = new ArrayList(); var1 < var4; var1++) {
            for (int var9 = var2; var9 < var5; var9++) {
               for (int var10 = var3; var10 < var6; var10++) {
                  if (var9 >= 69 && var9 <= 85) {
                     var7.dW(var1);
                     var7.dX(var9);
                     var7.dY(var10);
                     XX var11 = db.minecraft.kA().k(var7);
                     if (var11.alW().akS() || var11.alW().akT()) {
                        var8.add(var7.akg().add(0.5, 0.5, 0.5));
                     }
                  }
               }
            }
         }

         if (this.bGw.lP() < this.bGz) {
            this.bGz = this.bGw.lP();
         }

         if (this.bGw.lP() + 1.7 > this.bGA) {
            this.bGA = this.bGw.lP() + 1.7;
         }

         l.a var14 = new l.a();
         this.a(new Vector3d(this.bGw.lO(), this.bGw.lP() + 0.5, this.bGw.lQ()), var14);
         var14.minY = this.bGz - 1.0;
         var14.maxY = this.bGA - 0.4;
         synchronized (this.bGx) {
            this.a(var8, var14);
         }
      }
   }

   private void a(List<Vector3d> var1, l.a var2) {
      for (int var3 = 0; var3 < var1.size(); var3++) {
         Vector3d var4 = (Vector3d)var1.get(var3);
         double var5 = this.e(var4);
         double var7 = 2.147483647E9;
         Vector3d var9 = null;

         for (int var10 = 0; var10 < var1.size(); var10++) {
            if (var10 != var3) {
               Vector3d var11 = (Vector3d)var1.get(var10);
               double var12 = this.e(var11);
               double var14 = var11.x - var4.x;
               double var16 = var11.z - var4.z;
               if (var5 < 5.0 || var12 < 5.0) {
                  double var18 = Math.abs(var4.y - var11.y);
                  double var20 = Math.sqrt(var14 * var14 + var16 * var16);
                  double var22 = Math.toDegrees(Math.atan2(var18, var20));
                  if (var22 < 55.0) {
                     continue;
                  }
               }

               if (this.a(var4, var11, var2)) {
                  double var27 = var11.y - var4.y;
                  double var28 = var14 * var14 + var16 * var16 + var27 * var27;
                  if (var28 < var7) {
                     var7 = var28;
                     var9 = var11;
                  }
               }
            }
         }

         if (var9 != null) {
            var1.remove(var4);
            var1.remove(var9);
            Xk var24 = db.minecraft.Vr().T((int)Math.round(var4.get(0) - 0.5), (int)Math.round(var4.get(1) - 0.5), (int)Math.round(var4.get(2) - 0.5));
            XX var25 = db.minecraft.kA().k(var24);
            Xk var26 = db.minecraft.Vr().T((int)Math.round(var9.get(0) - 0.5), (int)Math.round(var9.get(1) - 0.5), (int)Math.round(var9.get(2) - 0.5));
            XX var13 = db.minecraft.kA().k(var26);
            if (var25.alW().akT()) {
               var4 = null;
               var9 = null;
            }

            this.bGx.add(new Pair<>(var4, var9));
            this.a(var1, var2);
         }
      }
   }

   private double e(Vector3d var1) {
      double var2 = this.bGw.lO() - var1.x;
      double var4 = this.bGw.lQ() - var1.z;
      return var2 * var2 + var4 * var4;
   }

   private void render() {
      synchronized (this.bGx) {
         if (this.bGw != null) {
            if (!db.minecraft.kA().getEntities().contains(this.bGw)) {
               this.bGw = null;
               return;
            }

            if (this.bGx.size() == 0) {
               this.aTg();
               if (this.bGx.size() == 0) {
                  this.bGw = null;
                  return;
               }
            }

            if (this.mode == l.b.LINE) {
               db.iW.color(this.creeperLineColor.bqZ(), this.creeperLineColor.bra(), this.creeperLineColor.brb(), this.creeperLineColor.getAlpha());
            }

            db.iW.adW();
            db.iW.adZ();
            db.iW.aW(770, 771);
            db.iW.aen();
            Wf var2 = db.ja;
            Vw var3 = db.minecraft.getRenderManager();
            double var4 = var3.acs();
            double var6 = var3.act();
            double var8 = var3.acu();
            db.iW.z(-var4, -var6, -var8);
            GL11.glLineWidth(this.creeperLineWidth.getValue().floatValue());
            if (this.mode == l.b.LINE || this.mode == l.b.BOTH) {
               if (this.mode == l.b.LINE) {
                  var2.a(1, Wf.a.POSITION);
               } else {
                  var2.a(1, Wf.a.POSITION_COLOR);
               }

               float var10 = 1.0F / this.bGx.size();
               float var11 = var10;

               for (Pair var13 : this.bGx) {
                  Vector3d var14 = (Vector3d)var13.getA();
                  if (var14 != null) {
                     Vector3d var15 = (Vector3d)var13.getB();
                     var2.A(var14.x, var14.y, var14.z);
                     if (this.mode == l.b.BOTH) {
                        Color var16 = Color.getHSBColor(var11, 1.0F, 1.0F);
                        var2.p(var16.getRed(), var16.getGreen(), var16.getBlue(), (int)(this.creeperLineColor.getAlpha() * 255.0F));
                     }

                     var2.endVertex();
                     var2.A(var15.x, var15.y, var15.z);
                     if (this.mode == l.b.BOTH) {
                        Color var26 = Color.getHSBColor(var11, 1.0F, 1.0F);
                        var2.p(var26.getRed(), var26.getGreen(), var26.getBlue(), (int)(this.creeperLineColor.getAlpha() * 255.0F));
                     }

                     var2.endVertex();
                  }

                  var11 += var10;
               }

               var2.RH();
            }

            if (this.mode == l.b.BOTH || this.mode == l.b.OUTLINE) {
               var2.a(7, Wf.a.POSITION_COLOR);
               l.a var20 = new l.a();
               float var21 = 1.0F / this.bGx.size();
               float var22 = var21;

               for (Pair var24 : this.bGx) {
                  Vector3d var25 = (Vector3d)var24.getA();
                  if (var25 != null) {
                     Color var27 = Color.getHSBColor(var22, 1.0F, 1.0F);
                     this.a(var25, var20);
                     var20.ae(0.025);
                     this.a(var20, var27);
                     Vector3d var17 = (Vector3d)var24.getB();
                     this.a(var17, var20);
                     var20.ae(0.025);
                     this.a(var20, var27);
                  }

                  var22 += var21;
               }

               var2.RH();
            }

            GL11.glLineWidth(1.0F);
            db.iW.z(var4, var6, var8);
            db.iW.aem();
            db.iW.aea();
            db.iW.adV();
         }
      }
   }

   private void a(Vector3d var1, l.a var2) {
      var2.minX = var1.x - 0.5;
      var2.maxX = var2.minX + 1.0;
      var2.minY = var1.y - 0.5;
      var2.maxY = var2.minY + 1.0;
      var2.minZ = var1.z - 0.5;
      var2.maxZ = var2.minZ + 1.0;
   }

   private void a(l.a var1, Color var2) {
      Wf var3 = db.ja;
      int var4 = var2.getRed();
      int var5 = var2.getGreen();
      int var6 = var2.getBlue();
      int var7 = (int)(this.creeperLineColor.getAlpha() * 255.0F);
      var3.A(var1.maxX, var1.minY, var1.maxZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.maxX, var1.maxY, var1.maxZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.minX, var1.maxY, var1.maxZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.minX, var1.minY, var1.maxZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.minX, var1.minY, var1.minZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.minX, var1.maxY, var1.minZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.maxX, var1.maxY, var1.minZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.maxX, var1.minY, var1.minZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.minX, var1.maxY, var1.minZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.minX, var1.maxY, var1.maxZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.maxX, var1.maxY, var1.maxZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.maxX, var1.maxY, var1.minZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.minX, var1.minY, var1.maxZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.minX, var1.minY, var1.minZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.maxX, var1.minY, var1.minZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.maxX, var1.minY, var1.maxZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.maxX, var1.minY, var1.maxZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.maxX, var1.minY, var1.minZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.maxX, var1.maxY, var1.minZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.maxX, var1.maxY, var1.maxZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.minX, var1.minY, var1.minZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.minX, var1.minY, var1.maxZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.minX, var1.maxY, var1.maxZ).p(var4, var5, var6, var7).endVertex();
      var3.A(var1.minX, var1.maxY, var1.minZ).p(var4, var5, var6, var7).endVertex();
   }

   private Vector3d T(double var1, double var3, double var5) {
      if (var1 == -0.0) {
         var1 = 0.0;
      }

      if (var3 == -0.0) {
         var3 = 0.0;
      }

      if (var5 == -0.0) {
         var5 = 0.0;
      }

      return new Vector3d(var1, var3, var5);
   }

   private Vector3d a(Vector3d var1, Vector3d var2, double var3) {
      double var5 = var2.x - var1.x;
      double var7 = var2.y - var1.y;
      double var9 = var2.z - var1.z;
      if (!(var5 * var5 < 1.0E-7F)) {
         double var11 = (var3 - var1.x) / var5;
         if (var11 >= 0.0 && var11 <= 1.0) {
            return this.T(var1.x + var5 * var11, var1.y + var7 * var11, var1.z + var9 * var11);
         }
      }

      return null;
   }

   private Vector3d b(Vector3d var1, Vector3d var2, double var3) {
      double var5 = var2.x - var1.x;
      double var7 = var2.y - var1.y;
      double var9 = var2.z - var1.z;
      if (!(var7 * var7 < 1.0E-7F)) {
         double var11 = (var3 - var1.y) / var7;
         if (var11 >= 0.0 && var11 <= 1.0) {
            return this.T(var1.x + var5 * var11, var1.y + var7 * var11, var1.z + var9 * var11);
         }
      }

      return null;
   }

   private Vector3d c(Vector3d var1, Vector3d var2, double var3) {
      double var5 = var2.x - var1.x;
      double var7 = var2.y - var1.y;
      double var9 = var2.z - var1.z;
      if (!(var9 * var9 < 1.0E-7F)) {
         double var11 = (var3 - var1.z) / var9;
         if (var11 >= 0.0 && var11 <= 1.0) {
            return this.T(var1.x + var5 * var11, var1.y + var7 * var11, var1.z + var9 * var11);
         }
      }

      return null;
   }

   private double b(Vector3d var1, Vector3d var2) {
      double var3 = var2.x - var1.x;
      double var5 = var2.y - var1.y;
      double var7 = var2.z - var1.z;
      return var3 * var3 + var5 * var5 + var7 * var7;
   }

   private boolean a(Vector3d var1, Vector3d var2, l.a var3) {
      Vector3d var4 = this.a(var1, var2, var3.minX);
      Vector3d var5 = this.a(var1, var2, var3.maxX);
      Vector3d var6 = this.b(var1, var2, var3.minY);
      Vector3d var7 = this.b(var1, var2, var3.maxY);
      Vector3d var8 = this.c(var1, var2, var3.minZ);
      Vector3d var9 = this.c(var1, var2, var3.maxZ);
      if (var3.f(var4)) {
         var4 = null;
      }

      if (var3.f(var5)) {
         var5 = null;
      }

      if (var3.g(var6)) {
         var6 = null;
      }

      if (var3.g(var7)) {
         var7 = null;
      }

      if (var3.h(var8)) {
         var8 = null;
      }

      if (var3.h(var9)) {
         var9 = null;
      }

      Vector3d var10 = null;
      if (var4 != null) {
         var10 = var4;
      }

      if (var5 != null && (var10 == null || this.b(var1, var5) < this.b(var1, var10))) {
         var10 = var5;
      }

      if (var6 != null && (var10 == null || this.b(var1, var6) < this.b(var1, var10))) {
         var10 = var6;
      }

      if (var7 != null && (var10 == null || this.b(var1, var7) < this.b(var1, var10))) {
         var10 = var7;
      }

      if (var8 != null && (var10 == null || this.b(var1, var8) < this.b(var1, var10))) {
         var10 = var8;
      }

      if (var9 != null && (var10 == null || this.b(var1, var9) < this.b(var1, var10))) {
         var10 = var9;
      }

      return var10 != null;
   }

   public static class a {
      public double minX;
      public double minY;
      public double minZ;
      public double maxX;
      public double maxY;
      public double maxZ;

      public a() {
      }

      public a(double var1, double var3, double var5, double var7, double var9) {
         this.minX = var1 - var7 / 2.0;
         this.maxX = var1 + var7;
         this.minY = var3;
         this.maxY = var3 + var9;
         this.minZ = var5 - var7 / 2.0;
         this.maxZ = var5 + var7;
      }

      public void ae(double var1) {
         this.minX -= var1;
         this.minY -= var1;
         this.minZ -= var1;
         this.maxX += var1;
         this.maxY += var1;
         this.maxZ += var1;
      }

      public boolean f(Vector3d var1) {
         return var1 == null ? true : !(var1.y >= this.minY) || !(var1.y <= this.maxY) || !(var1.z >= this.minZ) || !(var1.z <= this.maxZ);
      }

      public boolean g(Vector3d var1) {
         return var1 == null ? true : !(var1.x >= this.minX) || !(var1.x <= this.maxX) || !(var1.z >= this.minZ) || !(var1.z <= this.maxZ);
      }

      public boolean h(Vector3d var1) {
         return var1 == null ? true : !(var1.x >= this.minX) || !(var1.x <= this.maxX) || !(var1.y >= this.minY) || !(var1.y <= this.maxY);
      }
   }

   public static enum b {
      OUTLINE,
      LINE,
      BOTH;
   }
}
