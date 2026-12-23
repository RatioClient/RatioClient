package net.badlion.a;
import mc.*;

public class MR {
   private final MS azs;
   private final int size;
   private final MM azt;

   public MR(MR var1) {
      this.size = var1 == null ? 256 : var1.size * 2;
      if (var1 != null) {
         this.azt = new MM(var1.azt, this.size, this.size);
      } else {
         this.azt = new MM(this.size, this.size);
      }

      this.azs = new MS(0, 0, this.size, this.size);
      if (var1 != null) {
         this.azs.azu = new MS(0, 0, var1.size, this.size);
         this.azs.azv = new MS(var1.size, 0, var1.size, this.size);
         this.azs.azu.azu = var1.azs;
         this.azs.azu.azv = new MS(0, var1.size, var1.size, var1.size);
      }
   }

   public boolean b(ML var1) {
      MZ var2 = var1.Ps();
      MS var3 = this.azs.a(var2);
      if (var3 == null) {
         return false;
      } else {
         int var4 = var2.getWidth();
         int var5 = var2.getHeight();
         byte[] var6 = var2.PS();
         if (var2 != MP.ayX) {
            var2.PT();
         }

         int var7 = var3.x;
         int var8 = var3.y;
         int var9 = 0;

         for (int var10 = 0; var10 < var5; var10++) {
            for (int var11 = 0; var11 < var4; var11++) {
               this.azt.a(var7 + var11, var8 + var10, var6[var9]);
               var9++;
            }
         }

         if (var2.PY()) {
            var9 = 0;

            for (int var13 = 0; var13 < var5; var13++) {
               for (int var14 = 0; var14 < var4; var14++) {
                  this.azt.a(var7 + var14 + 1, var8 + var13, var6[var9]);
                  var9++;
               }
            }
         }

         this.azt.Pv();
         var1.bF(var3.x);
         var1.bG(var3.y);
         return true;
      }
   }

   public void release() {
      if (this.azt.Da() != -1) {
         db.iW.df(this.azt.Da());
      }
   }

   public int getSize() {
      return this.size;
   }

   public int Da() {
      return this.azt.Da();
   }
}
