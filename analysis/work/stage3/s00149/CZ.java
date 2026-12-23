package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class CZ {
   private final yM Hv;
   private final int abZ;
   private Da aca;
   private int acb;
   private int acc;
   private int acd;
   private int ace;
   private long acf = -1L;
   private Da acg;
   private final List<CY> ach = new ArrayList<>();

   public CZ(yM var1, int var2) {
      this.Hv = var1;
      this.abZ = var2;
   }

   public void a(CY var1) {
      if (!this.ach.contains(var1)) {
         this.ach.add(var1);
      }
   }

   public void b(CY var1) {
      this.ach.remove(var1);
   }

   public void update() {
      if (this.aca != null && this.aca.BP() != null) {
         int var1 = yQ.aD(db.minecraft.kY());
         int var2 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
         float var3 = var1 - this.acb;
         float var4 = var2 - this.acc;
         float var5 = var3 - this.aca.BP().nt();
         float var6 = var4 - this.aca.BP().nu();
         this.aca.BP().w(var5, var6);
         this.aca.BP().nL();
         CY var7 = null;
         if (this.acd != var1 && this.ace != var2) {
            this.acg = null;

            for (CY var9 : this.ach) {
               if (var9.H(var1, var2) && (var9.equals(this.aca.Ds()) || var9.Dk())) {
                  Da var10 = this.a(var9, var1, var2);
                  CY.a var11 = var9.Dj();
                  if (var11 != null) {
                     var11.onMove(this.aca, var10, var10 == null ? null : var10.Ds());
                  }

                  if (var10 != null) {
                     var9.c(this.aca, var10);
                  } else if (!this.a(var1, var2, this.aca.BP()) && !var9.equals(this.aca.Ds())) {
                     var9.a(this.aca);
                  }

                  this.acg = var10;
                  var7 = var9;
                  break;
               }

               if (var9 != this.aca.Ds() && var9.Df().contains(this.aca)) {
                  var9.Df().remove(this.aca);
                  var9.refresh();
                  var9.bm(true);
               }
            }

            if (var7 == null) {
               CY.a var12 = this.aca.Ds().Dj();
               if (var12 != null) {
                  var12.onMove(this.aca, null, null);
               }
            }

            this.aca.f(var7);
         }

         this.acd = var1;
         this.ace = var2;
         net.badlion.a.zw var13 = null;
         if (var7 != null && this.acf < System.currentTimeMillis() - 500L) {
            if (var7.Bj() != null) {
               net.badlion.a.zw var14 = var7.Bj();
               if (var14.Bw() == net.badlion.a.zw.d.SCROLL || var14.Bx() == net.badlion.a.zw.d.SCROLL) {
                  var13 = var14;
               }
            }

            if (var13 == null && var7.Bd() instanceof net.badlion.a.zw) {
               net.badlion.a.zw var15 = (net.badlion.a.zw)var7.Bd();
               if (var15.Bw() == net.badlion.a.zw.d.SCROLL || var15.Bx() == net.badlion.a.zw.d.SCROLL) {
                  var13 = var15;
               }
            }
         }

         if (var13 != null) {
            if (var13.Bx() == net.badlion.a.zw.d.SCROLL && var3 >= var13.x && var3 < var13.x + var13.width) {
               if (var4 >= var13.y && var4 < var13.y + 100.0F) {
                  var13.Bz().z(-(100.0F + var13.y - var4) / 2.0F);
               } else if (var4 >= var13.y + var13.height - 100.0F && var4 < var13.y + var13.height) {
                  var13.Bz().z((100.0F + var4 - var13.y - var13.height) / 2.0F);
               }
            }

            if (var13.Bw() == net.badlion.a.zw.d.SCROLL && var4 >= var13.y && var4 < var13.y + var13.height) {
               if (var3 >= var13.x && var3 < var13.x + 50.0F) {
                  var13.By().z(-(100.0F + var13.x - var3) / 2.0F);
               } else if (var3 >= var13.x + var13.width - 50.0F && var3 < var13.x + var13.height) {
                  var13.By().z((100.0F + var3 - var13.x - var13.width) / 2.0F);
               }
            }
         }

         if (!db.minecraft.cG(0)) {
            this.c(this.aca.Dt());
         }
      }
   }

   private Da a(CY var1, int var2, int var3) {
      Da var4 = null;

      for (Da var6 : var1.Df()) {
         if (!this.aca.equals(var6) && var6.H(var2, var3)) {
            var4 = var6;
            break;
         }
      }

      return var4;
   }

   private boolean a(int var1, int var2, zu<?> var3) {
      return net.badlion.clientcommon.util.ap.b(var1, var2, var3.nt(), var3.nu(), var3.width, var3.height);
   }

   private void c(CY var1) {
      if (var1 == null) {
         var1 = this.aca.Ds();
      }

      CY.a var2 = this.aca.Ds().Di();
      if (var2 != null) {
         var2.onMove(this.aca, this.acg, this.acg == null ? null : this.acg.Ds());
      }

      this.aca.f(null);
      if (!var1.Df().contains(this.aca)) {
         this.d(this.aca.Ds());
      } else {
         CY.a var3 = this.aca.Ds().Dh();
         int var4 = var1.Df().indexOf(this.aca);
         Da var5 = null;
         if (var4 > 0) {
            var5 = var1.Df().get(var4 - 1);
         }

         if (var3 != null && !var3.onMove(this.aca, var5, var1)) {
            this.d(this.aca.Ds());
         } else if (!var1.equals(this.aca.Ds())) {
            this.aca.Ds().Df().remove(this.aca);
            this.aca.Ds().refresh();
            this.aca.Ds().Bl();
            this.aca.e(var1);
         }
      }

      var1.refresh();
      var1.Bl();
      this.F(this.aca.BP());
      if (this.aca.Ds().isRegistered()) {
         this.aca.BP().k(this.Hv);
      }

      this.aca.BP().x = this.aca.BP().nt();
      this.aca.BP().y = this.aca.BP().nu();
      this.aca = null;
   }

   private void d(CY var1) {
      for (CY var3 : this.ach) {
         if (var3 != var1) {
            var3.Df().remove(this.aca);
         } else if (!var3.Df().contains(this.aca)) {
            var3.d(this.aca);
         }

         var3.refresh();
         var3.Bl();
      }

      this.aca.e(var1);
   }

   private void E(zu<?> var1) {
      if (var1.AW().contains(Kc.RENDER)) {
         this.Hv.a(this.abZ, Kc.RENDER, var1);
      }

      for (zu var3 : var1.getChildren()) {
         if (!(var3 instanceof IJ) && !var3.isHidden()) {
            this.E(var3);
         }
      }
   }

   private void F(zu<?> var1) {
      if (var1.AW().contains(Kc.RENDER)) {
         this.Hv.b(this.abZ, Kc.RENDER, var1);
      }

      for (zu var3 : var1.getChildren()) {
         this.F(var3);
      }
   }

   public void e(Da var1) {
      this.aca = var1;
      this.E(var1.BP());
      var1.BP().rE();
   }

   public void aU(int var1) {
      this.acb = var1;
   }

   public void aV(int var1) {
      this.acc = var1;
   }

   public Da Dl() {
      return this.aca;
   }

   public int Dm() {
      return this.abZ;
   }

   public boolean isDragging() {
      return this.aca != null;
   }

   public void Dn() {
      this.acf = System.currentTimeMillis();
   }
}
