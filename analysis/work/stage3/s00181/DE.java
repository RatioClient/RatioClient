package net.badlion.a;
import mc.*;

public class DE<T> extends De<T, DE<T>> {
   private final net.badlion.clientcommon.util.cx<T> acO;
   private final T value;
   private String ED;
   protected boolean Hx = false;

   public DE(T var1, net.badlion.clientcommon.util.cx<T> var2) {
      this("", (T)var1, var2);
   }

   public DE(String var1, T var2, net.badlion.clientcommon.util.cx<T> var3) {
      this.ED = var1;
      this.value = (T)var2;
      this.acO = var3;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK, Kc.MOUSE_HOVER, Kc.CURSOR_TYPE});
      this.Ba();
      this.bT("dropdown-segment");
      this.bT(this.ED + "-dropdown-segment");
   }

   @Override
   public void onClick() {
      this.acO.update(this.value);
   }

   public DE<T> aZ(int var1) {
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
