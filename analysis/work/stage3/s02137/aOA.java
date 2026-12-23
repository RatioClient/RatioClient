package net.badlion.a;
import mc.*;

public class aOA implements UW {
   private ew cUl;

   public aOA(ew var1) {
      this.cUl = var1;
   }

   @Override
   public boolean ZM() {
      return this.cUl.a() == ew.a.a;
   }

   @Override
   public boolean ZN() {
      return this.cUl.a() == ew.a.c;
   }

   @Override
   public boolean ZO() {
      return this.cUl.a() == ew.a.b;
   }

   @Override
   public Xl ZP() {
      return new aQu(this.cUl.b());
   }
}
