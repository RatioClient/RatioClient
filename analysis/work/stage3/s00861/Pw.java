package net.badlion.a;
import mc.*;

import org.joml.Vector4f;

public class Pw extends Pk<Vector4f[]> {
   private final Pv[] aFH;

   public Pw(String var1, int var2) {
      super(var1);
      this.aFH = new Pv[var2];

      for (int var3 = 0; var3 < var2; var3++) {
         this.aFH[var3] = new Pv(var1 + "[" + var3 + "]");
      }
   }

   protected void a(int var1, Vector4f[] var2) {
      for (int var3 = 0; var3 < var2.length; var3++) {
         this.aFH[var3].a(var1, var2[var3]);
      }
   }

   @Override
   public void b(OR var1) {
      for (Pv var5 : this.aFH) {
         var5.b(var1);
      }
   }
}
