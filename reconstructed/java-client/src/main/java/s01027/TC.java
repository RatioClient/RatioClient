package net.badlion.a;
import mc.*;


import java.util.concurrent.atomic.AtomicReference;
import org.jetbrains.annotations.Nullable;

class TC<V> implements Ui<V> {
   private final Tr aKk;
   private final Object aKn;
   private final AtomicReference aKo;
   private final Ui aJO;
   TC(Tr var1, Object var2, AtomicReference var3, Ui var4) {
      this.aKk = var1;
      this.aKn = var2;
      this.aKo = var3;
      this.aJO = var4;
   }

   @Override
   public void onChange(@Nullable V var1) {
      if (db.jG.k(Xv.a.KEY_LSHIFT) || db.jG.k(Xv.a.KEY_RSHIFT)) {
         var1 = (V)this.aKn;
         ((Qd)this.aKo.get()).s(var1);
      }

      this.aJO.onChange(var1);
   }
}
