package net.badlion.a;
import mc.*;

public class Pn extends Pk<Float[]> {
   private final Pm[] aFC;

   public Pn(String var1, int var2) {
      super(var1);
      this.aFC = new Pm[var2];

      for (int var3 = 0; var3 < var2; var3++) {
         this.aFC[var3] = new Pm(var1 + "[" + var3 + "]");
      }
   }

   protected void a(int var1, Float[] var2) {
      for (int var3 = 0; var3 < var2.length; var3++) {
         this.aFC[var3].a(var1, var2[var3]);
      }
   }

   @Override
   public void b(OR var1) {
      for (Pm var5 : this.aFC) {
         var5.b(var1);
      }
   }
}
