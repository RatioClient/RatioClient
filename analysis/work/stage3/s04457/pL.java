package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.main.Launch;

public class pL extends yM {
   @aBV
   public static final String KJ = LC.b("Your Party");
   private final OG kq = db.getInstance().fl();
   private final zu<?> AP;
   private final EN<?> BY;
   private final zt KK;
   private HJ KL;

   public pL() {
      this.aM(true);
      this.AP = ((Ab)new Ab().bT("party-menu-container"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("party-menu-header")).d(new zu[]{new Ah(KJ).bT("party-menu-header-title"), new AB("party-menu").f(new pM(this))}),
               ((Ab)new Ab().bT("party-menu-search-container"))
                  .d(
                     new zu[]{
                        this.BY = new EN<EN<?>>(LC.b("Invite Player"), null).bT("party-menu-search-container-search"),
                        new AC("party-menu-search-container-button", gP.wx).f(new pN(this))
                     }
                  ),
               this.KK = new zt().bT("party-menu-parent-container")
            }
         );
      this.vC();
      this.zy().v(this.AP);
      this.p(this.AP);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private void vC() {
      aHT var1 = this.kq.Ru();
      if (var1 == null) {
         this.vD();
         this.KK.y(new Ah(LC.b("You are currently not in a party!")).bT("party-menu-no-party"));
      } else {
         this.KK
            .d(new zu[]{new Ah(LC.b("Leader")).bT("party-menu-role-title"), new GQ(var1.bza(), false), new Ah(LC.b("Members")).bT("party-menu-role-title")});
         boolean var2 = Launch.BADLION_UUID.equals(var1.bza().getUuid());

         for (aHW var4 : var1.bzb().values()) {
            if (var4.bzh() != aHX.LEADER) {
               this.KK.y(new GQ(var4, var2));
            }
         }

         this.vD();
         this.AP.y(((Ab)new Ab().bT("party-menu-footer-container")).d(new zu[]{new AI("party-menu-button", gP.wy, LC.b("Leave Party")).f(new pO(this))}));
         if (var1.bza().getUuid().equals(Launch.BADLION_UUID)) {
            this.AP.y(((Ab)new Ab().bT("party-menu-footer-container")).d(new zu[]{new AI("party-menu-button", gP.wB, LC.b("Disband Party")).f(new pP(this))}));
         }
      }
   }

   private void vD() {
      if (this.kq.Rt().size() > 0) {
         this.KK.d(new zu[]{new Ah(LC.b("Pending Invites")).bT("party-menu-role-title")});

         for (aHU var2 : this.kq.Rt()) {
            this.KK.y(new GL(var2, var2.bzf().equals(Launch.BADLION_UUID)));
         }
      }
   }

   public void a(aHW var1, int var2, int var3) {
      if (this.KL != null) {
         this.KL.rE();
         this.getElements().remove(this.KL);
         this.KL = null;
      }

      if (var1 != null && !var1.getUuid().equals(Launch.BADLION_UUID)) {
         aHT var4 = this.kq.Ru();
         if (var4 != null && var4.bza().getUuid().equals(Launch.BADLION_UUID)) {
            this.KL = new HJ(250, 400, new pQ(this)).a(new Ku(var2), new Ku(var3 + 10)).bT("right-click-right-margin");
            this.KL
               .a(
                  new pR(this, var1),
                  new zt()
                     .bT("party-menu-member-rc-anchor")
                     .d(new zu[]{new Ae(gP.wA).bT("party-menu-member-rc-icon"), new Ah(LC.b("Kick Member")).bT("party-menu-member-rc-text")})
               );
            this.KL.FZ();
            this.KL
               .a(
                  new pT(this, var1),
                  new zt()
                     .bT("party-menu-member-rc-anchor")
                     .d(new zu[]{new Ae(gP.wz).bT("party-menu-member-rc-icon"), new Ah(LC.b("Make Leader")).bT("party-menu-member-rc-text")})
               );
            this.KL.FZ();
            aeR var5 = db.getInstance().getWrapper().getActiveModProfile().getTacticalMarkers();
            boolean var6 = var5.v(var1.getUuid());
            this.KL
               .a(
                  new pV(this, var5, var1),
                  new zt()
                     .bT("party-menu-member-rc-anchor")
                     .d(
                        new zu[]{
                           new Ae(gP.wA).bT("party-menu-member-rc-icon"),
                           new Ah(var6 ? LC.b("Unmute Pings") : LC.b("Mute Pings")).bT("party-menu-member-rc-text")
                        }
                     )
               );
            this.p(this.KL);
            this.KL.k(this);
            this.KL.Bl();
         }
      }
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Party").Qr());
   }
}
