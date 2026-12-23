package net.badlion.a;
import mc.*;

import java.util.function.Supplier;

public class KF implements Ky {
   private final KA<Double> apv = new KA<>(1.0, false, true);
   private final KA<Boolean> apw = new KA<>(false, false, true);
   private final KA<Boolean> apx = new KA<>(false, false, true);
   private final KA<Double> apy = new KA<>(0.5, false, true);
   private final KA<Vg> apz = new KA<>(Vm.aLl, true, true);
   private String apA = null;
   private final KJ apB = new KJ("").u(() -> this.apy.get() * this.apv.get());
   private volatile boolean apC = false;

   public KF() {
      this(Vm.aLl);
   }

   public KF(Vl var1) {
      this(db.minecraft.UW().b(var1));
   }

   public KF(UX var1) {
      this(db.minecraft.UW().b(var1));
   }

   public KF(Vg var1) {
      this.apz.l(var1);
   }

   public KF cJ(String var1) {
      this.apA = var1;
      this.apz.l((Vg)null);
      return this;
   }

   public KF d(Vg var1) {
      this.apA = null;
      this.apz.l(var1);
      return this;
   }

   public KF i(Supplier<Vg> var1) {
      this.apA = null;
      this.apz.a(var1);
      return this;
   }

   public KF a(Vl var1) {
      this.apA = null;
      this.apz.l(db.minecraft.UW().b(var1));
      return this;
   }

   public KF a(UX var1) {
      this.apA = null;
      this.apz.l(db.minecraft.UW().b(var1));
      return this;
   }

   public KF cK(String var1) {
      this.apC = var1 != null;
      if (this.apC) {
         this.apB.cL(var1);
      }

      return this;
   }

   public KF j(double var1) {
      this.apv.l(var1);
      return this;
   }

   public KF j(Supplier<Double> var1) {
      this.apv.a(var1);
      return this;
   }

   public KF k(double var1) {
      this.apy.l(var1);
      return this;
   }

   public KF cV(boolean var1) {
      this.apw.l(var1);
      return this;
   }

   public KF cW(boolean var1) {
      this.apx.l(var1);
      return this;
   }

   public KF k(Supplier<Boolean> var1) {
      this.apx.a(var1);
      return this;
   }

   @Override
   public void clearCache() {
      this.apB.clearCache();
      this.apv.clearCache();
      this.apw.clearCache();
      this.apx.clearCache();
      this.apy.clearCache();
      this.apz.clearCache();
   }

   @Override
   public float getWidth() {
      return (float)(8.0 * this.apv.get());
   }

   @Override
   public float getHeight() {
      return (float)(8.0 * this.apv.get());
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      Vg var5 = this.apz.get();
      net.badlion.clientcommon.mods.misc.skyblockaddons.manager.C var6 = ais.bhx;
      if (this.apA != null && var6.aGh()) {
         aoH var7 = var6.aFK().get(this.apA);
         if (var7 != null) {
            var5 = var7.BB();
         }

         this.apA = null;
         this.apz.l(var5);
      }

      if (var5 != null && !var5.isEmpty()) {
         double var9 = this.apv.get();
         db.iW.aes();
         db.iW.s(var1, var2, 0.0F);
         db.iW.y(var9 / 2.0, var9 / 2.0, 1.0);
         db.iW.s(8.0F, 8.0F, 0.0F);
         if (this.apw.get()) {
            if (db.getInstance().fr().is1_16AndUp()) {
               db.iW.y(1.2, 1.2, 1.0);
            } else {
               db.iW.y(1.3, 1.3, 1.0);
            }
         }

         db.iW.s(0.0F, 0.0F, 32.0F);
         db.minecraft.UV().a(var5, -8, -8, false, true);
         db.iW.aet();
         if (this.apx.get()) {
            if (!this.apC) {
               this.apB.cL(var5.getStackSize() != 1 ? String.valueOf(var5.getStackSize()) : "");
            }

            this.apB.r(var1 + this.getWidth() - this.apB.getWidth() + 1.0F, var2 + this.getHeight() - this.apB.getHeight() + 0.5F, var3, var4);
         }
      }
   }
}
