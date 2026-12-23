package net.badlion.a;
import mc.*;

public class DC<T> extends De<T, DC<T>> {
   private final net.badlion.clientcommon.util.cx<T> acO;
   private final T value;
   protected boolean Hx = false;

   public DC(T var1, net.badlion.clientcommon.util.cx<T> var2) {
      this.value = (T)var1;
      this.acO = var2;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK, Kc.MOUSE_HOVER, Kc.CURSOR_TYPE});
      this.Ba();
      this.bT("lite-dropdown-segment");
   }

   @Override
   public void onClick() {
      this.acO.update(this.value);
   }

   public DC<T> aY(int var1) {
      super.aH(var1);

      for (zu var3 : this.getChildren()) {
         var3.g(var1 + 1, true);
      }

      return this;
   }

   @Override
   public T getValue() {
      return this.value;
   }
}
