package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;

public abstract class qW extends yM {
   protected final String ED;

   public qW(String var1) {
      this.aM(true);
      this.ED = var1;
   }

   protected Collection<zu<?>> au(boolean var1) {
      Yl var2 = db.getInstance().getActiveModProfile();
      return Arrays.asList(
         new zt()
            .bT("profile-menu-line" + (var1 ? "-side" : ""))
            .d(
               new zu[]{
                  ((AO)new AO(LC.b("New Profile")).f(() -> {
                     db.getInstance().getModProfileManager().aob();
                     this.close();
                     yM var1x = db.getInstance().fI().k(rb());
                     var1x.b(this.zH());
                  })).bT("profile-menu-button" + (var1 ? "-side" : "")),
                  ((AO)new AO(LC.b("Presets")).f(() -> {
                     this.close();
                     yM var1x = db.getInstance().fI().a(ry.class, true);
                     var1x.g(rb());
                  })).bT("profile-menu-button" + (var1 ? "-side" : "")),
                  ((AO)new AO(LC.b("Search")).f(() -> {
                     this.close();
                     yM var1x = db.getInstance().fI().a(rM.class, true);
                     var1x.g(rb());
                  })).bT("profile-menu-button" + (var1 ? "-side" : "")),
                  ((AO)new AO(LC.b("Uploaded")).f(() -> {
                     this.close();
                     yM var1x = db.getInstance().fI().a(rP.class, true);
                     var1x.g(rb());
                  })).bT("profile-menu-button" + (var1 ? "-side" : "")),
                  ((AO)new AO(LC.b("Open Folder")).f(() -> db.minecraft.k(db.getInstance().getModProfileManager().aoo())))
                     .bT("profile-menu-button" + (var1 ? "-side" : ""))
               }
            ),
         new zt()
            .bT("profile-menu-line")
            .d(
               new zu[]{
                  new Ah(LC.b("Default Mod Mode")).bT("profile-menu-text"),
                  new zt()
                     .bT("profile-menu-select-button-container")
                     .d(
                        new zu[]{
                           new IH(LC.b("Graphics"))
                              .s(() -> var2.getDefaultModMode() == gb.GRAPHICS)
                              .f(() -> var2.setDefaultModMode(gb.GRAPHICS))
                              .bT("profile-menu-select-button"),
                           new IH(LC.b("Text"))
                              .s(() -> var2.getDefaultModMode() == gb.TEXT)
                              .f(() -> var2.setDefaultModMode(gb.TEXT))
                              .bT("profile-menu-select-button")
                        }
                     )
               }
            ),
         new zt()
            .bT("profile-menu-line")
            .d(new zu[]{new Ah(LC.b("Hide Mods in F3")).bT("profile-menu-text"), new Aw(var2.getHideModsInF3()).bT("profile-menu-switch")}),
         this.a(var2)
      );
   }

   protected final Collection<zV.a> vJ() {
      return this.bo(null);
   }

   protected Collection<zV.a> bo(String var1) {
      ArrayList var2 = new ArrayList();
      YC var3 = db.getInstance().getModProfileManager();

      for (YB var5 : var3.wa()) {
         var2.add(new zV.a(var5.getName(), this.a(var5, var1)));
      }

      return var2;
   }

   protected Hc<?> a(YB var1, String var2) {
      db.getInstance().getModProfileManager().n(var1);
      Hc var3 = new Hc(var1);
      if (var2 != null) {
         var3.bT(var2);
      }

      return var3;
   }

