package net.badlion.a;
import mc.*;

public class ng<T extends ng<?>> extends Ab<T> {
   private final AB<?> GM;
   private final zu<?> GN;
   private boolean GO = false;

   public ng() {
      this(null);
   }

   public ng(String var1, zu<?>... var2) {
      this(true, "", var1, var2);
   }

   public ng(String var1, String var2, zu<?>... var3) {
      this(true, var1, var2, var3);
   }

   public ng(boolean var1, String var2, String var3, zu<?>... var4) {
      boolean var5 = db.minecraft.kA() != null;
      if (!var5) {
         this.sp();
      }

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
         for (zu var9 : var4) {
            this.GN.y(var9);
         }
      }

      this.GN.d(this.GM = new AB<AB<?>>("center-menu-search").f(() -> {
         if (db.getInstance().fu().hz().isTrue() && asw.isOnSkyblock()) {
            db.getInstance().fI().o(oK.class);
         }

         this.Hv.close(this.GO);
      }));
      this.y(this.GN);
   }

   public T a(At.a var1) {
      this.GM.f(var1);
      return (T)this;
   }

   public T sp() {
      this.GO = true;
      return (T)this;
   }

   public zu<?> sq() {
      return this.GN;
   }
}
