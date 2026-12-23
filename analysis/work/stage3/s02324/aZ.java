package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;

public class aZ implements awI {
   public static final aZ fq = new aZ();
   private final ave minecraft = ave.A();
   private boolean fr = false;
   private ce fs = null;
   private byte[][][] ft = (byte[][][])null;
   private Map<cj, Integer> fu = new HashMap<>();

   @Override
   public boolean dU() {
      this.fr = !this.fr && this.fs != null;
      return this.fr;
   }

   @Override
   public boolean dV() {
      return this.fr;
   }

   @Override
   public void a(awP var1) {
      this.fr = false;
      this.fs = (ce)var1;
      this.refresh();
   }

   @Override
   public boolean a(Yc var1, UP var2) {
      adm var3 = ((aQG)var1).bJN();
      wn var4 = ((aOu)var2).bJf();
      return var3 instanceof bdb && var4 instanceof bew ? this.a((bdb)var3, (bew)var4) : false;
   }

   @Override
   public void refresh() {
      if (this.fs != null) {
         this.ft = new byte[this.fs.eh().getWidth()][this.fs.U()][this.fs.eh().getLength()];
      } else {
         this.ft = (byte[][][])null;
      }

      this.fu.clear();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private boolean a(bdb var1, bew var2) {
      awE var3 = db.getInstance().getWrapper().getActiveModProfile().getSchematica();
      double var4 = awE.ckV.x - this.fs.em().getX();
      double var6 = awE.ckV.y - this.fs.em().getY();
      double var8 = awE.ckV.z - this.fs.em().getZ();
      int var10 = (int)Math.floor(var4);
      int var11 = (int)Math.floor(var6);
      int var12 = (int)Math.floor(var8);
      int var13 = var3.placeDistance.intValue();
      int var14 = Math.max(0, var10 - var13);
      int var15 = Math.min(this.fs.eh().getWidth() - 1, var10 + var13);
      int var16 = Math.max(0, var11 - var13);
      int var17 = Math.min(this.fs.U() - 1, var11 + var13);
      int var18 = Math.max(0, var12 - var13);
      int var19 = Math.min(this.fs.eh().getLength() - 1, var12 + var13);
      if (var14 <= var15 && var16 <= var17 && var18 <= var19) {
         int var20 = var2.bi.c;
         boolean var21 = var2.av();
         switch (this.fs.ej()) {
            case ALL:
            default:
               break;
            case SINGLE_LAYER:
               if (this.fs.el() > var17 || this.fs.el() < var16) {
                  return false;
               }

               var16 = var17 = this.fs.el();
               break;
            case ALL_BELOW:
               if (this.fs.el() < var16) {
                  return false;
               }

               var17 = this.fs.el();
         }

         this.a(var2, true);
         double var22 = this.minecraft.c.d() - 0.1;
         double var24 = var22 * var22;

         for (cj.a var27 : cj.b(new cj(var14, var16, var18), new cj(var15, var17, var19))) {
            if (!(var27.d(var4, var6, var8) > var24)) {
               try {
                  if (this.a(var3, var1, var2, var27)) {
                     return this.a(var2, var20, var21, true);
                  }
               } catch (Exception var29) {
                  LogManager.getLogger().error("Could not place block!", var29);
                  return this.a(var2, var20, var21, false);
               }
            }
         }

         return this.a(var2, var20, var21, true);
      } else {
         return false;
      }
   }

   private boolean a(bew var1, int var2, boolean var3, boolean var4) {
      var1.bi.c = var2;
      this.a(var1, var3);
      return var4;
   }

   private boolean a(awE var1, bdb var2, bew var3, cj var4) {
      int var5 = var4.n();
      int var6 = var4.o();
      int var7 = var4.p();
      if (this.ft[var5][var6][var7] > 0) {
         this.ft[var5][var6][var7]--;
         return false;
      } else {
         int var8 = this.fs.em().getX() + var5;
         int var9 = this.fs.em().getY() + var6;
         int var10 = this.fs.em().getZ() + var7;
         cj var11 = new cj(var8, var9, var10);
         alz var12 = this.fs.p(var4);
         alz var13 = var2.p(var11);
         afh var14 = var13.c();
         if (bY.a(var12, var13)) {
            bb var18 = be.fw.e(var14);
            if (var18 != null) {
               this.ft[var5][var6][var7] = (byte)var1.timeout.intValue();
               Integer var16 = this.fu.get(var11);
               if (var16 == null) {
                  var16 = 0;
               } else if (var16 >= 10) {
                  return false;
               }

               LogManager.getLogger().trace("Trying to sync block at {} {}", var11, var16);
               boolean var17 = var18.a(var3, this.fs, var4, var2, var11);
               if (var17) {
                  this.fu.put(var11, var16 + 1);
               }

               return var17;
            } else {
               return false;
            }
         } else if (var1.destroyBlocks.isTrue() && !var2.d(var11) && this.minecraft.c.h()) {
            this.minecraft.c.b(var11, cq.a);
            this.ft[var5][var6][var7] = (byte)var1.timeout.intValue();
            return !var1.destroyInstantly.isTrue();
         } else if (this.fs.d(var4)) {
            return false;
         } else if (!var14.a((adm)var2, var11)) {
            return false;
         } else {
            zx var15 = bZ.a(var12, this.fs, var4);
            if (var15 == null || var15.b() == null) {
               LogManager.getLogger().debug("{} is missing a mapping!", var12);
               return false;
            } else if (this.a(var1, var2, var3, var11, var12, var15)) {
               this.ft[var5][var6][var7] = (byte)var1.timeout.intValue();
               return !var1.placeInstantly.isTrue();
            } else {
               return false;
            }
         }
      }
   }

   private boolean a(adm var1, cj var2, cq var3) {
      cj var4 = var2.a(var3);
      alz var5 = var1.p(var4);
      afh var6 = var5.c();
      return var6 != null && var6.t() != arm.a && !(var6 instanceof ahv) && !var6.a(var1, var4);
   }

   private List<cq> a(awE var1, adm var2, cj var3) {
      if (!var1.placeAdjacent.isTrue()) {
         return Arrays.asList(cq.n);
      } else {
         ArrayList var4 = new ArrayList();

         for (cq var8 : cq.n) {
            if (this.a(var2, var3, var8)) {
               var4.add(var8);
            }
         }

         return var4;
      }
   }

   private boolean a(awE var1, bdb var2, bew var3, cj var4, alz var5, zx var6) {
      if (var6.b() instanceof yv) {
         return false;
      } else {
         bj var7 = bk.fE.a(var5, var6);
         if (var7 != null && !var7.b(var5, var3, var4, var2)) {
            return false;
         } else {
            List var8 = this.a(var1, var2, var4);
            if (var8.size() == 0) {
               return false;
            } else {
               cq var9;
               float var10;
               float var11;
               float var12;
               int var13;
               if (var7 != null) {
                  List var14 = var7.a(var8, var5);
                  if (var14.size() == 0) {
                     return false;
                  }

                  var9 = (cq)var14.get(0);
                  var10 = var7.k(var5);
                  var11 = var7.l(var5);
                  var12 = var7.m(var5);
                  var13 = var7.d(var5);
               } else {
                  var9 = (cq)var8.get(0);
                  var10 = 0.5F;
                  var11 = 0.5F;
                  var12 = 0.5F;
                  var13 = 0;
               }

               return !this.a(var1, var3.bi, var6) ? false : this.a(var1, var2, var3, var4, var9, var10, var11, var12, var13);
            }
         }
      }
   }

   private boolean a(awE var1, bdb var2, bew var3, cj var4, cq var5, float var6, float var7, float var8, int var9) {
      zx var10 = var3.bZ();
      if (!this.minecraft.c.h() && var10 != null && var10.b <= var9) {
         return false;
      } else {
         cj var12 = var4.a(var5);
         cq var13 = var5.d();
         aui var14 = new aui(var12.n() + var6, var12.o() + var7, var12.p() + var8);
         boolean var11 = this.a(var1, var2, var3, var10, var12, var13, var14);

         for (int var15 = 0; var11 && var15 < var9; var15++) {
            var11 = this.a(var1, var2, var3, var10, var12, var13, var14);
         }

         if (var10 != null && var10.b == 0 && var11) {
            var3.bi.a[var3.bi.c] = null;
         }

         return var11;
      }
   }

   private boolean a(awE var1, bdb var2, bew var3, zx var4, cj var5, cq var6, aui var7) {
      if (var1.headRotationEnabled.isTrue()) {
         aY.b(var7, var3);
      }

      boolean var8 = this.minecraft.c.a(var3, var2, var4, var5, var6, var7);
      if (var8) {
         var3.bw();
      }

      return var8;
   }

   private void a(bew var1, boolean var2) {
      var1.c(var2);
      var1.a.a(new is(var1, var2 ? is.a.a : is.a.b));
   }

   private boolean a(awE var1, wm var2, zx var3) {
      return this.a(var1, var2, var3, true);
   }

   private boolean a(awE var1, wm var2, zx var3, boolean var4) {
      int var5 = this.a(var2, var3);
      if (this.minecraft.c.h() && (var5 < 0 || var5 >= 9) && var1.clf.size() > 0) {
         var2.c = this.a(var1);
         var2.a(var2.c, var3.k());
         this.minecraft.c.a(var2.a(var2.c), 36 + var2.c);
         return true;
      } else if (var5 >= 0 && var5 < 9) {
         var2.c = var5;
         return true;
      } else {
         return var4 && var5 >= 9 && var5 < 36 && this.a(var1, var5) ? this.a(var1, var2, var3, false) : false;
      }
   }

   private int a(wm var1, zx var2) {
      for (int var3 = 0; var3 < var1.a.length; var3++) {
         if (var1.a[var3] != null && var1.a[var3].a(var2)) {
            return var3;
         }
      }

      return -1;
   }

   private boolean a(awE var1, int var2) {
      if (var1.clf.size() > 0) {
         int var3 = this.a(var1);
         this.k(var2, var3);
         return true;
      } else {
         return false;
      }
   }

   private int a(awE var1) {
      Integer var2 = var1.clf.poll();
      if (var2 == null) {
         return 8;
      } else {
         int var3 = var2 % 9;
         var1.clf.offer(var3);
         return var3;
      }
   }

   private void k(int var1, int var2) {
      this.minecraft.c.a(this.minecraft.h.bj.d, var1, var2, 2, this.minecraft.h);
   }
}
