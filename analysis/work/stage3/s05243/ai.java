package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.awt.Color;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Objects;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.Wf;
import net.badlion.a.XH;
import net.badlion.a.Xe;
import net.badlion.a.Xk;
import net.badlion.a.Yc;
import net.badlion.a.db;
import net.badlion.clientcommon.util.bi;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL11;

public class ai {
   private static final int bJY = 3;
   private static final int bJZ = 19;
   private static final int bKa = 9;
   private final transient Wf ja;
   private transient boolean bKb = false;
   private transient boolean bKc = false;
   private transient Xe bKd;
   private transient Xk bKe;
   private transient Xk bKf;
   private transient List<ai.b> bKg = new ArrayList<>();
   private final transient Color lineColor = Color.RED;
   private final transient Color bKh = Color.GREEN;
   private transient UI bKi;
   private transient boolean bKj = false;
   private transient int adj = 0;

   public ai() {
      this.ja = db.ja;
   }

   public void run() {
      if (++this.adj % 20 == 0) {
         this.adj = 0;
         UP var1 = db.minecraft.UP();
         Yc var2 = db.minecraft.kA();
         if (var1 != null && var2 != null) {
            db.jp.l(() -> {
               this.bKb = this.bKc;
               boolean var3 = false;
               ArrayList var4 = new ArrayList();
               ArrayList var5 = new ArrayList();

               for (UI var7 : var2.e(var1.lO() - 25.0, 67.0, var1.lQ() - 25.0, var1.lO() + 25.0, 68.0, var1.lQ() + 25.0)) {
                  if (var7.WV()) {
                     var4.add(var7);
                  } else if (var7.WW()) {
                     var5.add(var7);
                  }
               }

               if (!var4.isEmpty() && !var5.isEmpty()) {
                  UI var20 = (UI)var4.get(0);
                  this.bKi = var20;
                  this.bKf = new XH((int)Math.floor(var20.lO()), 67, (int)Math.floor(var20.lQ()));

                  label178:
                  for (UI var8 : var5) {
                     if (this.R(var8)) {
                        Iterable var9 = XH.b(new XH((int)var1.lO() - 27, 67, (int)var1.lQ() - 27), new XH((int)var1.lO() + 27, 67, (int)var1.lQ() + 27));
                        Iterator var10 = var9.iterator();

                        while (true) {
                           ai.b var13;
                           char[][] var14;
                           label124:
                           while (true) {
                              if (!var10.hasNext()) {
                                 continue label178;
                              }

                              Xk var11 = (Xk)var10.next();
                              Xk var12 = var11.M(0, 2, 0);
                              if (var2.k(var11).alW().afN() && var2.k(var12).alW().akD().aar()) {
                                 var3 = true;
                                 this.bKc = true;
                                 if (!this.bKb) {
                                    this.bKe = var11;
                                    var13 = null;
                                    this.bKd = var2.k(var12).kD();
                                    var14 = new char[19][19];
                                    switch (this.bKd) {
                                       case NORTH:
                                          int var24 = this.bKe.getZ() + 3;

                                          for (int var28 = 0; var28 < 19; var28++) {
                                             int var32 = this.bKe.getX() - 9;

                                             for (int var35 = 0; var35 < 19; var35++) {
                                                XH var38 = new XH(var32, 67, var24);
                                                if (!var2.k(var38).alW().akK()) {
                                                   var14[var28][var35] = 'X';
                                                } else if (this.bKf.getX() == var38.getX() && this.bKf.getZ() == var38.getZ()) {
                                                   var13 = new ai.b(var28, var35, null);
                                                }

                                                var32++;
                                             }

                                             var24++;
                                          }
                                          break label124;
                                       case EAST:
                                          int var23 = this.bKe.getX() - 3;
                                          int var27 = 0;

                                          while (true) {
                                             if (var27 >= 19) {
                                                break label124;
                                             }

                                             int var31 = this.bKe.getZ() - 9;

                                             for (int var34 = 0; var34 < 19; var34++) {
                                                XH var37 = new XH(var23, 67, var31);
                                                if (!var2.k(var37).alW().akK()) {
                                                   var14[var27][var34] = 'X';
                                                } else if (this.bKf.getX() == var37.getX() && this.bKf.getZ() == var37.getZ()) {
                                                   var13 = new ai.b(var27, var34, null);
                                                }

                                                var31++;
                                             }

                                             var23--;
                                             var27++;
                                          }
                                       case SOUTH:
                                          int var22 = this.bKe.getZ() - 3;
                                          int var26 = 0;

                                          while (true) {
                                             if (var26 >= 19) {
                                                break label124;
                                             }

                                             int var30 = this.bKe.getX() + 9;

                                             for (int var33 = 0; var33 < 19; var33++) {
                                                XH var36 = new XH(var30, 67, var22);
                                                if (!var2.k(var36).alW().akK()) {
                                                   var14[var26][var33] = 'X';
                                                } else if (this.bKf.getX() == var36.getX() && this.bKf.getZ() == var36.getZ()) {
                                                   var13 = new ai.b(var26, var33, null);
                                                }

                                                var30--;
                                             }

                                             var22--;
                                             var26++;
                                          }
                                       case WEST:
                                          int var15 = this.bKe.getX() + 3;

                                          for (int var16 = 0; var16 < 19; var16++) {
                                             int var17 = this.bKe.getZ() + 9;

                                             for (int var18 = 0; var18 < 19; var18++) {
                                                XH var19 = new XH(var15, 67, var17);
                                                if (!var2.k(var19).alW().akK()) {
                                                   var14[var16][var18] = 'X';
                                                } else if (this.bKf.getX() == var19.getX() && this.bKf.getZ() == var19.getZ()) {
                                                   var13 = new ai.b(var16, var18, null);
                                                }

                                                var17--;
                                             }

                                             var15++;
                                          }
                                       default:
                                          break label124;
                                    }
                                 }
                              }
                           }

                           ArrayList var25 = new ArrayList();

                           for (int var29 = 0; var29 < 19; var29++) {
                              if (var14[0][var29] != 'X') {
                                 var25.add(new ai.b(0, var29, null));
                              }
                           }

                           if (var13 != null) {
                              this.bKg = this.a(var14, var13, var25);
                           }
                        }
                     }
                  }
               }

               if (!var3) {
                  this.reset();
               }
            });
         }
      }
   }

