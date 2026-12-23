package net.badlion.a;
import mc.*;

public class as extends Mt {
   public static final as eF = new as();
   private final as.a[] eG = new as.a[9];
   private int eH;

   @Override
   protected boolean da() {
      boolean var1 = false;
      UI var2 = db.minecraft.Vj();
      int var3;
      if (var2 instanceof aOu) {
         aOu var4 = (aOu)var2;
         wn var5 = var4.bJf();
         var3 = var5.bi.c;

         for (int var6 = 0; var6 < this.eG.length; var6++) {
            as.a var7 = this.A(var6);
            zx var8 = var5.bi.a[var6];
            boq var9 = null;
            if (var8 != null) {
               var9 = ave.A().ag().a().a(var8);
            }

            if (this.b(var8, var9)) {
               var1 = true;
            }

            if (var7.i(var8)) {
               var7.eI = var8 != null ? var8.k() : null;
               var1 = true;
            }
         }
      } else {
         var3 = -1;
      }

      var1 |= var3 != this.eH;
      this.eH = var3;
      return var1;
   }

   private as.a A(int var1) {
      as.a var2 = this.eG[var1];
      if (var2 == null) {
         var2 = new as.a(null);
         this.eG[var1] = var2;
      }

      return var2;
   }

   private boolean b(zx var1, boq var2) {
      if (var1 == null) {
         return false;
      } else if (var2 != null && var2.e() != null && var2.e().k() > 1) {
         return true;
      } else if (!var1.t() && !var1.w()) {
         float var3 = var1.c - db.minecraft.UR().ake();
         return var3 > 0.0F;
      } else {
         return true;
      }
   }

   private static class a {
      private zx eI;

      private a() {
      }

      public boolean i(zx var1) {
         return this.eI == null && var1 == null ? false : this.eI == null || !this.eI.a(var1) || this.eI.b != var1.b;
      }
   }
}
