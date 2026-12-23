package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import net.badlion.a.AB;
import net.badlion.a.AO;
import net.badlion.a.Ab;
import net.badlion.a.Ah;
import net.badlion.a.EN;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.db;
import net.badlion.a.qH;
import net.badlion.a.zt;
import net.badlion.a.zu;

public class Q extends qH {
   private P.a bII;
   private EN bIJ;
   private EN bIK;
   private P bIL;

   public Q(P.a var1, P var2) {
      this.bIL = var2;
      String var3 = "";
      if (db.eX()) {
         var3 = "lite";
      }

      this.bII = var1.m(this).gr(37);
      zu var4 = ((Ab)((Ab)((Ab)new Ab().aH(31)).bT("popup-menu")).bT(var3 + "-popup-menu"))
         .d(
            new zu[]{
               ((Ab)((Ab)new Ab().bT("popup-menu-header")).bT(var3 + "-popup-menu-header"))
                  .d(
                     new zu[]{
                        ((Ah)new Ah(LC.b("Edit Inventory Button")).bT("popup-menu-header-title")).bT(var3 + "-popup-menu-header-title"),
                        new AB(var3.isEmpty() ? "popup-menu" : var3 + "-popup-menu").f(new R(this))
                     }
                  ),
               new zt()
                  .bT("popup-menu-anchor")
                  .bT(var3 + "-popup-menu-anchor")
                  .d(
                     new zu[]{
                        ((Ab)new Ab().bT("sib-edit-preview-button-container")).y(this.bII.bj(false).bT("sib-edit-preview-button")),
                        ((Ah)new Ah(LC.b("Display Item Id:")).bT("popup-menu-label")).bT(var3 + "-popup-menu-label"),
                        this.bIJ = (EN)new EN(LC.b("eg HYPERION")).bT("sib-edit-input-box"),
                        ((Ah)new Ah(LC.b("Command When Clicked:")).bT("popup-menu-label")).bT(var3 + "-popup-menu-label"),
                        this.bIK = (EN)new EN(LC.b("eg /warp dungeon_hub")).bT("sib-edit-input-box")
                     }
                  ),
               ((Ab)((Ab)new Ab().bT("popup-menu-footer")).bT(var3 + "-popup-menu-footer"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Save")).f(new S(this))).c(new String[]{"popup-menu-btn", var3 + "-popup-menu-btn"}),
                        ((AO)new AO(LC.b("Cancel")).f(new T(this))).c(new String[]{"popup-menu-btn", var3 + "-popup-menu-btn"})
                     }
                  )
            }
         );
      ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      this.bIJ.Eg().cf(var5.inventoryButtonItems.get(var1.aUi()));
      this.bIK.Eg().cf(var5.inventoryButtonCommands.get(var1.aUi()));
      this.bIJ.Eg().q(new U(this));
      this.p(var4);
      this.bQ("skyblock-inventory-buttons-edit-button");
      this.init();
      this.aG(false);
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private void save() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      String var2 = "";
      if (this.bIJ.Eg().DU().length() > 0) {
         var2 = this.bIJ.Eg().DU().split(WY.GRAY.toString())[0];
      }

      var1.inventoryButtonItems.set(this.bII.aUi(), var2);
      var1.inventoryButtonCommands.set(this.bII.aUi(), this.bIK.Eg().DU());
      this.bIL.aUf();
   }

   @Override
   public void tick() {
      this.Cd();
      super.tick();
   }

   private void Cd() {
      String var1 = this.bIK.Eg().DU();
      if (!var1.startsWith("/") && var1.length() > 0) {
         var1 = "/" + var1;
         this.bIK.Eg().cf(var1);
      }

      String var2 = this.bIJ.Eg().DU();
      if (!var2.isEmpty()) {
         var2 = var2.toUpperCase().replace(' ', '_').split(WY.GRAY.toString())[0];
      }

      ArrayList var3 = new ArrayList();

      for (String var5 : ais.bhx.aFK().keySet()) {
         if (var5.startsWith(var2) && var5.length() != var2.length()) {
            var3.add(var5);
         }
      }

      if (!var3.isEmpty()) {
         String var6 = (String)var3.get((int)(System.currentTimeMillis() / 2000L) % var3.size());
         String var8 = WY.GRAY + var6.replace(var2, "");
         this.bIJ.Eg().ci(var8);
      } else {
         this.bIJ.Eg().ci("");
      }

      if (!this.bIJ.Eg().DU().equals(var2)) {
         int var7 = this.bIJ.Eg().getCaretPosition();
         this.bIJ.Eg().cf(var2);
         this.bIJ.Eg().setCaretPosition(var7);
      }

      this.bII.iQ(var2);
      this.bII.iR(var1);
      this.bII.Bl();
   }
}
