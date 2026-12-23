package net.badlion.a;
import mc.*;

public class aQA implements Xy {
   private pf cXr;

   public aQA(pf var1) {
      this.cXr = var1;
   }

   @Override
   public int ajY() {
      return this.cXr.a();
   }

   @Override
   public int ke() {
      return this.cXr.b();
   }

   @Override
   public int ajZ() {
      return this.cXr.c();
   }

   @Override
   public String aka() {
      return XR.t(pe.a(this.cXr), this.cXr.b());
   }

   @Override
   public boolean akb() {
      return this.cXr.h();
   }

   @Override
   public int hashCode() {
      return this.ajY();
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof aQA)) {
         return false;
      } else {
         aQA var2 = (aQA)var1;
         return this.ajY() == var2.ajY() && this.ajZ() == var2.ajZ() && this.ke() == var2.ke();
      }
   }
}
