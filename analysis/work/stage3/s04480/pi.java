package net.badlion.a;
import mc.*;

public class pi extends qH {
   private final EI<?> JN;
   private final EI<?> JO;
   private final EI<?> Cw;

   public pi() {
      String var1 = "";
      String var2 = "";
      String var3 = "";
      net.badlion.clientcommon.mods.render.dh.a var4 = db.getInstance().getActiveModProfile().getTeamSpeak().bgv();
      if (var4 != null) {
         var1 = var4.getAddress();
         var2 = var4.getPassword();
         var3 = var4.bgw();
      }

      zu var5 = ((Ab)new Ab().bT("popup-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("popup-menu-header")).d(new zu[]{new Ah(LC.b("Connect")).bT("popup-menu-header-title"), new AB("popup-menu").f(new pj(this))}),
               new zt()
                  .bT("popup-menu-anchor")
                  .bT("popup-account-anchor")
                  .d(
                     new zu[]{
                        new Ah(LC.b("Server Nickname or Address:")).bT("popup-menu-vertical-label"),
                        this.JN = new EI<EI<EI<EI<?>>>>().ck(var1).bT("popup-menu-input-field").bT("popup-account-input-field")
                     }
                  ),
               new zt()
                  .bT("popup-menu-anchor")
                  .bT("popup-account-anchor")
                  .d(
                     new zu[]{
                        new Ah(LC.b("Server password:")).bT("popup-menu-vertical-label"),
                        this.JO = new EI<EI<EI<EI<?>>>>("", EV.aff).ck(var2).bT("popup-menu-input-field").bT("popup-account-input-field")
                     }
                  ),
               new zt()
                  .bT("popup-menu-anchor")
                  .bT("popup-account-anchor")
                  .d(
                     new zu[]{
                        new Ah(LC.b("Nickname:")).bT("popup-menu-vertical-label"),
                        this.Cw = new EI<EI<EI<EI<?>>>>().ck(var3).bT("popup-menu-input-field").bT("popup-account-input-field")
                     }
                  ),
               ((Ab)new Ab().bT("popup-menu-footer"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Cancel")).f(new net.badlion.a.pk(this))).bT("popup-menu-btn"),
                        ((AO)new AO(LC.b("Connect")).f(new pl(this))).bT("popup-menu-btn popup-confirm")
                     }
                  )
            }
         );
      this.p(var5);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
