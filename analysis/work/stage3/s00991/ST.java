package net.badlion.a;
import mc.*;

public class ST extends SS {
   protected <V> void a(String var1, boolean var2, V[] var3) {
      this.a(var1, new String[0], var2, null, null, var3, null);
   }

   protected <V> void a(String var1, boolean var2, Um<V> var3, V[] var4) {
      this.a(var1, new String[0], var2, var3, null, var4, null);
   }

   protected <V> void a(String var1, String[] var2, boolean var3, V[] var4) {
      this.a(var1, var2, var3, null, null, var4, null);
   }

   protected <V> void a(String var1, boolean var2, V[] var3, V var4) {
      this.a(var1, new String[0], var2, null, null, var3, var4);
   }

   protected <V> void a(String var1, String[] var2, boolean var3, V[] var4, V var5) {
      this.a(var1, var2, var3, null, null, var4, var5);
   }

   protected <V> void a(String var1, boolean var2, Ui<V> var3, V[] var4, V var5) {
      this.a(var1, new String[0], var2, null, var3, var4, var5);
   }

   protected <V> void a(String var1, String[] var2, boolean var3, Ui<V> var4, V[] var5, V var6) {
      this.a(var1, var2, var3, null, var4, var5, var6);
   }

   protected <V> void a(String var1, boolean var2, Um<V> var3, Ui<V> var4, V[] var5, V var6) {
      this.a(var1, new String[0], var2, var3, var4, var5, var6);
   }

   @Override
   protected <V> void a(String var1, String[] var2, boolean var3, Um<V> var4, Ui<V> var5, V[] var6, V var7) {
      if (var6 != null && var6.length != 0) {
         if (var5 == null) {
            var5 = new SU(this);
         }

         if (var7 == null) {
            var7 = var6[0];
         }

         Qa var8 = new Qa(new SY(-155 + this.aJA % 2 * 160, 21 * (this.aJA / 2) - 12));
         PP.a var9 = PP.a.aGH;
         if (var3) {
            if (var6[0] instanceof Float && var6.length == 2) {
               float var16 = (Float)var6[0];
               float var11 = (Float)var6[1];
               Float var14 = (Float)var7;
               Qi var15 = (Qi)this.aJB.a(var8, var9.width, var9.height, var16, var11, true, new SV(this, var4, var1), (Ui<Float>)var5).Tp();
               var15.c(var14);
            } else {
               Qh var10 = (Qh)this.aJB.a(var8, PP.a.aGH, var6, new SW(this, var4, var1), (Ui<Object>)var5).Tp();
               var10.u(var7);
            }
         } else {
            Qd var17 = (Qd)this.aJB.b(var8, PP.a.aGH, var6, new SX(this, var4, var1), (Ui<Object>)var5).Tp();
            var17.s(var7);
         }

         if (var2.length > 0) {
            this.aJB.a(false, var2);
         }

         this.aJA++;
      }
   }
}
