package net.badlion.a;
import mc.*;

public class Ax<T extends Ax<?>> extends AO<T> {
   private boolean active = false;

   public Ax(String var1) {
      super(var1);
   }

   public Ax(String var1, String var2) {
      super(var1, var2);
   }

   @Override
   protected aCN d(gM<?> var1) {
      return !this.active ? var1.ok() : super.d(var1);
   }

   @Override
   public void onClick() {
      if (this.active) {
         super.onClick();
      }
   }

   public T bD(boolean var1) {
      this.active = var1;
      return (T)this;
   }
}
