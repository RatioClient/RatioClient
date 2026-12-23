package net.badlion.a;
import mc.*;

public class Ac<T extends Ac<?>> extends Ab<T> {
   private final AB<?> Xu;
   private boolean GO = false;

   public Ac() {
      this(null);
   }

   public Ac(String var1) {
      this.bT("full-screen-menu-header-container").d(new zu[]{new Fl("full-screen-menu-logo")});
      if (var1 != null) {
         this.d(new zu[]{new CX().bT("full-screen-menu-header-divider"), new Ah(var1).bT("full-screen-menu-header-title")});
      }

      this.d(new zu[]{this.Xu = new AB<AB<?>>("full-screen-menu").f(new Ad(this))});
   }

   public T e(At.a var1) {
      this.Xu.f(var1);
      return (T)this;
   }

   public T BV() {
      this.GO = true;
      return (T)this;
   }
}