   private boolean R(UI var1) {
      return var1.WX().ZZ() && Math.abs(var1.lO() - this.bKf.getX()) < 1.0 && Math.abs(var1.lQ() - this.bKf.getZ()) < 1.0;
   }

   public void reset() {
      this.bKc = false;
      this.bKe = null;
      this.bKd = null;
      this.bKb = false;
      if (this.bKg != null) {
         this.bKg.clear();
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void render() {
      if (this.bKg != null && !this.bKg.isEmpty()) {
         this.bKj = false;

         for (int var1 = 0; var1 < this.bKg.size() - 1; var1++) {
            Vector3d var2 = null;
            Vector3d var3 = null;
            ai.b var4 = this.bKg.get(var1);
            ai.b var5 = this.bKg.get(var1 + 1);
            switch (this.bKd) {
               case NORTH:
                  var2 = bi.Z(this.bKe.getX() - 8.5 + var4.column, 67.5, this.bKe.getZ() + 3.5 + var4.row);
                  var3 = bi.Z(this.bKe.getX() - 8.5 + var5.column, 67.5, this.bKe.getZ() + 3.5 + var5.row);
                  break;
               case EAST:
                  var2 = bi.Z(this.bKe.getX() - 2.5 - var4.row, 67.5, this.bKe.getZ() - 8.5 + var4.column);
                  var3 = bi.Z(this.bKe.getX() - 2.5 - this.bKg.get(var1 + 1).row, 67.5, this.bKe.getZ() - 8.5 + var5.column);
                  break;
               case SOUTH:
                  var2 = bi.Z(this.bKe.getX() + 9.5 - var4.column, 67.5, this.bKe.getZ() - 2.5 - var4.row);
                  var3 = bi.Z(this.bKe.getX() + 9.5 - this.bKg.get(var1 + 1).column, 67.5, this.bKe.getZ() - 2.5 - var5.row);
                  break;
               case WEST:
                  var2 = bi.Z(this.bKe.getX() + 3.5 + var4.row, 67.5, this.bKe.getZ() + 9.5 - var4.column);
                  var3 = bi.Z(this.bKe.getX() + 3.5 + var5.row, 67.5, this.bKe.getZ() + 9.5 - var5.column);
            }

            if (!this.a(var2, var3, var1)) {
               this.a(var2, var3, var4.bKl ? this.bKh : this.lineColor, 5, true);
            }
         }

         if (!this.bKj && this.bKi.lO() == this.bKi.Xu() && this.bKi.lQ() == this.bKi.Xw()) {
            this.reset();
         }
      } else {
         this.bKc = false;
      }
   }

   private boolean a(Vector3dc var1, Vector3dc var2, int var3) {
      if (this.b(var1, var2)) {
         this.bKj = true;
      }

      if (Math.floor(this.bKi.lO()) == Math.floor(var1.x()) && Math.floor(this.bKi.lQ()) == Math.floor(var1.z())) {
         this.bKg.get(var3).bKl = true;
      } else if (Math.floor(this.bKi.lO()) == Math.floor(var2.x()) && Math.floor(this.bKi.lQ()) == Math.floor(var2.z())) {
         this.bKg.remove(var3);
         return true;
      }

      return false;
   }

   private boolean b(Vector3dc var1, Vector3dc var2) {
      if (var1.x() > var2.x()) {
         return this.bKi.lO() >= var2.x() && this.bKi.lO() <= var1.x() && this.bKi.lQ() == var1.z();
      } else if (var1.x() < var2.x()) {
         return this.bKi.lO() <= var2.x() && this.bKi.lO() >= var1.x() && this.bKi.lQ() == var1.z();
      } else if (var1.z() > var2.z()) {
         return this.bKi.lQ() <= var1.z() && this.bKi.lQ() >= var2.z() && this.bKi.lO() == var1.x();
      } else {
         return !(var1.z() < var2.z()) ? false : this.bKi.lQ() >= var1.z() && this.bKi.lQ() <= var2.z() && this.bKi.lO() == var1.x();
      }
   }

   private void a(Vector3dc var1, Vector3dc var2, Color var3, int var4, boolean var5) {
      Vector3d var6 = bi.l(db.ja.afe());
      db.iW.aes();
      db.iW.b(var6.negate());
      db.iW.aen();
      db.iW.adS();
      db.iW.aea();
      db.iW.n(770, 771, 1, 0);
      GL11.glLineWidth(var4);
      if (!var5) {
         GL11.glDisable(2929);
         db.iW.dM(false);
      }

      db.iW.color(var3.getRed() / 255.0F, var3.getGreen() / 255.0F, var3.getBlue() / 255.0F, var3.getAlpha() / 255.0F);
      this.ja.a(3, Wf.a.POSITION);
      this.ja.A(var1.x(), var1.y(), var1.z()).endVertex();
      this.ja.A(var2.x(), var2.y(), var2.z()).endVertex();
      this.ja.RH();
      if (!var5) {
         GL11.glEnable(2929);
         db.iW.dM(true);
      }

      db.iW.adZ();
      db.iW.adT();
      db.iW.aem();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aet();
   }

   private List<ai.b> a(char[][] var1, ai.b var2, List<ai.b> var3) {
      HashMap var4 = new HashMap();
      LinkedList var5 = new LinkedList();
      var4.put(var2, null);
      var5.add(var2);

      while (!var5.isEmpty() && var5.size() <= 1000000) {
         ai.b var6 = (ai.b)var5.poll();

         for (ai.a var10 : ai.a.values()) {
            ai.b var11 = this.a(var1, var6, var10);
            if (!var4.containsKey(var11) && var11 != null) {
               var5.add(var11);
               var4.put(var11, var6);

               for (ai.b var13 : var3) {
                  if (var11.column == var13.column) {
                     ArrayList var14 = new ArrayList();
                     ai.b var15 = var11;
                     var14.add(new ai.b(0, var11.column, null));

                     while (var15 != null) {
                        var14.add(0, var15);
                        var15 = (ai.b)var4.get(var15);
                     }

                     return var14;
                  }
               }
            }
         }
      }

      return null;
   }

   private ai.b a(char[][] var1, ai.b var2, ai.a var3) {
      switch (var3) {
         case UP:
            for (int var7 = var2.row; var7 >= 0; var7--) {
               if (var1[var7][var2.column] == 'X') {
                  return new ai.b(var7 + 1, var2.column, null);
               }
            }

            return new ai.b(0, var2.column, null);
         case DOWN:
            for (int var6 = var2.row; var6 <= 18; var6++) {
               if (var1[var6][var2.column] == 'X') {
                  return new ai.b(var6 - 1, var2.column, null);
               }
            }

            return new ai.b(var1.length, var2.column, null);
         case LEFT:
            for (int var5 = var2.column; var5 >= 0; var5--) {
               if (var1[var2.row][var5] == 'X') {
                  return new ai.b(var2.row, var5 + 1, null);
               }
            }

            return new ai.b(var2.row, 0, null);
         case RIGHT:
            for (int var4 = var2.column; var4 <= 18; var4++) {
               if (var1[var2.row][var4] == 'X') {
                  return new ai.b(var2.row, var4 - 1, null);
               }
            }

            return new ai.b(var2.row, 18, null);
         default:
            return null;
      }
   }

   private static enum a {
      UP,
      DOWN,
      LEFT,
      RIGHT;
   }

   private static class b {
      public int row;
      public int column;
      public boolean bKl = false;

      private b(int var1, int var2) {
         this.row = var1;
         this.column = var2;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            ai.b var2 = (ai.b)var1;
            return this.row == var2.row && this.column == var2.column && this.bKl == var2.bKl;
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.row, this.column, this.bKl);
      }
   }
}
