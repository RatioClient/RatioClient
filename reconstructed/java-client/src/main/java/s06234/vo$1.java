package mc;
import com.google.common.base.Predicate;

class vo$1 implements Predicate<vp> {
   @Override
   public boolean apply(vp var1) {
      return this.a(var1);
   }
   final vo this$0;
   vo$1(vo var1) {
      this.this$0 = var1;
   }

   public boolean a(vp var1) {
      return var1.n();
   }
}
