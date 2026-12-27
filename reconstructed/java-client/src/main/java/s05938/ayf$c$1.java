package mc;
import java.util.Comparator;

class ayf$c$1 implements Comparator<mu> {
   private final ayf.c this$1;
   private final ayf val$this$0;
   ayf$c$1(ayf.c var1, ayf var2) {
      this.this$1 = var1;
      this.val$this$0 = var2;
   }

   public int compare(mu var1, mu var2) {
      int var3 = zw.b(var1.a());
      int var4 = zw.b(var2.a());
      mw var5 = null;
      mw var6 = null;
      if (this.this$1.y == 0) {
         var5 = na.ae[var3];
         var6 = na.ae[var4];
      } else if (this.this$1.y == 1) {
         var5 = na.ac[var3];
         var6 = na.ac[var4];
      } else if (this.this$1.y == 2) {
         var5 = na.ad[var3];
         var6 = na.ad[var4];
      }

      if (var5 != null || var6 != null) {
         if (var5 == null) {
            return 1;
         }

         if (var6 == null) {
            return -1;
         }

         int var7 = ayf.b(this.val$this$0).a(var5);
         int var8 = ayf.b(this.val$this$0).a(var6);
         if (var7 != var8) {
            return (var7 - var8) * this.this$1.z;
         }
      }

      return var3 - var4;
   }
}
