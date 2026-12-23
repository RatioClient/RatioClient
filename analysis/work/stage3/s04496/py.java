package net.badlion.a;
import mc.*;

public class py extends yM implements pG {
   private static final long Kk = 1000L;
   private VJ Kl;
   private final Go<?> Km;
   private final EI<?> Kn;
   private Ab<?> JB;
   private HJ Ko;
   private long Kp;

   public py() {
      this.aN(true);
      this.aM(true);
      this.JB = new Ab<Ab<Ab<?>>>()
         .bT("direct-connect-menu-container")
         .d(
            new zu[]{
               new Aa(LC.b("Direct Connect")).BU(),
               ((Ab)new Ab().bT("direct-connect-menu-header-container"))
                  .d(new zu[]{new Ah(LC.b("Connect directly to a server")).bT("direct-connect-menu-header-text")}),
               ((Ab)new Ab().bT("direct-connect-menu-main-container"))
                  .d(
                     new zu[]{
                        new zt()
                           .bT("direct-connect-menu-preview-container")
                           .d(new zu[]{new Ah(LC.b("Server Preview")).bT("direct-connect-menu-text-label"), this.Km = new Go(null).b(this)}),
                        new zt()
                           .bT("direct-connect-menu-server-address-container")
                           .d(
                              new zu[]{
                                 new Ah(LC.b("Server Address")).bT("direct-connect-menu-text-label"),
                                 this.Kn = new EI<EI<?>>(new net.badlion.a.pz(this)).bT("direct-connect-menu-server-address-input-field")
                              }
                           )
                     }
                  ),
               ((Ab)new Ab().bT("direct-connect-menu-footer-container"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Cancel")).bT("direct-connect-menu-footer-button")).f(new pA(this)),
                        ((AO)((AO)new AO(LC.b("Join Server")).bT("direct-connect-menu-footer-button")).bT("direct-connect-menu-footer-join-button"))
                           .f(new pB(this))
                     }
                  )
            }
         );
      this.Kn.Eg().cf(db.minecraft.getGameSettings().ahj());
      this.c(new zu[]{this.JB});
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   public void tick() {
      super.tick();
      this.Km.b(this.Kl);
      this.Km.ct(this.Kl.getServerName());
      this.Km.e(this.Kl.adf());
      this.Km.a(this.Kl.adc(), this.Kl.add());
      this.Km.cu(this.Kl.adg());
      this.Km.b(this.Kl.adi() ? -2L : this.Kl.adj(), this.Kl.getVersion());
      this.Km.d(this.Kl.adk(), this.Kl.adl());
      if (System.currentTimeMillis() - this.Kp >= 1000L) {
         db.jf.c(this.Kl);
      }
   }

   @Override
   public void a(Go<?> var1, boolean var2, int var3, int var4) {
      if (this.Ko != null) {
         this.Ko.rE();
         this.getElements().remove(this.Ko);
         this.Ko = null;
      }

      if (var1 != null) {
         this.Ko = new HJ(500, 800, new pC(this)).a(new Ku(var3), new Ku(var4 + 10)).bT("right-click-right-margin");
         this.Ko.a(new pD(this, var1), new Ah(LC.b("Connect")).bT("right-click-option-text"));
         boolean var5 = false;

         for (VJ var7 : db.jf.adq()) {
            if (var1.EX().Vy().equals(var7.Vy())) {
               var5 = true;
               break;
            }
         }

         if (var5) {
            this.Ko.a(new pE(this, var1), new Ah(LC.b("Edit")).bT("right-click-option-text"));
         } else {
            this.Ko.a(new pF(this, var1), new Ah(LC.b("Add Server")).bT("right-click-option-text"));
         }

         this.p(this.Ko);
         this.Ko.k(this);
         this.Ko.Bl();
      }
   }
}
