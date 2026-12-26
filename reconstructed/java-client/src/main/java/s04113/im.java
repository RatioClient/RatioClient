package net.badlion.a;
import mc.*;


import java.util.ArrayList;
import java.util.List;
import net.badlion.clientcommon.main.Launch;

public class im extends yM {
   static KV a(im var0) {
      return var0.ko;
   }

   static void b(im var0) {
      var0.pn();
   }

   static im.a c(im var0) {
      return var0.Ba;
   }

   static DR d(im var0) {
      return var0.AV;
   }

   static DR e(im var0) {
      return var0.AU;
   }

   static zt f(im var0) {
      return var0.AX;
   }

   static zV g(im var0) {
      return var0.AW;
   }

   @aBV
   public static final String AN = LC.b("Friends");
   @aBV
   public static final String AO = LC.b("Friend Requests");
   private final KV ko;
   private final zu<?> AP;
   private final DZ AQ;
   private final Ah<?> AR;
   private final AO<?> AS;
   private final AO<?> AT;
   private final DR AU;
   private final DR AV;
   private final zV AW;
   private final zt AX;
   private final zt AY;
   private HJ AZ;
   private im.a Ba = im.a.FRIENDS;

   public im() {
      this.ko = db.getInstance().eZ();
      this.AP = ((Ab)new Ab().bT("friends-menu-container"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("friends-menu-header"))
                  .d(
                     new zu[]{
                        new zt()
                           .bT("friends-menu-avatar-container")
                           .d(
                              new zu[]{
                                 this.AQ = new DZ(this.ko.LD().Fm(), this.ko.LD().bxo().getIconColor()).bT("friends-menu-avatar-player-head"),
                                 new zt()
                                    .bT("friends-menu-avatar-container-info")
                                    .d(
                                       new zu[]{
                                          new Ah(Launch.BADLION_USERNAME).bT("friends-menu-avatar-username"),
                                          new zt()
                                             .bT("friends-menu-avatar-status")
                                             .d(
                                                new zu[]{
                                                   this.AR = new Ah<Ah<Ah<?>>>(this.ko.LD().bxo().toString())
                                                      .bT("friends-menu-avatar-online-status")
                                                      .a(new Jm(this.ko.LD().bxo().getTextColor())),
                                                   new AE<>("friends-menu-avatar-online", gP.vj, KV.aqI, new in(this))
                                                }
                                             )
                                       }
                                    )
                              }
                           ),
                        new AB("friends-menu").f(this::close)
                     }
                  ),
               ((Ab)new Ab().bT("friends-menu-submenu-container"))
                  .d(
                     new zu[]{
                        this.AS = new AO<AO<AO<?>>>("friends-menu-submenu", AN).f(() -> this.a(im.a.FRIENDS)).bT("tab-active"),
                        this.AT = new AO<AO<?>>("friends-menu-submenu", this.po()).f(() -> this.a(im.a.REQUESTS))
                     }
                  ),
               ((Ab)new Ab().bT("friends-menu-search-container"))
                  .d(
                     new zu[]{
                        new EN(new io(this)).bT("friends-menu-search-container-search"),
                        ((AC)new AC("friends-menu-search-container-button", gP.wv).f(() -> {
                           qp var1 = new qp(LC.b("Add Friend"), LC.b("BLC Username:"), LC.b("Cancel"), LC.b("Add"), new ip(this));
                           db.getInstance().fI().a(var1, true);
                        })).y(new II(LC.b("Add friend")).a(IJ.a.DOWN)),
                        ((AC)new AC("friends-menu-search-container-button", gP.yB).f(() -> {
                           db.getInstance().fI().zW();
                           db.getInstance().fI().k(pL.class);
                        })).y(new II(LC.b("Open Party Menu")).a(IJ.a.DOWN)),
                        ((AC)new AC("friends-menu-search-container-button", gP.wf).f(net.badlion.a.aza.bnA()::bng))
                           .y(new II(LC.b("Open Voice Mod")).a(IJ.a.DOWN)),
                        ((AC)new AC("friends-menu-search-container-button", gP.vv).f(() -> {
                           db.getInstance().fI().zW();
                           wx var0 = (wx)db.getInstance().fI().k(wx.rb());
                           var0.g(im.class);
                           var0.b(wF.FRIENDS);
                        })).y(new II(LC.b("Friend Settings")).a(IJ.a.DOWN))
                     }
                  ),
               this.AX = new zt()
                  .bT("friends-menu-friends-parent-container")
                  .d(
                     new zu[]{
                        this.AU = new DR(this, LC.b("Favorites"), this.ko, true),
                        new CX().bT("friends-menu-friends-container-divider"),
                        this.AV = new DR(this, AN, this.ko, false)
                     }
                  )
            }
         );
      this.AY = new zt()
         .bT("friends-menu-friends-parent-container")
         .d(new zu[]{this.AW = new zV().bT("friends-menu-friends-request-search-container").n((java.util.Collection<net.badlion.a.zV.a>)this.pq())});
      this.zy().be(true).v(this.AP);
      this.p(this.AP);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.a(new yX(zc.RIGHT, 100L));
   }

   private void pn() {
      this.AQ.m(this.ko.LD().bxo().getIconColor());
      this.AR.a(new Jm(this.ko.LD().bxo().getTextColor()));
      this.AR.ca(this.ko.LD().bxo().toString());
      this.AR.Bd().Bl();
   }

   private String po() {
      List var2 = this.ko.LF();
      int var3 = 0;

      for (aGf var5 : (Iterable<aGf>)(var2)) {
         if (var5.bxv()) {
            var3++;
         }
      }

      String var1;
      if (var3 > 99) {
         var1 = "99+";
      } else {
         var1 = String.valueOf(var3);
      }

      return LC.b("Requests ({0})", var1);
   }

   public void pp() {
      this.Ba = im.a.REQUESTS;
      this.AP.getChildren().remove(this.AX);
      this.AX.rE();
      this.AP.getChildren().add(this.AY);
      this.AY.k(this);
      this.AP.Bl();
   }

   private List<zV.a> pq() {
      ArrayList var1 = new ArrayList();

      for (aGf var3 : this.ko.LF()) {
         var1.add(new zV.a(var3.getUsername(), new DW(this, var3)));
      }

      return var1;
   }

   public void pr() {
      if (this.Ba == im.a.FRIENDS) {
         this.AU.refresh();
         this.AV.refresh();
         this.AX.Bl();
      }
   }

   public void ps() {
      if (this.Ba == im.a.REQUESTS) {
         this.AW.BN();
         this.AW.n(this.pq());
         this.AW.Bl();
         this.AT.setLabel(this.po());
      }
   }

   public void a(aGf var1, int var2, int var3) {
      if (this.AZ != null) {
         this.AZ.rE();
         this.getElements().remove(this.AZ);
         this.AZ = null;
      }

      if (var1 != null) {
         this.AZ = new HJ(250, 400, () -> this.a((aGa)null, 0, 0)).a(new Ku(var2), new Ku(var3 + 10)).bT("right-click-right-margin");
         this.AZ.a(() -> db.getInstance().eZ().c(var1), new Ah(LC.b("Accept")).bT("right-click-option-text"));
         this.AZ.FZ();
         this.AZ.a(() -> db.getInstance().eZ().d(var1), new Ah(LC.b("Deny")).bT("right-click-option-text"));
         this.p(this.AZ);
         this.AZ.k(this);
         this.AZ.Bl();
      }
   }

    void a(im.a var1) {
      if (this.Ba != var1) {
         this.Ba = var1;
         if (this.Ba == im.a.FRIENDS) {
            this.AP.getChildren().remove(this.AY);
            this.AY.rE();
            this.AP.getChildren().add(this.AX);
            this.AX.k(this);
            this.AP.Bl();
            this.AS.bT("tab-active");
            this.AT.bU("tab-active");
         } else {
            this.AP.getChildren().remove(this.AX);
            this.AX.rE();
            this.AP.getChildren().add(this.AY);
            this.AY.k(this);
            this.AP.Bl();
            this.AS.bU("tab-active");
            this.AT.bT("tab-active");
         }
      }
   }

   public DT a(aGa var1) {
      return db.eX() ? new DT("lite", this, var1) : new DT(this, var1);
   }

   public void b(aGa var1) {
      LJ var2 = db.jF;
      boolean var3 = var2.MI() != aBZ.BLC_DM;
      boolean var4 = true;
      var2.b(aBZ.BLC_DM);
      aCd var5 = var2.i(var1.getUuid());
      if (var5 == null) {
         if (!var2.a(var1.getUsername(), var1.getUuid())) {
            return;
         }

         var3 = true;
      } else if (var5.isSelected()) {
         var4 = false;
      } else {
         var5.setHidden(false);
         var3 = true;
         aBZ.BLC_DM.setSelectedChat(var5);
         var2.c(var5);
      }

      yQ var6 = db.getInstance().fI();
      yM var7 = var6.r(iE.class);
      if (var7 == null) {
         var6.k(iE.class);
      } else {
         iE var8 = (iE)var7;
         if (var3) {
            var8.pE();
         }

         if (var3 || var4) {
            var8.pF();
         }
      }
   }

   public void a(aGa var1, int var2, int var3) {
      if (this.AZ != null) {
         this.AZ.rE();
         this.getElements().remove(this.AZ);
         this.AZ = null;
      }

      if (var1 != null) {
         this.AZ = new HJ(250, 400, () -> this.a((aGa)null, 0, 0)).a(new Ku(var2), new Ku(var3 + 10)).bT("right-click-right-margin");
         this.AZ
            .a(
               () -> this.b(var1),
               new zt()
                  .bT("friends-menu-friends-rc-anchor")
                  .d(new zu[]{new Ae(gP.vw).bT("friends-menu-friends-rc-send"), new Ah(LC.b("Send Message")).bT("friends-menu-friends-rc-text")})
            );
         this.AZ.FZ();
         boolean var4 = var1.isFavorite();
         this.AZ
            .a(
               () -> db.getInstance().eZ().n(var1),
               new zt()
                  .bT("friends-menu-friends-rc-anchor")
                  .d(
                     new zu[]{
                        new Ae(var4 ? gP.vy : gP.vx).bT("friends-menu-friends-rc-fav"),
                        new Ah(var4 ? LC.b("Unfavorite") : LC.b("Favorite")).bT("friends-menu-friends-rc-text")
                     }
                  )
            );
         aHT var5 = db.getInstance().fl().Ru();
         if (var5 != null && (!var5.bza().getUuid().equals(Launch.BADLION_UUID) || var5.O(var1.getUuid()) != null)) {
            if (var5.bza().getUuid().equals(Launch.BADLION_UUID) && var5.O(var1.getUuid()) != null) {
               this.AZ.FZ();
               this.AZ
                  .a(
                     () -> db.jp.l(() -> db.getInstance().fl().Rx().m(var1.getUuid())),
                     new zt()
                        .bT("friends-menu-friends-rc-anchor")
                        .d(new zu[]{new Ae(gP.wA).bT("friends-menu-friends-rc-remove"), new Ah(LC.b("Kick from party")).bT("friends-menu-friends-rc-text")})
                  );
            }
         } else {
            this.AZ.FZ();
            this.AZ
               .a(
                  () -> db.jp.l(() -> db.getInstance().fl().Rx().l(var1.getUuid())),
                  new zt()
                     .bT("friends-menu-friends-rc-anchor")
                     .d(new zu[]{new Ae(gP.wx).bT("friends-menu-friends-rc-fav"), new Ah(LC.b("Invite to Party")).bT("friends-menu-friends-rc-text")})
               );
         }

         if (var1.getServer() != null && !var1.getServer().isEmpty()) {
            this.AZ.FZ();
            this.AZ
               .a(
                  () -> {
                     String var1x = var1.getServer();
                     if (var1x != null && !var1x.isEmpty()) {
                        db.minecraft.k(db.jd.abP().a(db.jd.abP().acM(), var1x, false));
                     }
                  },
                  new zt()
                     .bT("friends-menu-friends-rc-anchor")
                     .d(new zu[]{new Ae(gP.vz).bT("friends-menu-friends-rc-connect"), new Ah(LC.b("Connect To Server")).bT("friends-menu-friends-rc-text")})
               );
         }

         this.AZ.FZ();
         this.AZ
            .a(
               () -> db.getInstance().eZ().m(var1),
               new zt()
                  .bT("friends-menu-friends-rc-anchor")
                  .d(new zu[]{new Ae(gP.wr).bT("friends-menu-friends-rc-remove"), new Ah(LC.b("Remove Friend")).bT("friends-menu-friends-rc-text")})
            );
         this.p(this.AZ);
         this.AZ.k(this);
         this.AZ.Bl();
      }
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Friends").Qr());
   }

    static enum a {
      FRIENDS,
      REQUESTS;
   }
}
