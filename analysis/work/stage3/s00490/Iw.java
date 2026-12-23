package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableDouble;

public class Iw extends Iq<Iw> {
   private final float ale = 0.05F;
   private float alf;
   private long tL;

   public Iw(Iq.a var1) {
      super(var1);
      this.bT("transparent-slider");
   }

   public Iw(MutableDouble var1) {
      super(new Ix(var1));
      this.value = var1.getValue().floatValue();
      this.bT("transparent-slider");
   }

   @Override
   public void init() {
      super.init();
      this.alf = this.value;
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      this.Gy();
      gM var2 = this.nv();
      Jl var3 = var2.os();
      if (var3 != null) {
         float var4 = (this.alf - this.aeQ) / (this.aeR - this.aeQ);
         float var5 = this.height * 1.8F;
         float var6 = this.x + (this.width - var5) * var4;
         Ji var7 = var2.oe();
         switch (var3.Jb()) {
            case ROUNDED:
               gI.a(this.x, this.y, this.width, this.height, var7, var3.Ic());
               gI.a(var6, this.y, var5, this.height, var7, var3.HT());
               break;
            case SQUARE:
               float var8 = 2.0F;
               gI.a(this.x, this.y, this.width, this.height, var3.Ic());
               gI.a(var6, this.y, var5, this.height, new aCN(-16777216));
               gI.a(var6 + var8, this.y + var8, var5 - var8 * 2.0F, this.height - var8 * 2.0F, var3.HT());
         }

         gI.a(var6, this.y, var5, this.height, gP.vn.nz());
         this.a(var2.op(), var7);
      }
   }

   public void Gy() {
      long var1 = System.nanoTime();
      float var3 = (float)(var1 - this.tL) / 1000000.0F;
      this.tL = var1;
      float var4 = this.value - this.alf;
      float var5 = var4 * Math.min(1.0F, var3 * 0.05F);
      this.alf += var5;
   }
}
