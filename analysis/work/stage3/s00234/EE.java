package net.badlion.a;
import mc.*;

public class EE<T extends EE<?>> extends Ab<T> {
   private final EC aeP;
   private float aeQ = -Float.MAX_VALUE;
   private float aeR = Float.MAX_VALUE;
   private float aeS = 1.0F;
   private int aeT = 2;

   public EE(double var1, net.badlion.clientcommon.util.cx<String> var3) {
      this.bT("transparent-input-field")
         .d(
            new zu[]{
               this.aeP = new EC.a().b(EP.aff).v(new EF(this, var3)).DX().bT("transparent-input-field-input"),
               ((AO)new AO("+").f(new EG(this))).bT("transparent-count-field-button"),
               ((AO)new AO("-").f(new EH(this))).bT("transparent-count-field-button")
            }
         );
      this.aeP.cf(String.valueOf(var1));
   }

   private void aA(float var1) {
      try {
         float var2 = Float.parseFloat(this.aeP.DU());
         var2 = XG.c(var2 + var1, this.aeT);
         var2 = XG.v(var2, this.aeQ, this.aeR);
         this.aeP.cf(String.valueOf(var2));
      } catch (NumberFormatException var3) {
      }
   }

   public EC Eg() {
      return this.aeP;
   }

   public T aB(float var1) {
      this.aeR = var1;
      return (T)this;
   }

   public T aC(float var1) {
      this.aeQ = var1;
      return (T)this;
   }

   public T aD(float var1) {
      this.aeS = var1;
      return (T)this;
   }

   public T bj(int var1) {
      this.aeT = var1;
      return (T)this;
   }
}
