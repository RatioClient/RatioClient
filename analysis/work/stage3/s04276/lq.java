package net.badlion.a;
import mc.*;

public class lq extends qH {
   public lq() {
      super(false);
      this.g(kW.class);
      dH var1 = db.getInstance().fu().hS();
      gm var2 = db.getInstance().fu().iw();
      Ah var3;
      zu var4 = ((Ab)new Ab().bT("popup-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("popup-menu-header"))
                  .d(new zu[]{new Ah(LC.b("Data Pack Editor Settings")).bT("popup-menu-header-title"), new AB("popup-menu").f(() -> this.close(true))}),
               new zt()
                  .bT("popup-menu-anchor data-pack-menu-settings-popup")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("data-pack-menu-settings-anchor")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Color Mode")).bT("data-pack-menu-settings-label"),
                                 new Dz<>(var1.iO(), dH.a.values(), var1::a, dH.a::getName).bT("data-pack-menu-settings-dropdown")
                              }
                           ),
                        new zt()
                           .bT("data-pack-menu-settings-anchor")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Font Size")).bT("data-pack-menu-settings-label"),
                                 var3 = (Ah)new Ah(String.valueOf(var1.iP().getValue())).bT("data-pack-menu-settings-label"),
                                 new Iw((Iq.a)((var2x, var3x) -> {
                                    var1.iP().setValue((int)var3x);
                                    var3.ca(String.valueOf((int)var3x));
                                 })).D(15.0F, 40.0F).aN(var1.iP().getValue().intValue()).bT("data-pack-menu-settings-slider")
                              }
                           ),
                        new zt()
                           .bT("data-pack-menu-settings-anchor")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Open Editor")).bT("data-pack-menu-settings-label"),
                                 ((AC)new AC(gP.vL).bT("data-pack-menu-settings-label"))
                                    .f(
                                       () -> {
                                          qk var1x = new qk(
                                             LC.b("Reset keybind"),
                                             LC.b("Are you sure you want to reset the keybind for \"{0}.\"", "Data Pack Editor"),
                                             LC.b("Confirm"),
                                             LC.b("Cancel"),
                                             qk.a.CONFIRM,
                                             var1xx -> {
                                                if (var1xx) {
                                                   var2.reset();
                                                }
                                             }
                                          );
                                          db.getInstance().fI().a(var1x, true);
                                       }
                                    ),
                                 new Fe(var2, LC.b("BLC Menu's")).bT("data-pack-menu-settings-dropdown")
                              }
                           )
                     }
                  ),
               ((Ab)new Ab().bT("popup-menu-footer")).d(new zu[]{((AO)new AO(LC.b("Close")).bT("popup-menu-btn")).f(new lr(this))})
            }
         );
      this.p(var4);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
