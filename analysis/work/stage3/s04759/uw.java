package net.badlion.a;
import mc.*;

public class uw extends qH {
   private final String Pn;
   private final uT Po;
   private final EI<?> Bp;

   public uw(uT var1, String var2) {
      this.Pn = var2;
      this.Po = var1;
      zu var3 = ((Ab)new Ab().bT("popup-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(this.Pn).bT("popup-menu-header-title"), new AB("popup-menu").f(new ux(this))}),
               new zt()
                  .bT("popup-menu-anchor")
                  .d(
                     new zu[]{
                        new Ah(LC.b("Profile Name:")).bT("popup-menu-label"), this.Bp = new EI<EI<?>>(LC.b("Name"), this.Pn).bT("popup-menu-input-field")
                     }
                  ),
               ((Ab)new Ab().bT("popup-menu-footer"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.translate("Delete")).f(new uy(this))).c(new String[]{"popup-menu-btn", "popup-delete"}),
                        ((AO)new AO(LC.b("Close")).f(new net.badlion.a.uz(this))).bT("popup-menu-btn"),
                        ((AO)new AO(LC.b("Update")).f(new uA(this))).c(new String[]{"popup-menu-btn", "popup-confirm"})
                     }
                  )
            }
         );
      this.p(var3);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
