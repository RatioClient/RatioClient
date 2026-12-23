package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

public class mF extends yM {
   private final net.badlion.clientcommon.mods.render.bF FQ;
   private final aue customModText;
   private final Ab<?> FR;
   private final Ab<?> FS;
   private final Ah<?> FT;
   private final AO<?> FU;
   private final AO<?> FV;
   private final Map<CY, aud> FW = new HashMap<>();

   public mF(net.badlion.clientcommon.mods.render.bF var1) {
      this.aM(true);
      this.FQ = var1;
      this.customModText = this.FQ.rT();
      if (this.customModText.bid() == null) {
         this.customModText.bhU();
      }

      this.customModText.a(this.customModText);
      Ab var2 = (Ab)((Ab)new Ab().bT("insider-customize-text-menu-container"))
         .d(
            new zu[]{
               new Aa(LC.b("Customize Text")).BU(),
               new zt()
                  .bT("insider-customize-text-menu-main-container")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("insider-customize-text-menu-title-container")
                           .d(new zu[]{new Ah(LC.b("Building Blocks:")).bT("insider-customize-text-menu-title")}),
                        this.FR = new Ab<Ab<?>>().bT("insider-customize-text-menu-building-block-container"),
                        new zt()
                           .bT("insider-customize-text-menu-building-block-options-row")
                           .d(
                              new zu[]{
                                 new zt()
                                    .bT("insider-customize-text-menu-background-width-anchor")
                                    .d(
                                       new zu[]{
                                          this.FT = new Ah<Ah<?>>(LC.b("Add or Subtract Background Width: {0}", this.customModText.bif()))
                                             .bT("insider-customize-text-menu-background-width-text"),
                                          new Iw(new mJ(this))
                                             .bT("insider-customize-text-menu-background-width-slider")
                                             .aN(this.customModText.bif())
                                             .D(-this.customModText.bii() - 1, 50.0F)
                                             .aM(1.0F)
                                       }
                                    ),
                                 this.FU = new AO<AO<AO<?>>>("insider-customize-text-menu-building-blocks-options-button", LC.b("Add New Line"))
                                    .bT("insider-customize-text-menu-building-blocks-options-button-first")
                                    .f(new mG(this)),
                                 this.FV = new AO<AO<?>>("insider-customize-text-menu-building-blocks-options-button", LC.b("Add New Text Block"))
                                    .f(new mI(this))
                              }
                           ),
                        new CX().bT("insider-customize-text-menu-divider"),
                        new zt()
                           .bT("insider-customize-text-menu-title-container")
                           .d(new zu[]{new Ah(LC.b("Available Variables:")).bT("insider-customize-text-menu-title")}),
                        this.FS = new Ab<Ab<?>>().bT("insider-customize-text-menu-variable-container")
                     }
                  ),
               ((Ab)new Ab().bT("insider-customize-text-menu-footer-container"))
                  .d(
                     new zu[]{
                        ((AO)new AO("insider-customize-text-menu-footer-button", LC.b("Reset to Default")).bT("insider-customize-text-menu-reset-button"))
                           .f(new mK(this)),
                        new AO("insider-customize-text-menu-footer-button", LC.b("Undo Changes")).f(new mL(this)),
                        ((AO)new AO("insider-customize-text-menu-footer-button", LC.b("Save Changes")).bT("insider-customize-text-menu-save-button"))
                           .f(new mM(this))
                     }
                  )
            }
         );
      this.c(new zu[]{var2});
      this.rP();
      this.rQ();
      this.rS();
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void close(boolean var1) {
      if (this.customModText.bhY()) {
         this.customModText.aE(null);
      }

      this.customModText.a(null);
      db.getInstance().getWrapper().getModProfileManager().aoe();
      super.close(false);
      if (var1) {
         yM var2 = db.getInstance().fI().k(nc.rb());
         if (var2 != null) {
            ((nc)var2).d(this.FQ);
         }
      }
   }

   private void rP() {
      this.FW.clear();
      int var1 = 0;

      for (aud var3 : this.customModText.bid()) {
         if (var1 > 0) {
            this.FR.y(new CX().bT("insider-customize-text-menu-building-block-divider"));
         }

         AC var4 = (AC)((AC)new AC(gP.vk).bT("insider-customize-text-menu-building-block-row-delete-icon")).f(new mN(this, var3));
         CY var5 = new CY().bT("insider-customize-text-menu-building-block-row-dnd-element").c(new mP(this, var3));

         for (auc var7 : var3.getBoxes()) {
            var5.d(new Da(new FR(this, var3, var7, true)));
         }

         this.FW.put(var5, var3);
         this.FR.y(new zt().bT("insider-customize-text-menu-building-block-row-container").d(new zu[]{var5, var4}));
         var1++;
      }
   }

   private void rQ() {
      CY var1 = new mH(this).bT("insider-customize-text-menu-variable-dnd-element").bR(false).bS(false).c(new mQ(this));

      for (auf var3 : auf.getVariables(this.FQ)) {
         var1.d(new Da(new FR(this, null, new auc(var3), false)));
      }

      this.FS.y(var1);
   }

   public void rR() {
      for (zu var2 : this.FR.getChildren()) {
         var2.rE();
      }

      this.FR.getChildren().clear();
      this.rP();

      for (zu var4 : this.FR.getChildren()) {
         var4.k(this);
      }

      this.FR.Bl();
   }

   private boolean a(aud var1, Da var2, Da var3, CY var4) {
      if (var2.BP() instanceof FR && (var3 == null || var3.BP() instanceof FR)) {
         aud var5 = this.FW.get(var4);
         if (var5 == null) {
            return false;
         } else {
            auc var6 = ((FR)var2.BP()).EM();
            int var7 = 0;
            if (var3 != null) {
               var7 = var4.Df().indexOf(var3) + 1;
            }

            if (var1 != null) {
               var1.getBoxes().remove(var6);
               var5.getBoxes().add(var7, var6);
               return true;
            } else {
               int var8 = this.customModText.gA(true) + (var6.bhJ().getLongestProbableString() == null ? 0 : var6.bhJ().getLongestProbableString().length());
               if (var8 > 120) {
                  qk var11 = new qk(
                     LC.b("Cannot Add Variable Block"),
                     LC.b("There is not enough space left in this custom text to fit that variable block. Remove some text to add more."),
                     LC.b("Okay"),
                     null,
                     null
                  );
                  db.getInstance().fI().a(var11, true);
                  return false;
               } else {
                  auc var10 = new auc(var6.bhJ());
                  var5.getBoxes().add(var7, var10);
                  this.rS();
                  Da var9 = new Da(new FR(this, var5, var10, true));
                  var4.a(var7, var9);
                  var9.BP().k(this);
                  return false;
               }
            }
         }
      } else {
         return false;
      }
   }

   public void rS() {
      if (this.customModText.bhW()) {
         this.FU.bT("insider-customize-text-menu-building-blocks-options-button-disabled");
         this.FV.bT("insider-customize-text-menu-building-blocks-options-button-disabled");
      } else {
         this.FU.bU("insider-customize-text-menu-building-blocks-options-button-disabled");
         this.FV.bU("insider-customize-text-menu-building-blocks-options-button-disabled");
      }
   }

   public aue rT() {
      return this.customModText;
   }
}
