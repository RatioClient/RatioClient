package net.badlion.a;
import mc.*;

public class E extends gj {
   @Override
   public String a(int var1, WD var2) {
      for (avb var6 : ave.A().t.ax) {
         if ((var2 == null || !bnq.a(var6.g(), new Object[0]).equals(var2.getDescription())) && var6.i() == var1) {
            return bnq.a(var6.g(), new Object[0]);
         }
      }

      return null;
   }

   @Override
   public gk a(String var1, Xv.a var2) {
      return new D(var1, db.jG.j(var2), gj.rQ);
   }

   @Override
   public gk a(String var1, Xv.a var2, String var3) {
      return new D(var1, db.jG.j(var2), var3);
   }

   @Override
   public void cK() {
      avb.a();
   }
}
