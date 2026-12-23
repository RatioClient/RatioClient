package mc;
import com.google.common.base.Function;

final class ama$1 implements Function<amo, String> {
   @Override
   public String apply(amo var1) {
      return this.a(var1);
   }
   public String a(amo var1) {
      return var1 == null ? "<NULL>" : var1.a();
   }
}
