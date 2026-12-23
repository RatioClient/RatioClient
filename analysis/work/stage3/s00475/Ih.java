package net.badlion.a;
import mc.*;

public class Ih extends zI {
   private static final int akp = 4000;
   private static final float akq = 75.0F;
   private static final double akr = 0.0015707963267948967;
   private static long aks = System.currentTimeMillis();

   public Ih(Vg var1) {
      super(var1);
   }

   @Override
   public void a(IR var1) {
      long var2 = System.currentTimeMillis();
      long var4 = var2 - aks;
      if (var4 > 4000L) {
         var4 %= 4000L;
         aks = var2 - var4;
      }

      float var6 = (float)(75.0 * (XG.sin(var4 * 0.0015707963267948967) + 1.0) / 2.0);
      db.iW.aes();
      db.iW.s(0.0F, var6, 0.0F);
      super.a(var1);
      db.iW.aet();
   }
}
