package net.badlion.a;
import mc.*;

import org.joml.Vector4dc;

public class ala extends akX {
   private final alc bul;
   private final alb bum;
   public akU bun = null;

   public ala(akV var1) {
      super("Dungeon", var1);
      this.bul = new alc(var1, this);
      this.bum = new alb(var1);
   }

   @Override
   public void h(alj var1, alw var2, double var3, double var5, double var7, double var9) {
      db.iW.aes();
      alB var11 = var2.aKV();
      if (var11 != null) {
         double var12 = var11.aLm().b(var1) + var1.aKz();
         double var14 = var11.aLm().c(var1) + var1.aKz();
         Vector4dc var16 = this.a(var1, var2, var3, var5, var7, var9, var12, var14);
         var3 = var16.x();
         var5 = var16.y();
         var7 = var16.z();
         var9 = var16.w();
      }

      for (alH var13 : var2.aKR()) {
         this.bul.a(var1, var2, var13, var3, var5, var7, var9);
      }

      for (alG var19 : var2.aKS()) {
         this.bum.a(var1, var2, var19, var3, var5, var7, var9);
      }

      this.i(var1, var2, var3, var5, var7, var9);
      if (this.bun != null) {
         this.bsC.ad(this.bun.aKl());
      }

      db.iW.aet();
   }

   @Override
   public void c(alj var1, alw var2, double var3, double var5, double var7, double var9) {
      if (var1.centeredMap.isTrue() || var1.spinnyMap.isTrue()) {
         ale.aKv();
         db.iW.aes();
         this.bsC.f(var3 + var1.aKz(), var5 + var1.aKz(), 100.0 - var1.aKz() * 2.0, 100.0 - var1.aKz() * 2.0);
         alB var11 = var2.aKV();
         if (var11 != null) {
            double var12 = var11.aLm().b(var1) + var1.aKz();
            double var14 = var11.aLm().c(var1) + var1.aKz();
            Vector4dc var16 = this.a(var1, var2, var3, var5, var7, var9, var12, var14);
            var3 = var16.x();
            var5 = var16.y();
            var7 = var16.z();
            var9 = var16.w();
         }

         ale.aKu();
      }

      this.bun = null;

      for (alG var19 : var2.aKS()) {
         this.bum.b(var1, var2, var19, var3, var5, var7, var9);
      }

      for (alH var20 : var2.aKR()) {
         this.bul.b(var1, var2, var20, var3, var5, var7, var9);
      }

      if (var1.centeredMap.isTrue() || var1.spinnyMap.isTrue()) {
         ale.aKv();
         this.bsC.aKm();
         db.iW.aet();
         ale.aKu();
      }
   }

   private void i(alj var1, alw var2, double var3, double var5, double var7, double var9) {
      double var11 = Double.POSITIVE_INFINITY;
      this.bsC.a(null);

      for (alB var14 : var2.aKO()) {
         if (!var14.lb()) {
            double var15 = var3 + var14.aLm().b(var1) + var1.aKz();
            double var17 = var5 + var14.aLm().c(var1) + var1.aKz();
            double var19 = Math.pow(var15 - var7, 2.0) + Math.pow(var17 - var9, 2.0);
            if (var19 < var11 && var1.aKE()) {
               var11 = var19;
               this.bsC.a(var14);
            }
         }
      }

      for (alB var23 : var2.aKO()) {
         double var25 = var3 + var23.aLm().b(var1) + var1.aKz();
         double var26 = var5 + var23.aLm().c(var1) + var1.aKz();
         var23.a(var1, var25, var26, this.bsC, var25 > var3 && var25 < var3 + 100.0 && var26 > var5 && var26 < var5 + 100.0);
         double var27 = Math.pow(var25 - var7, 2.0) + Math.pow(var26 - var9, 2.0);
         if (var27 < var23.aLr()) {
            this.bun = var23;
         }
      }

      alB var22 = this.bsC.aKo();
      if (var22 != null) {
         double var24 = var3 + var22.aLm().b(var1) + var1.aKz();
         double var16 = var5 + var22.aLm().c(var1) + var1.aKz();
         var22.a(var1, var24, var16, this.bsC, var24 > var3 && var24 < var3 + 100.0 && var16 > var5 && var16 < var5 + 100.0, true);
      }
   }

   @Override
   public boolean b(alj var1, alw var2) {
      return true;
   }
}
