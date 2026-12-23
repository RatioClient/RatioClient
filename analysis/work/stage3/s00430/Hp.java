package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

public abstract class Hp<T extends Hp<T>> extends Iq<T> {
   private static final aCN ajc = new aCN(-460532);
   private net.badlion.clientcommon.util.cx<Float> ajd;
   private Function<Hp<?>, Boolean> aje;
   private II ajf;

   public Hp() {
      this(null, false);
   }

   public Hp(Iq.a var1, boolean var2) {
      super(var1);
      this.bT("default-outline default-rounding");
      if (var2) {
         this.a(new Kc[]{Kc.MOUSE_HOVER});
         this.y(this.ajf = new II("00:00").cF(true).a(IJ.a.MOUSE_RIGHT));
      }
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      gM var2 = this.nv();
      Ji var3 = var2.oe();
      gI.b(this.x, this.y, this.width, this.height, var3.IA() ? var3.IB() : 0.0F, var2.getColor());
      Jg var4 = var2.op();
      if (var4.Iu()) {
         var4.aW(var3.IA() ? var3.IB() : 0.0F);
         gI.a(this.x, this.y, this.width, this.height, var4);
      }

      this.f(var1);
      if (this.aje == null || (Boolean)this.aje.apply(this)) {
         float var5 = (this.value - this.aeQ) / (this.aeR - this.aeQ);
         float var6 = 8.0F;
         float var7 = 18.0F;
         float var8 = this.x + this.width * var5 - var7 / 2.0F;
         this.C(var8, var7);
         Jl var9 = var2.os();
         gI.a(var8, this.y + this.height - var6 / 2.0F, var7, var6, var9.HT(), gP.xi);
      }
   }

   @Override
   protected void FM() {
      if (this.ajd != null) {
         this.ajd.update(this.value);
      }
   }

   public void C(float var1, float var2) {
      byte var3 = 4;
      int var4 = var3 / 2;
      gI.a(var1 + var2 / 2.0F - var4, this.y, (float)var3, this.height, ajc);
   }

   public abstract void f(IR var1);

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (this.H(var1, var2)) {
         float var4 = XG.v((var1 - this.x) / this.width, 0.0F, 1.0F);
         float var5 = this.aeQ + (this.aeR - this.aeQ) * var4;
         long var6 = (long)var5 * 1000L;
         long var8 = var6 / 1000L % 60L;
         long var10 = var6 / 60000L;
         this.ajf.cA(String.format("%02d:%02d", var10, var8));
      }

      return super.d(var1, var2, var3);
   }

   public boolean FN() {
      return this.Gr();
   }

   public T I(net.badlion.clientcommon.util.cx<Float> var1) {
      this.ajd = var1;
      return (T)this;
   }

   public T a(Function<Hp<?>, Boolean> var1) {
      this.aje = var1;
      return (T)this;
   }
}
