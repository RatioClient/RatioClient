package net.badlion.a;
import mc.*;


import java.util.ArrayList;

public class xw extends qH {
   static net.badlion.clientcommon.util.cx<Boolean> a(xw var0) {
      return var0.Ln;
   }

   static EI b(xw var0) {
      return var0.Bp;
   }

   static Dz c(xw var0) {
      return var0.Iq;
   }

   private final EI<?> Bp;
   private final Dz<String> Iq;
   private final net.badlion.clientcommon.util.cx<Boolean> Ln;

   public xw(net.badlion.clientcommon.util.cx<Boolean> var1) {
      this.Ln = var1;
      IS var2 = db.getInstance().fI().zX();
      ArrayList<String> var3 = new ArrayList<>();

      for (IR var5 : var2.HY()) {
         var3.add(var5.getName());
      }

      var3.remove(var2.HX().getName());
      var3.add(0, var2.HX().getName());
      zu var6 = ((Ab)new Ab().bT("popup-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("popup-menu-header"))
                  .d(new zu[]{new Ah(LC.b("Create New Menu Style")).bT("popup-menu-header-title"), new AB("popup-menu").f(new xx(this))}),
               new zt()
                  .bT("popup-menu-anchor")
                  .d(
                     new zu[]{
                        new Ah(LC.b("Style Name:")).bT("popup-menu-vertical-label"),
                        this.Bp = new EI<EI<EI<EI<?>>>>(new xy(this)).bT("popup-menu-input-field").bk(30).ch(true)
                     }
                  ),
               new zt()
                  .bT("popup-menu-anchor")
                  .d(
                     new zu[]{
                        new Ah(LC.b("Style Base:")).bT("popup-menu-vertical-label"),
                        this.Iq = new Dz<String>(var3.get(0), var3.toArray(new String[0])).bT("create-theme-dropdown")
                     }
                  ),
               ((Ab)new Ab().bT("popup-menu-footer"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Cancel")).f(new xz(this))).bT("popup-menu-btn"),
                        ((AO)new AO(LC.b("Create")).f(new xA(this, var2))).bT("popup-menu-btn tab-active")
                     }
                  )
            }
         );
      this.p(var6);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
