package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Wf;
import net.badlion.a.XH;
import net.badlion.a.XW;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.Yk;
import net.badlion.a.db;
import net.badlion.clientcommon.util.bi;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class as {
   private static final int bLi = 9;
   private static final int bLj = 3;
   private static final int bLk = 3;
   private static final int bLl = 6;
   private static final int bLm = 72;
   private static final int bLn = 114;
   private static final int bLo = 33;
   private transient Vector3d bLp;
   private transient Vector3d bLq;
   private transient int axv = 0;
   private transient int bLr = 1;
   private transient Xe bLs;
   private transient boolean bBj = false;
   private transient Xk bLt;
   private transient char[][] bLu = new char[3][3];

   public void run() {
      if (++this.axv % 20 == 0) {
         UP var1 = db.minecraft.UP();
         Yc var2 = db.minecraft.kA();
         if (var1 != null && var2 != null) {
            List var3 = this.a(var2, var1.Zm());
            if (var3.isEmpty()) {
               if (this.bLs != null) {
                  this.reset();
               }
            } else if (var3.size() != 9) {
               if (this.gu(var3.size())) {
                  boolean var4 = false;

                  for (UI var6 : var3) {
                     Vg var7 = var6.Xb();
                     Yk var8 = var7.aba();
                     this.bLs = var6.Xc();
                     if (this.bLs != null && (var6.Xc() == Xe.SOUTH || var6.Xc() == Xe.WEST)) {
                        this.bLr = -1;
                     }

                     var4 = this.ag(var6.lO());
                     int var9 = this.a(var2, var6, var4);
                     int var10 = this.T(var6);
                     if (var9 == -1 || var10 == -1) {
                        return;
                     }

                     this.bLu[var10][var9] = this.c(var8);
                  }

                  int var12 = this.aRc() - 1;
                  if (this.bLt != null) {
                     double var13 = var4 ? this.bLt.getX() - this.bLr * (var12 % 3) : this.bLt.getX();
                     double var14 = 72.0 - Math.floor(var12 / 3);
                     double var15 = !var4 ? this.bLt.getZ() - this.bLr * (var12 % 3) : this.bLt.getZ();
                     switch (this.bLs) {
                        case NORTH:
                           var15 += 0.5;
                           break;
                        case EAST:
                           var13 -= 0.5;
                           break;
                        case WEST:
                           var13 += 0.5;
                           break;
                        case SOUTH:
                           var15 -= 0.5;
                     }

                     this.bLp = new Vector3d(var13 + 0.15, var14 + 0.15, var15 + 0.15);
                     this.bLq = new Vector3d(var13 + 0.85, var14 + 0.85, var15 + 0.85);
                     this.bBj = true;
                  }
               } else {
                  this.bBj = false;
               }
            }
         }
      }
   }

   private char c(Yk var1) {
      int var2 = var1.eb(8256);
      if (var2 == 114) {
         return 'X';
      } else {
         return (char)(var2 == 33 ? 'O' : '\u0000');
      }
   }

   private boolean ag(double var1) {
      return var1 % 0.5 == 0.0;
   }

   private int a(Yc var1, UI var2, boolean var3) {
      XH var4 = new XH((int)Math.floor(var2.lO()), (int)var2.lP(), (int)Math.floor(var2.lQ()));

      for (int var5 = 2; var5 >= 0; var5--) {
         Xk var6;
         if (var3) {
            var6 = var4.M(this.bLr * var5, 0, 0);
         } else {
            var6 = var4.M(0, 0, this.bLr * var5);
         }

         XW var7 = var1.k(var6).alW();
         if (var7.akK() || db.minecraft.UW().b(UX.STONE_BUTTON).kC().a(var7.akD())) {
            this.bLt = var6;
            return var5;
         }
      }

      return -1;
   }

   private int T(UI var1) {
      for (int var2 = 0; var2 < 3; var2++) {
         if (var1.lP() == 72 - var2 + 0.5) {
            return var2;
         }
      }

      return -1;
   }

   private boolean gu(int var1) {
      return var1 != 9 && var1 % 2 == 1;
   }

   public void reset() {
      this.bLu = new char[3][3];
      this.bLs = null;
      this.bBj = false;
   }

   private List<UI> a(Yc var1, Vector3dc var2) {
      List var3 = var1.e(var2.x() - 6.0, var2.y() - 6.0, var2.z() - 6.0, var2.x() + 6.0, var2.y() + 6.0, var2.z() + 6.0);
      ArrayList var4 = new ArrayList();

      for (UI var6 : var3) {
         if (var6.Xa()) {
            Vg var7 = var6.Xb();
            if (var7 != null && var7.kC().aau()) {
               Yk var8 = var7.aba();
               if (var8 != null) {
                  var4.add(var6);
               }
            }
         }
      }

      return var4;
   }

   public void render() {
      if (this.bBj && this.bLp != null && this.bLq != null) {
         Vector3d var1 = bi.l(db.ja.afe());
         db.iW.aes();
         db.iW.b(var1.negate());
         db.iW.aen();
         db.iW.adZ();
         db.iW.adS();
         db.iW.n(770, 771, 1, 0);
         GL11.glLineWidth(2.0F);
         this.c(this.bLp, this.bLq);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         db.iW.aem();
         db.iW.aea();
         db.iW.adT();
         db.iW.aet();
      }
   }

   private void c(Vector3d var1, Vector3d var2) {
      net.badlion.clientcommon.util.W.a(db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().tictactoeIndicatorColor.Ay());
      Wf var3 = db.ja;
      var3.a(7, Wf.a.POSITION);
      var3.A(var2.x, var1.y, var2.z).endVertex();
      var3.A(var2.x, var2.y, var2.z).endVertex();
      var3.A(var1.x, var2.y, var2.z).endVertex();
      var3.A(var1.x, var1.y, var2.z).endVertex();
      var3.RH();
      var3.a(7, Wf.a.POSITION);
      var3.A(var1.x, var1.y, var1.z).endVertex();
      var3.A(var1.x, var2.y, var1.z).endVertex();
      var3.A(var2.x, var2.y, var1.z).endVertex();
      var3.A(var2.x, var1.y, var1.z).endVertex();
      var3.RH();
      var3.a(7, Wf.a.POSITION);
      var3.A(var1.x, var2.y, var1.z).endVertex();
      var3.A(var1.x, var2.y, var2.z).endVertex();
      var3.A(var2.x, var2.y, var2.z).endVertex();
      var3.A(var2.x, var2.y, var1.z).endVertex();
      var3.RH();
      var3.a(7, Wf.a.POSITION);
      var3.A(var1.x, var1.y, var2.z).endVertex();
      var3.A(var1.x, var1.y, var1.z).endVertex();
      var3.A(var2.x, var1.y, var1.z).endVertex();
      var3.A(var2.x, var1.y, var2.z).endVertex();
      var3.RH();
      var3.a(7, Wf.a.POSITION);
      var3.A(var2.x, var1.y, var2.z).endVertex();
      var3.A(var2.x, var1.y, var1.z).endVertex();
      var3.A(var2.x, var2.y, var1.z).endVertex();
      var3.A(var2.x, var2.y, var2.z).endVertex();
      var3.RH();
      var3.a(7, Wf.a.POSITION);
      var3.A(var1.x, var1.y, var1.z).endVertex();
      var3.A(var1.x, var1.y, var2.z).endVertex();
      var3.A(var1.x, var2.y, var2.z).endVertex();
      var3.A(var1.x, var2.y, var1.z).endVertex();
      var3.RH();
   }

   private int aRc() {
      HashMap var1 = new HashMap();

      for (int var2 = 0; var2 < this.bLu.length; var2++) {
         for (int var3 = 0; var3 < this.bLu[var2].length; var3++) {
            if (this.bLu[var2][var3] == 0) {
               this.bLu[var2][var3] = 'O';
               int var4 = this.a(this.bLu, false, 0);
               this.bLu[var2][var3] = 0;
               var1.put(var2 * 3 + var3 + 1, var4);
            }
         }
      }

      return var1.isEmpty() ? 0 : Collections.max(var1.entrySet(), new at(this)).getKey();
   }

   private boolean a(char[][] var1) {
      for (char[] var5 : var1) {
         for (char var9 : var5) {
            if (var9 == 0) {
               return true;
            }
         }
      }

      return false;
   }

   private int b(char[][] var1) {
      for (int var2 = 0; var2 < 3; var2++) {
         if (var1[var2][0] == var1[var2][1] && var1[var2][0] == var1[var2][2]) {
            if (var1[var2][0] == 'X') {
               return -10;
            }

            if (var1[var2][0] == 'O') {
               return 10;
            }
         }
      }

      for (int var3 = 0; var3 < 3; var3++) {
         if (var1[0][var3] == var1[1][var3] && var1[0][var3] == var1[2][var3]) {
            if (var1[0][var3] == 'X') {
               return -10;
            }

            if (var1[0][var3] == 'O') {
               return 10;
            }
         }
      }

      if (var1[0][0] == var1[1][1] && var1[0][0] == var1[2][2]) {
         if (var1[0][0] == 'X') {
            return -10;
         }

         if (var1[0][0] == 'O') {
            return 10;
         }
      } else if (var1[0][2] == var1[1][1] && var1[0][2] == var1[2][0]) {
         if (var1[0][2] == 'X') {
            return -10;
         }

         if (var1[0][2] == 'O') {
            return 10;
         }
      }

      return 0;
   }

   private int a(char[][] var1, boolean var2, int var3) {
      int var4 = this.b(var1);
      if (var4 != 10 && var4 != -10) {
         if (!this.a(var1)) {
            return 0;
         } else if (var2) {
            int var8 = -1000;

            for (int var9 = 0; var9 < 3; var9++) {
               for (int var10 = 0; var10 < 3; var10++) {
                  if (var1[var9][var10] == 0) {
                     var1[var9][var10] = 'O';
                     var8 = Math.max(var8, this.a(var1, false, var3 + 1));
                     var1[var9][var10] = 0;
                  }
               }
            }

            return var8;
         } else {
            int var5 = 1000;

            for (int var6 = 0; var6 < 3; var6++) {
               for (int var7 = 0; var7 < 3; var7++) {
                  if (var1[var6][var7] == 0) {
                     var1[var6][var7] = 'X';
                     var5 = Math.min(var5, this.a(var1, true, var3 + 1));
                     var1[var6][var7] = 0;
                  }
               }
            }

            return var5;
         }
      } else {
         return var4;
      }
   }
}
