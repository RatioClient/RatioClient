package net.badlion.a;
import mc.*;

import java.util.Collection;
import java.util.Collections;

public class rE extends rD {
   @aBV
   public static final String Mt = LC.b("Profile Settings");
   private final Yl Mu;

   public rE(Yl var1) {
      this.Mu = var1;
      this.bp(Mt);
   }

   @Override
   public Collection<zu<?>> vR() {
      eh var1 = this.Mu.getTextModeSettings();
      dO var2 = this.Mu.getGraphicModeSettings();
      return Collections.singleton(
         new zt()
            .bT("profile-menu-settings-container")
            .d(
               new zu[]{
                  ((Ab)((Ab)new Ab().c(new String[]{"profile-menu-settings-sub-container", "profile-center-menu-sub-container"}))
                        .bT("profile-menu-settings-sub-container-first"))
                     .d(
                        new zu[]{
                           ((Ab)new Ab().bT("profile-menu-settings-sub-container-header"))
                              .d(new zu[]{new Ah(LC.b("Text Mode")).c(new String[]{"profile-menu-text", "profile-center-menu-label"})}),
                           new zt()
                              .bT("profile-menu-settings-sub-container-main")
                              .d(
                                 new zu[]{
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(
                                          new zu[]{
                                             new Aw(var1.jp(), new rF(this)).bT("lite-profile-menu-toggle"),
                                             new Ah(LC.b("Text Shadow")).bT("lite-profile-menu-text")
                                          }
                                       ),
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(new zu[]{new Aw(var1.iG()).bT("lite-profile-menu-toggle"), new Ah(LC.b("Badlion Font")).bT("lite-profile-menu-text")}),
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(
                                          new zu[]{
                                             new AY(var1.jK(), true, true, false).bT("lite-profile-menu-color-picker"),
                                             new Ah(LC.b("Value")).bT("lite-profile-menu-text")
                                          }
                                       ),
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(
                                          new zu[]{
                                             new AY(var1.jJ(), true, true, false).bT("lite-profile-menu-color-picker"),
                                             new Ah(LC.b("Prefix")).bT("lite-profile-menu-text")
                                          }
                                       ),
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(
                                          new zu[]{
                                             new Ar(new rG(this, var1), var1.jQ().isEnabled()).bT("lite-profile-menu-checkbox"),
                                             new AY(var1.jQ(), true, true, false).bT("lite-profile-menu-color-picker"),
                                             new Ah(LC.b("Brackets")).bT("lite-profile-menu-text")
                                          }
                                       ),
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(
                                          new zu[]{
                                             new Ar(new rH(this, var1), var1.jj().isEnabled()).bT("lite-profile-menu-checkbox"),
                                             new AY(var1.jj(), true, true, false).bT("lite-profile-menu-color-picker"),
                                             new Ah(LC.b("Prefix Brackets")).bT("lite-profile-menu-text")
                                          }
                                       ),
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(
                                          new zu[]{
                                             new Dg<>(var1.jO().getValue(), gc.values(), new rI(this, var1), new rJ(this)).bT("lite-profile-menu-dropdown"),
                                             new Ah(LC.b("Bracket Format")).bT("lite-profile-menu-text")
                                          }
                                       )
                                 }
                              )
                        }
                     ),
                  ((Ab)new Ab().c(new String[]{"profile-menu-settings-sub-container", "profile-center-menu-sub-container"}))
                     .d(
                        new zu[]{
                           ((Ab)new Ab().bT("profile-menu-settings-sub-container-header"))
                              .d(new zu[]{new Ah(LC.b("Graphics")).c(new String[]{"profile-menu-text", "profile-center-menu-label"})}),
                           new zt()
                              .bT("profile-menu-settings-sub-container-main")
                              .d(
                                 new zu[]{
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(
                                          new zu[]{
                                             new Aw(var2.jp(), new rK(this)).bT("lite-profile-menu-toggle"),
                                             new Ah(LC.b("Text Shadow")).bT("lite-profile-menu-text")
                                          }
                                       ),
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(new zu[]{new Aw(var2.iG()).bT("lite-profile-menu-toggle"), new Ah(LC.b("Badlion Font")).bT("lite-profile-menu-text")}),
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(
                                          new zu[]{
                                             new AY(var2.jg(), true, true, true).bT("lite-profile-menu-color-picker"),
                                             new Ah(LC.b("Background")).bT("lite-profile-menu-text")
                                          }
                                       ),
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(
                                          new zu[]{
                                             new AY(var2.ji(), true, true, false).bT("lite-profile-menu-color-picker"),
                                             new Ah(LC.b("Text")).bT("lite-profile-menu-text")
                                          }
                                       ),
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(
                                          new zu[]{
                                             new Ar(new rL(this, var2), var2.jj().isEnabled()).bT("lite-profile-menu-checkbox"),
                                             new AY(var2.jj(), true, true, false).bT("lite-profile-menu-color-picker"),
                                             new Ah(LC.b("Brackets")).bT("lite-profile-menu-text")
                                          }
                                       ),
                                    new zt()
                                       .bT("lite-profile-menu-settings-line")
                                       .d(
                                          new zu[]{
                                             new Aw(var2.jo()).bT("lite-profile-menu-toggle"), new Ah(LC.b("Rounded Corners")).bT("lite-profile-menu-text")
                                          }
                                       )
                                 }
                              )
                        }
                     )
               }
            )
      );
   }
}
