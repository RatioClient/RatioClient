package net.badlion.a;
import mc.*;

public class DD<T> extends DC<T> {
   private net.badlion.clientcommon.util.co<Boolean> acP = new net.badlion.clientcommon.util.cg<>(false);

   public DD(T var1, net.badlion.clientcommon.util.cx<T> var2) {
      super((T)var1, var2);
      this.bT("lite-select-dropdown-segment");
   }

   @Override
   protected aCN d(gM<?> var1) {
      return this.acP.get() ? var1.oi() : super.d(var1);
   }

   public DD<T> l(net.badlion.clientcommon.util.co<Boolean> var1) {
      this.acP = var1;
      return this;
   }
}
