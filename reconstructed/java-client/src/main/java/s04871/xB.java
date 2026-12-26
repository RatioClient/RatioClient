package net.badlion.a;
import mc.*;


public class xB extends qH {
   static net.badlion.clientcommon.util.cx<Boolean> a(xB var0) {
      return var0.Ln;
   }

   static EI b(xB var0) {
      return var0.Bp;
   }

   private final EI<?> Bp;
   private final net.badlion.clientcommon.util.cx<Boolean> Ln;

   public xB(IR var1, net.badlion.clientcommon.util.cx<Boolean> var2) {
      this.Ln = var2;
      IS var3 = db.getInstance().fI().zX();
      zu var4 = ((Ab)new Ab().bT("popup-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("popup-menu-header"))
                  .d(new zu[]{new Ah(LC.b("Edit {0}", var1.getName())).bT("popup-menu-header-title"), new AB("popup-menu").f(new xC(this))}),
               new zt()
                  .bT("popup-menu-anchor")
                  .d(
                     new zu[]{
                        new Ah(LC.b("New Name:")).bT("popup-menu-vertical-label"),
                        this.Bp = new EI<EI<EI<EI<?>>>>(new xD(this)).bT("popup-menu-input-field").bk(30).ch(true)
                     }
                  ),
               ((Ab)new Ab().bT("popup-menu-footer"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Cancel")).f(new xE(this))).bT("popup-menu-btn"),
                        ((AO)new AO(LC.b("Update")).f(new xF(this, var3, var1))).bT("popup-menu-btn tab-active")
                     }
                  )
            }
         );
      this.p(var4);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
