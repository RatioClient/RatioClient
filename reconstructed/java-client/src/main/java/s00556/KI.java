package net.badlion.a;
import mc.*;


import java.util.function.Supplier;

public class KI extends Kx<KI> implements KB {
   public KB br(float var1) {
      return this.by(var1);
   }

   public KB bq(float var1) {
      return this.bx(var1);
   }


   public KB b(java.util.function.Supplier var1) {
      return this.m(var1);
   }


   public KI c(Supplier var1) {
      return this.n(var1);
   }


   public KI bs(float var1) {
      return this.bz(var1);
   }


   public KB d(java.util.function.Supplier var0) {
      return this.o(var0);
   }


   public KI bt(float var1) {
      return this.bA(var1);
   }

   public KI bu(float var1) {
      return this.bB(var1);
   }

   public KI f(Supplier var1) {
      return this.q(var1);
   }

   public KI e(Supplier var1) {
      return this.p(var1);
   }

   private final KA<Float> apL = new KA<>(0.0F, false, true);
   private final KA<Float> apM = new KA<>(0.0F, false, true);
   private final KA<Float> apN = new KA<>(0.0F, false, true);
   private final KA<Float> apO = new KA<>(0.0F, false, true);

   public KI() {
   }

   public KI(Ky var1) {
      super(var1);
   }

   public KI bx(float var1) {
      this.apL.l(var1);
      this.apM.l(var1);
      this.apN.l(var1);
      this.apO.l(var1);
      return this;
   }

   public KI m(Supplier<Float> var1) {
      this.apL.a(var1);
      this.apM.a(var1);
      this.apN.a(var1);
      this.apO.a(var1);
      return this;
   }

   public KI by(float var1) {
      this.apL.l(var1);
      return this;
   }

   public KI n(Supplier<Float> var1) {
      this.apL.a(var1);
      return this;
   }

   public KI bz(float var1) {
      this.apM.l(var1);
      return this;
   }

   public KI o(Supplier<Float> var1) {
      this.apM.a(var1);
      return this;
   }

   public KI bA(float var1) {
      this.apN.l(var1);
      return this;
   }

   public KI p(Supplier<Float> var1) {
      this.apN.a(var1);
      return this;
   }

   public KI bB(float var1) {
      this.apO.l(var1);
      return this;
   }

   public KI q(Supplier<Float> var1) {
      this.apO.a(var1);
      return this;
   }

   public float Lj() {
      return this.apL.get() + this.apM.get();
   }

   @Override
   public float getWidth() {
      return this.apL.get() + super.getWidth() + this.apM.get();
   }

   @Override
   public float getHeight() {
      return this.apN.get() + super.getHeight() + this.apO.get();
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      super.r(var1 + this.apL.get(), var2 + this.apN.get(), var3, var4);
   }

   @Override
   public void clearCache() {
      this.apL.clearCache();
      this.apM.clearCache();
      this.apN.clearCache();
      this.apO.clearCache();
      super.clearCache();
   }
}
