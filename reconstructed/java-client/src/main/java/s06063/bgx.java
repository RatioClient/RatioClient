package mc;
import com.google.common.collect.Lists;
import java.util.Collections;
import java.util.List;
import java.util.Map;

public class bgx extends bgu {
   private final amo<?> a;
   private final String c;
   private final List<amo<?>> d;

   private bgx(amo<?> var1, String var2, List<amo<?>> var3) {
      this.a = var1;
      this.c = var2;
      this.d = var3;
   }

   @Override
   protected bov a(alz var1) {
      Map var2 = ((ama.a)var1).getRawProperties();
      amo var4 = null;
      String var3;
      if (this.a == null) {
         var3 = var1.c().getLocationAsString();
      } else {
         var3 = ((amo)this.a).a((Comparable)var2.get(this.a));
         var4 = this.a;
      }

      if (this.c != null) {
         var3 = var3 + this.c;
      }

      return new bov(var3, this.getPropertyString(var2, this.d, var4));
   }

   public static class a {
      private amo<?> a;
      private String b;
      private final List<amo<?>> c = Lists.newArrayList();

      public bgx.a a(amo<?> var1) {
         this.a = var1;
         return this;
      }

      public bgx.a a(String var1) {
         this.b = var1;
         return this;
      }

      public bgx.a a(amo<?>... var1) {
         Collections.addAll(this.c, var1);
         return this;
      }

      public bgx a() {
         return new bgx(this.a, this.b, this.c);
      }
   }
}
