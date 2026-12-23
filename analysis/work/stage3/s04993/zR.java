package net.badlion.a;
import mc.*;

public class zR<T extends zR<?>> extends Ab<T> {
   private final EN<?> BI;
   private final AB<?> GM;
   private final zu<?> GN;
   private boolean GO = false;

   public zR() {
      this(null);
   }

   public zR(String var1, zu<?>... var2) {
      this(true, "", var1, var2);
   }

   public zR(String var1, String var2, zu<?>... var3) {
      this(true, var1, var2, var3);
   }

   public zR(boolean var1, String var2, String var3, zu<?>... var4) {
      this.bT("lite-center-menu-container-title")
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

      this.GN
         .d(
            this.BI = new EN<EN<EN<?>>>().bT("center-igm-search").bT(var2 + "-center-igm-search"),
            this.GM = new AB<AB<?>>("center-menu-search").f(() -> this.Hv.close(this.GO))
         );
      this.y(this.GN);
   }

   public T c(At.a var1) {
      this.GM.f(var1);
      return (T)this;
   }

   public T BI() {
      this.GO = true;
      return (T)this;
   }

   public EN<?> sk() {
      return this.BI;
   }

   public zu<?> sq() {
      return this.GN;
   }
}
