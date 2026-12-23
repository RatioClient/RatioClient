package net.badlion.a;
import mc.*;

import java.util.List;
import net.badlion.clientcommon.main.Launch;

public class mb extends yM {
   private final Ah<?> EI;
   private final Ah<?> EJ;
   private final Ab<?> EK;
   private static final String EL = "https://support.badlion.net/hc/en-us/articles/4404197112978-Insider-Nametag-Border";
   private final aCU oK;
   private final aCL borderStyle;

   public mb(aCU var1) {
      this.aM(true);
      this.oK = var1;
      this.borderStyle = new aCL(var1.brz());
      Ab var2 = (Ab)((Ab)new Ab().bT("nametag-border-menu-container"))
         .d(
            new zu[]{
               new Aa(
                     LC.b("Nametag Border"),
                     new AC("hd-skin-menu-help", gP.vD)
                        .f(() -> db.minecraft.dI("https://support.badlion.net/hc/en-us/articles/4404197112978-Insider-Nametag-Border"))
                  )
                  .BU(),
               new zt()
                  .bT("nametag-border-menu-main-container")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("nametag-border-menu-preview-container")
                           .d(
                              new zu[]{
                                 new Fd(this.borderStyle)
                                    .bT("nametag-border-menu-preview-element")
                                    .aH(1)
                                    .y(new Ah(Launch.BADLION_USERNAME).bT("nametag-border-menu-preview-username"))
                              }
                           ),
                        new zt()
                           .bT("nametag-border-menu-options-container")
                           .d(
                              new zu[]{
                                 new zt()
                                    .bT("nametag-border-menu-option-row")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Color Mode")).bT("nametag-border-menu-option-label"),
                                          new Dz<>(this.borderStyle.bqO(), aCL.a.values(), this.borderStyle::a, aCL.a::getName)
                                             .bT("nametag-border-menu-option-dropdown")
                                       }
                                    ),
                                 new zt()
                                    .bT("nametag-border-menu-option-row")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Animation Speed")).bT("nametag-border-menu-option-label"),
                                          this.EI = new Ah<Ah<?>>(String.valueOf(this.borderStyle.bqM())).bT("nametag-border-menu-option-slider-value"),
                                          new Iw((Iq.a)((var1x, var2x) -> {
                                             if (!var1x.Gr()) {
                                                this.borderStyle.hJ((int)var2x);
                                                this.EI.ca(String.valueOf((int)var2x));
                                             }
                                          })).bT("nametag-border-menu-option-slider").D(1.0F, 50.0F).aM(1.0F).aN(this.borderStyle.bqM())
                                       }
                                    ),
                                 new zt()
                                    .bT("nametag-border-menu-option-row")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Direction")).bT("nametag-border-menu-option-label"),
                                          new Dz<>(this.borderStyle.bqR(), aCL.b.values(), this.borderStyle::a, aCL.b::getName)
                                             .bT("nametag-border-menu-option-dropdown")
                                       }
                                    ),
                                 new zt()
                                    .bT("nametag-border-menu-option-row")
                                    .d(
                                       new zu[]{
                                          new Ah(LC.b("Segment Size")).bT("nametag-border-menu-option-label"),
                                          this.EJ = new Ah<Ah<?>>(String.valueOf(Math.round(this.borderStyle.bqN() / 100.0F * 32.0F)))
                                             .bT("nametag-border-menu-option-slider-value"),
                                          this.rj()
                                       }
                                    )
                              }
                           ),
                        new CX().bT("nametag-border-menu-divider"),
                        new zt()
                           .bT("nametag-border-menu-colors-title-container")
                           .d(new zu[]{new Ah(LC.b("Nametag Border Colors")).bT("nametag-border-menu-colors-title")}),
                        this.EK = new Ab<Ab<?>>().bT("nametag-border-menu-colors-container"),
                        new zt()
                           .bT("nametag-border-menu-colors-add-container")
                           .d(new zu[]{new AO("nametag-border-menu-colors-add", LC.b("Add Color")).f(() -> {
                              this.borderStyle.bqQ().add(new aCN());
                              this.rl();
                           })})
                     }
                  ),
               ((Ab)new Ab().bT("nametag-border-menu-footer-container"))
                  .d(
                     new zu[]{
                        new AO("nametag-border-menu-footer-button", LC.b("Cancel")).f(() -> this.close(true)),
                        ((AO)new AO("nametag-border-menu-footer-button", LC.b("Save")).bT("nametag-border-menu-save-button"))
                           .f(
                              () -> {
                                 if (!this.oK.a(this.borderStyle)) {
                                    db.getInstance()
                                       .fJ()
                                       .a(
                                          new aHI()
                                             .lM(LC.b("Updating Border"))
                                             .lN(LC.b("Something went wrong trying to save your border!"))
                                             .a(aHH.a.ERROR)
                                             .byS()
                                       );
                                 } else {
                                    db.getInstance()
                                       .eY()
                                       .c(
                                          this.oK,
                                          var0 -> {
                                             if (var0.isSuccess()) {
                                                db.getInstance()
                                                   .fJ()
                                                   .a(
                                                      new aHI()
                                                         .lM(LC.b("Updating Border"))
                                                         .lN(LC.b("Successfully updated your nametag border"))
                                                         .a(aHH.a.SUCCESS)
                                                         .byS()
                                                   );
                                             } else {
                                                db.getInstance()
                                                   .fJ()
                                                   .a(
                                                      new aHI()
                                                         .lM(LC.b("Updating Border"))
                                                         .lN(LC.b("Failed to update your nametag border"))
                                                         .a(aHH.a.ERROR)
                                                         .byS()
                                                   );
                                             }
                                          }
                                       );
                                    this.close(true);
                                 }
                              }
                           )
                     }
                  )
            }
         );
      this.rk();
      this.p(var2);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.aL(true);
   }

   private Iw rj() {
      return new Iw((Iq.a)((var1, var2) -> {
         this.EJ.ca(String.valueOf((int)var2));
         if (!var1.Gr()) {
            this.borderStyle.hI(Math.round(var2 / 32.0F * 100.0F));
         }
      })).bT("nametag-border-menu-option-slider").D(1.0F, 32.0F).aM(1.0F).aN(Math.round(this.borderStyle.bqN() / 100.0F * 32.0F));
   }

   private void rk() {
      List var1 = this.borderStyle.bqQ();

      for (int var2 = 0; var2 < var1.size(); var2++) {
         aCN var3 = (aCN)var1.get(var2);
         int var4 = var2;
         this.EK
            .y(
               new zt()
                  .bT("nametag-border-menu-color-row")
                  .d(
                     new zu[]{
                        new Ah(LC.b("Color")).bT("nametag-border-menu-color-label"),
                        new AY(var3).bT("nametag-border-menu-color-picker"),
                        var1.size() > 1
                           ? ((AC)((AC)new AC(gP.vk).bT("nametag-border-menu-delete-btn"))
                                 .f(
                                    () -> {
                                       qk var2x = new qk(
                                          LC.b("Delete Color"),
                                          LC.b("Are you sure you want to delete this color?"),
                                          LC.b("Delete"),
                                          LC.b("Cancel"),
                                          qk.a.DELETE,
                                          var2xx -> {
                                             if (var2xx) {
                                                this.borderStyle.bqQ().remove(var4);
                                                this.rl();
                                             }
                                          }
                                       );
                                       db.getInstance().fI().a(var2x, true);
                                    }
                                 ))
                              .b(Ae.a.BOTH)
                           : null
                     }
                  )
            );
      }
   }

   private void rl() {
      for (zu var2 : this.EK.getChildren()) {
         var2.rE();
      }

      this.EK.getChildren().clear();
      this.rk();

      for (zu var4 : this.EK.getChildren()) {
         var4.k(this);
      }

      this.EK.Bl();
   }
}