   public zu<?> a(Yl var1) {
      eh var2 = var1.getTextModeSettings();
      dO var3 = var1.getGraphicModeSettings();
      return new zt()
         .bT("profile-menu-settings-container")
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().c(new String[]{"profile-menu-settings-sub-container", this.ED + "-sub-container"}))
                     .bT("profile-menu-settings-sub-container-first"))
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("profile-menu-settings-sub-container-header"))
                           .d(new zu[]{new Ah(LC.b("Text Mode")).c(new String[]{"profile-menu-text", this.ED + "-label"})}),
                        new zt()
                           .bT("profile-menu-settings-sub-container-main")
                           .d(
                              new zu[]{
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line", this.ED + "-line"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Text Shadow")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new Aw(var2.jp(), var0 -> db.jn.clearCache()).bT("profile-menu-switch")
                                       }
                                    ),
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line", this.ED + "-line"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Badlion Font")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new Aw(var2.iG()).bT("profile-menu-switch")
                                       }
                                    ),
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line", this.ED + "-line"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Vanilla Font")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new Aw(var2.jq(), var0 -> db.jn.clearCache()).bT("profile-menu-switch")
                                       }
                                    ),
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line-3", this.ED + "-line-3"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Brackets")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new Ar((Function<Boolean, Boolean>)(var1x -> {
                                             var2.jQ().setEnabled(var1x);
                                             return var1x;
                                          }), var2.jQ().isEnabled()).bT("profile-menu-checkbox"),
                                          new AY(var2.jQ()).bT("profile-menu-color-picker")
                                       }
                                    ),
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line", this.ED + "-line"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Prefix")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new AY(var2.jJ()).bT("profile-menu-color-picker")
                                       }
                                    ),
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line-3", this.ED + "-line-3"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Prefix Brackets")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new Ar((Function<Boolean, Boolean>)(var1x -> {
                                             var2.jj().setEnabled(var1x);
                                             return var1x;
                                          }), var2.jj().isEnabled()).bT("profile-menu-checkbox"),
                                          new AY(var2.jj()).bT("profile-menu-color-picker")
                                       }
                                    ),
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line", this.ED + "-line"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Value")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new AY(var2.jK()).bT("profile-menu-color-picker")
                                       }
                                    ),
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line", this.ED + "-line"})
                                    .d(
                                       new zu[]{
                                          new Dz<>(var2.jO().getValue(), gc.values(), var1x -> var2.jO().setValue(var1x), var0 -> var0.getExampleString())
                                             .bT("profile-menu-dropdown")
                                       }
                                    )
                              }
                           )
                     }
                  ),
               ((Ab)new Ab().c(new String[]{"profile-menu-settings-sub-container", this.ED + "-sub-container"}))
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("profile-menu-settings-sub-container-header"))
                           .d(new zu[]{new Ah(LC.b("Graphics")).c(new String[]{"profile-menu-text", this.ED + "-label"})}),
                        new zt()
                           .bT("profile-menu-settings-sub-container-main")
                           .d(
                              new zu[]{
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line", this.ED + "-line"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Text Shadow")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new Aw(var3.jp(), var0 -> db.jn.clearCache()).bT("profile-menu-switch")
                                       }
                                    ),
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line", this.ED + "-line"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Badlion Font")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new Aw(var3.iG()).bT("profile-menu-switch")
                                       }
                                    ),
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line", this.ED + "-line"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Vanilla Font")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new Aw(var3.jq(), var0 -> db.jn.clearCache()).bT("profile-menu-switch")
                                       }
                                    ),
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line", this.ED + "-line"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Background")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new AY(var3.jg(), true, true, true).bT("profile-menu-color-picker")
                                       }
                                    ),
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line", this.ED + "-line"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Text")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new AY(var3.ji()).bT("profile-menu-color-picker")
                                       }
                                    ),
                                 new zt()
                                    .c(new String[]{"profile-menu-settings-line-3", this.ED + "-line-3"})
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Brackets")).c(new String[]{"profile-menu-text", this.ED + "-label"}),
                                          new Ar((Function<Boolean, Boolean>)(var1x -> {
                                             var3.jj().setEnabled(var1x);
                                             return var1x;
                                          }), var3.jj().isEnabled()).bT("profile-menu-checkbox"),
                                          new AY(var3.jj()).bT("profile-menu-color-picker")
                                       }
                                    )
                              }
                           )
                     }
                  )
            }
         );
   }

   public static Class<? extends qW> rb() {
      if (db.minecraft.kA() != null) {
         if (ais.aDz()) {
            return oW.class;
         }

         nd var0 = db.getInstance().fu().hl();
         if (var0 != null) {
            return var0 == nd.CENTER ? nq.class : rh.class;
         }
      }

      return nq.class;
   }

   public void sF() {
   }
}
