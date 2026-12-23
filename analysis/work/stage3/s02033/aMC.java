package net.badlion.a;
import mc.*;

class aMC extends aMy {
   private final String value;

   aMC(String var1, String var2) {
      super(var1);
      this.value = var2;
   }

   @Override
   protected boolean a(VN var1, String var2) {
      String var3 = var1.get(var2).toString();
      return this.value.equals(var3);
   }

   @Override
   protected boolean b(VO var1, int var2) {
      String var3 = var1.get(var2).toString();
      return this.value.equals(var3);
   }
}
