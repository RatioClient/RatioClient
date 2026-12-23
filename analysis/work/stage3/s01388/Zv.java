package net.badlion.a;
import mc.*;

@Deprecated
public class Zv extends db {
   public gv kE;
   private YC kQ;

   public Zv(aBS var1) {
      super(new ZQ(), var1, false);
      db.je = new ZB();
      db.jl = new Zw();
   }

   @Override
   public gv fD() {
      return this.kE;
   }

   @Override
   public YC getModProfileManager() {
      if (this.kQ == null) {
         this.kQ = new YC(new Yn());
      }

      return this.kQ;
   }
}
