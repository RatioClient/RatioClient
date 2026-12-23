package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.concurrent.Future;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class arS {
   private static final int w = 9;
   private static final int h = 20;
   private static final int middle = 4;
   private final transient asa.a[][] bUW = new asa.a[20][9];
   private final transient List<XH> bUX = new ArrayList<>();
   private transient Xe bUY;
   private transient List<asa.b> bBq = new ArrayList<>();
   private transient XH bUZ;
   private transient XH bVa;
   private transient int bVb;
   private transient int bVc;
   private transient int bVd;
   private transient int adj = 0;
   private transient boolean bVe = false;
   private transient boolean bVf = false;
   private transient Future<?> bVg;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean k(alH var1) {
      Yc var2 = db.minecraft.kA();
      if (var2 == null) {
         return false;
      } else {
         if (var1 != null && var1.aLP() != null && var1.aLL() != null && var1.aLL().equals("Ice-Path")) {
            alJ var3 = var1.aLP();
            Xk var4 = db.minecraft.Vr().T(29, 75, 15);
            var4 = akS.a(var4, var3, akS.a(var3, var1.getComponents()));
            Xe var5;
            switch (var3) {
               case NORTH_WEST:
                  var5 = Xe.WEST;
                  break;
               case NORTH_EAST:
                  var5 = Xe.NORTH;
                  break;
               case SOUTH_WEST:
                  var5 = Xe.SOUTH;
                  break;
               case SOUTH_EAST:
                  var5 = Xe.EAST;
                  break;
               default:
                  var5 = Xe.NORTH;
            }

            this.reset();
            this.bVf = true;
            this.bUY = var5;
            this.bVb = var4.getX();
            this.bVc = 75;
            this.bVd = var4.getZ();
         }

         return false;
      }
   }

   public void aZt() {
      Yc var1 = db.minecraft.kA();
      UP var2 = db.minecraft.UP();
      if (var1 != null && var2 != null) {
         if (this.adj % 20 == 0) {
            if (!this.bVe && this.bVg == null) {
               int var3 = (int)var2.lO();
               int var4 = (int)var2.lP();
               int var5 = (int)var2.lQ();
               if (this.bVf) {
                  this.bVg = db.jp.l(() -> {
                     this.bUX.clear();
                     this.bBq.clear();
                     System.out.println(this.bUY);
                     byte var5x = 3;
                     XH var6x = new XH(var3, var4, var5);
                     XH var7x = new XH(this.bVb, this.bVc, this.bVd);
                     int var8 = this.bVc - 3 - 1;
                     var7x.dX(var8);
                     switch (this.bUY) {
                        case NORTH:
                           this.a(var7x, 4, -3);
                           byte var16 = -1;
                           byte var20 = -1;
                           this.a(var1, var6x, var7x, var16, var20, true);
                           break;
                        case SOUTH:
                           this.a(var7x, -4, -3);
                           byte var15 = 1;
                           byte var19 = 1;
                           this.a(var1, var6x, var7x, var15, var19, true);
                           break;
                        case WEST:
                           this.a(var7x, -3, -4);
                           byte var18 = -1;
                           byte var14 = 1;
                           this.a(var1, var6x, var7x, var14, var18, false);
                           break;
                        case EAST:
                           this.a(var7x, 3, 4);
                           byte var10 = 1;
                           byte var9x = -1;
                           this.a(var1, var6x, var7x, var9x, var10, false);
                           break;
                        default:
                           return;
                     }

                     asa.a[][] var17 = this.bUW;
                     asa.a[][] var21 = Arrays.copyOfRange(var17, 0, 9);
                     asa.a[][] var11 = Arrays.copyOfRange(var17, 9, 16);
                     asa.a[][] var12 = Arrays.copyOfRange(var17, 16, var17.length);
                     ArrayList var13 = new ArrayList();
                     var13.addAll(new asa(var12).baa());
                     var13.addAll(new asa(var11).baa());
                     var13.addAll(new asa(var21).baa());
                     this.bBq = var13;
                     this.bVe = !var13.isEmpty();
                  });
               }
            }

            if (this.bVe && !this.bBq.isEmpty()) {
               int var7 = 0;

               for (XH var9 : this.bUX) {
                  XW var6 = var1.k(var9).alW();
                  if (var6.akQ() || var6.akR()) {
                     var7++;
                  }
               }

               if (var7 == this.bBq.size()) {
                  this.bBq.clear();
               }
            }

            this.adj = 0;
         }

         this.adj++;
      }
   }

   public void render() {
      UP var1 = db.minecraft.UP();
      if (this.bUZ != null && this.bVa != null && var1 != null && !this.bBq.isEmpty()) {
         if (this.j(var1.Zm()) > 1225.0) {
            return;
         }

         Wf var2 = db.ja;
         Vector3d var3 = net.badlion.clientcommon.util.bi.l(db.ja.afe());
         db.iW.aes();
         db.iW.adZ();
         db.iW.aW(770, 771);
         db.iW.aen();
         GL11.glLineWidth(this.getLineWidth());
         db.iW.b(var3.negate());
         net.badlion.clientcommon.util.U var4 = this.aZL().Ay();
         var2.a(3, Wf.a.POSITION_COLOR);

         for (asa.b var6 : this.bBq) {
            XH var7 = var6.bae();
            var2.A(var7.getX() + 0.5, var7.getY() + 1.01, var7.getZ() + 0.5).p(var4.getRed(), var4.getGreen(), var4.getBlue(), var4.getAlpha()).endVertex();
         }

         var2.RH();
         db.iW.aem();
         db.iW.aea();
         db.iW.aet();
      }
   }

   private void a(Yc var1, XH var2, XH var3, int var4, int var5, boolean var6) {
      int var7 = 0;
      int var8 = var3.getX();
      int var9 = var3.getZ();

      for (int var10 = 0; var10 < 20; var10++) {
         int var11 = var3.getY();
         int var12 = var9 + var10 * var5;
         if (var6) {
            var3.dY(var12);
         } else {
            var12 = var8 + var10 * var5;
            var3.dW(var12);
         }

         for (int var13 = 0; var13 < 9; var13++) {
            int var14 = var8 + var13 * var4;
            if (var6) {
               var3.dW(var14);
               var2.Q(var14, var11 + 1, var12);
            } else {
               var14 = var9 + var13 * var4;
               var3.dY(var14);
               var2.Q(var12, var11 + 1, var14);
            }

            this.a(var1, var2, var3, var7, var10, var11, var13);
            var7++;
         }
      }
   }

   private void a(Yc var1, XH var2, XH var3, int var4, int var5, int var6, int var7) {
      XH var8 = new XH(var3);
      XW var9 = var1.k(var8).alW();
      XW var10 = var1.k(var2).alW();
      if (var7 > 0 && var7 < 8 && this.a(var9, var10)) {
         this.bUW[var5][var7] = new asa.a(0, var8);
         if (var9.akR()) {
            var3.dX(var6 - 1);
         }

         if (var4 == 4) {
            this.bUZ = var8;
         } else {
            this.bVa = var8;
         }
      } else {
         this.bUW[var5][var7] = new asa.a(-1, var8);
      }
   }

   private void a(XH var1, int var2, int var3) {
      var1.dW(this.bVb + var2);
      var1.dY(this.bVd + var3);
   }

   private boolean a(XW var1, XW var2) {
      return var1.akP() && var2.akK() || var1.akQ() && var2.akK() || var1.akR();
   }

   private aCN aZL() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.iceFillSolverColor;
   }

   private float getLineWidth() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.iceFillSolverLineWidth.floatValue();
   }

   public void reset() {
      this.bBq.clear();
      this.bUX.clear();
      this.bVe = false;
      this.bVf = false;
      this.bVg = null;
   }

   public double j(Vector3dc var1) {
      double var2 = var1.x() - this.bVb;
      double var4 = var1.y() - this.bVc;
      double var6 = var1.z() - this.bVd;
      return var2 * var2 + var4 * var4 + var6 * var6;
   }
}
