package net.badlion.a;
import mc.*;

public class Pp extends Pk<Integer[]> {
   private final Po[] aFD;

   public Pp(String var1, int var2) {
      super(var1);
      this.aFD = new Po[var2];

      for (int var3 = 0; var3 < var2; var3++) {
         this.aFD[var3] = new Po(var1 + "[" + var3 + "]");
      }
   }

   protected void a(int var1, Integer[] var2) {
      for (int var3 = 0; var3 < var2.length; var3++) {
         this.aFD[var3].a(var1, var2[var3]);
      }
   }

   @Override
   public void b(OR var1) {
      for (Po var5 : this.aFD) {
         var5.b(var1);
      }
   }
}
