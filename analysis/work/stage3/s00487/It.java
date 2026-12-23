package net.badlion.a;
import mc.*;

import java.util.Locale;
import org.apache.commons.lang3.mutable.MutableDouble;

public class It extends Ir implements Iv<It, Ir> {
   private EI<?> alb;
   private ET alc = EP.aff;
   private At.a ald;

   public It(Iq.a var1) {
      super(var1);
   }

   public It(MutableDouble var1) {
      super(var1);
   }

   @Override
   public void d(ET var1) {
      this.alc = var1;
   }

   @Override
   public ET Gu() {
      return this.alc;
   }

   @Override
   public EI<?> cA(boolean var1) {
      this.alb = new EI<EI<?>>(this.Gx(), this.Gu()).bT(var1 ? "mod-option-slider-input-value-has-reset" : "mod-option-slider-input-value");
      return this.alb;
   }

   @Override
   public EI<?> Gv() {
      return this.alb;
   }

   public It n(At.a var1) {
      this.ald = var1;
      return this;
   }

   @Override
   public At.a Gw() {
      return this.ald;
   }

   @Override
   public void aS(float var1) {
      this.aQ(var1);
      this.alb.ck(String.valueOf(var1));
   }

   private String Gx() {
      if (this.VJ < 0.1F) {
         return String.format(Locale.ROOT, "%.2f", this.getValue());
      } else {
         return this.VJ < 1.0F ? String.format(Locale.ROOT, "%.1f", this.getValue()) : "" + (int)this.getValue();
      }
   }
}
