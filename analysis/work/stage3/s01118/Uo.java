package net.badlion.a;
import mc.*;

public class Uo {
   private static final long aKV = 700L;
   private final Wr aKW;
   private final PX eM;
   private int acd = 0;
   private int ace = 0;
   private long aKX = 0L;

   public Uo(Wr var1, PX var2) {
      this.aKW = var1;
      this.eM = var2;
   }

   public void aO(int var1, int var2) {
      PY var3 = this.aP(var1, var2);
      if (var3 != null) {
         Up var4 = var3.Tv();
         if (var4 != null) {
            if (var1 == this.acd && var2 == this.ace) {
               if (System.currentTimeMillis() >= this.aKX + (var3.Tw() ? 60L : 700L)) {
                  var4.a(this.aKW, var1, var2);
               }
            } else {
               this.acd = var1;
               this.ace = var2;
               this.aKX = System.currentTimeMillis();
            }
         }
      }
   }

   private PY aP(int var1, int var2) {
      for (PY var4 : this.eM) {
         Qa var5 = var4.Tu();
         int var6 = var4.getWidth();
         int var7 = var4.getHeight();
         int var8 = var5.aL(var6, this.aKW.getWidth());
         int var9 = var5.aM(var7, this.aKW.getHeight());
         if (var1 >= var8 && var2 >= var9 && var1 <= var8 + var6 && var2 <= var9 + var7) {
            return var4;
         }
      }

      return null;
   }
}
