package net.badlion.a;
import mc.*;

import org.joml.Matrix4f;

public class Pq extends Pk<Matrix4f[]> {
   private final Pr[] aFE;

   public Pq(String var1, int var2) {
      super(var1);
      this.aFE = new Pr[var2];

      for (int var3 = 0; var3 < var2; var3++) {
         this.aFE[var3] = new Pr(var1 + "[" + var3 + "]");
      }
   }

   protected void a(int var1, Matrix4f[] var2) {
      for (int var3 = 0; var3 < var2.length; var3++) {
         this.aFE[var3].b(var1, var2[var3]);
      }
   }

   @Override
   public void b(OR var1) {
      for (Pr var5 : this.aFE) {
         var5.b(var1);
      }
   }
}
