package net.badlion.a;
import mc.*;

public class Aa<T extends Aa<?>> extends Ab<T> {
   private final AB<?> GM;
   private final zu<?> GN;
   private boolean GO = false;

   public Aa() {
      this(null);
   }

   public Aa(String var1, zu<?>... var2) {
      this(true, "", var1, var2);
   }

   public Aa(String var1, String var2, zu<?>... var3) {
      this(true, var1, var2, var3);
   }

   public Aa(boolean var1, String var2, String var3, zu<?>... var4) {
      this.bT("center-menu-container-title")
         .bT(var2 + "-center-menu-container-title")
         .d(new zu[]{var1 ? new Fl("center-menu").bT(var2 + "-center-menu") : null});
      if (var3 != null) {
         this.d(
            new zu[]{
               var1 ? new CX().bT("center-menu-header-divider").bT(var2 + "-center-menu-header-divider") : null,
               ((Ah)new Ah(var3).bT("center-menu-header-title")).bT(var2 + "-center-menu-header-title")
            }
         );
      }

      this.GN = new zt().bT("center-menu-right-container").bT(var2 + "-center-menu-right-container");
      if (var4 != null) {
         for (zu var8 : var4) {
            this.GN.y(var8);
         }
      }

      this.GN.y(this.GM = new AB<AB<?>>("center-menu").f(() -> this.Hv.close(this.GO)));
      this.y(this.GN);
   }

   public T d(At.a var1) {
      this.GM.f(var1);
      return (T)this;
   }

   public T BU() {
      this.GO = true;
      return (T)this;
   }

   public zu<?> sq() {
      return this.GN;
   }
}
