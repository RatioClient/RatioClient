package net.badlion.a;
import mc.*;

public class yf extends yc {
   public static volatile boolean SO = false;
   public static volatile int SP = 0;
   private static boolean SQ = false;
   private AC<?> SR;
   private II ST;

   @Override
   public void tick() {
      super.tick();
   }

   @Override
   public void open() {
      super.open();
   }

   @Override
   protected zu<?> yq() {
      return this.SM = ((Ah)new Ah(LC.b("Badlion Client {0}", db.minecraft.getVersionName())).bT("amm-client-version")).c(new yZ(300L, 100L));
   }

   @Override
   protected zu<?> yp() {
      return this.SM = super.yp();
   }

   @Override
   protected zt ys() {
      return new zt()
         .bT("full-screen-topleft-anchor")
         .d(
            new zu[]{
               this.SK = new AC<AC<AC<AC<AC<AC<?>>>>>>("lite-top-left-icon", gP.vA)
                  .c(new yZ(300L, 100L))
                  .c(new za(-100.0F, 0.0F, 500L))
                  .f(new net.badlion.a.yg(this))
                  .b(Ae.a.BOTH)
                  .y(this.SL = new II(LC.b("Advanced Settings")).a(IJ.a.LEFT)),
               this.SR = this.yW()
                  ? new AC<AC<AC<AC<AC<AC<?>>>>>>("lite-top-left-icon", gP.vz)
                     .c(new yZ(300L, 100L))
                     .c(new za(-100.0F, 0.0F, 500L))
                     .f(new yh(this))
                     .b(Ae.a.BOTH)
                     .y(this.ST = new II(LC.b("Share your BLC Lite access codes")).a(IJ.a.LEFT))
                  : null
            }
         );
   }

   @Override
   protected zt yr() {
      return new zt()
         .bT("full-screen-right-anchor")
         .d(new zu[]{new Ak("lite", db.minecraft.lT()).bT("lite-amm-alt").c(new yZ(300L, 100L)).c(new za(100.0F, 0.0F, 500L))});
   }

   @Override
   protected zt yt() {
      return this.bB("lite-");
   }

   @Override
   protected Gv<?> yu() {
      return new Gv<Gv<Gv<?>>>(40.0F).bT("lite-amm-image-ad").aH(2);
   }

   @Override
   protected zu<?> yv() {
      return new zt()
         .bT("lite-amm-logo-text-container")
         .d(
            new zu[]{
               ((Ah)((Ah)new Ah("BADLION CLIENT").bT("lite-amm-logo-text")).c(new yZ(300L, 100L))).c(new za(0.0F, -100.0F, 500L)),
               ((Ah)((Ah)new Ah(LC.b("The most complete all-in-one mod library for Minecraft")).bT("lite-amm-logo-text-sub")).c(new yZ(300L, 100L)))
                  .c(new za(0.0F, -100.0F, 500L))
            }
         );
   }

   @Override
   protected void yw() {
      this.close();
      db.getInstance().fI().k(yQ.Al());
   }

   @Override
   protected void yx() {
      this.bQ("lite-title-menu");
      if (this.yV()) {
         this.a(
            1,
            new JW(
               LC.b("Switch back to original BLC"),
               LC.b("You can switch back to the original Badlion Client using the button at the bottom of this menu"),
               this.SK
            )
         );
      }

      if (this.yW()) {
         this.a(
            2,
            new JW(
               LC.b("Share your BLC Lite access codes!"),
               LC.b("As an insider you can share access to BLC Lite with {0} other player(s)!", this.yY() ? 2 : 1),
               this.SR
            )
         );
      }
   }

   @Override
   public void X(boolean var1) {
      if (this.yW()) {
         this.SR.f(var1, true);
      }

      if (!var1 && this.yW()) {
         this.ST.cD(true);
      }

      super.X(var1);
   }

   private void yT() {
      if (!db.getInstance().fI().p(yQ.Al())) {
         dE var1 = db.getInstance().fu();
         if (!SQ && var1.ha() == 4) {
            this.yU();
            SQ = true;
         }
      }
   }

   private void yU() {
      db.getInstance()
         .fI()
         .a(
            new qk(
                  LC.b("Feedback Survey"),
                  LC.b(
                     "Thank you so much for using BLC Lite!\n\nWe are gathering feedback to improve BLC Lite and would love to hear from you! Let us know what you think and what you believe should be changed!"
                  ),
                  LC.b("Enter"),
                  LC.b("No Thanks"),
                  new yi(this)
               )
               .ar(false),
            true
         );
   }

   private boolean yV() {
      return false;
   }

   private boolean yW() {
      return false;
   }

   private void yX() {
      if (SO) {
         db.getInstance()
            .fI()
            .f(
               new qk(
                  LC.b("BLC Lite Access Codes"),
                  LC.b("You still have {0} unclaimed access codes available to share! Enter the website to view them.", SP),
                  LC.b("Enter"),
                  LC.b("Cancel"),
                  new yj(this)
               )
            );
         SO = false;
      }
   }

   private boolean yY() {
      return db.getInstance().getWrapper().getPermissions().contains("insider");
   }
}
