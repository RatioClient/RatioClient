package net.badlion.a;
import mc.*;

public class sv extends yM {
   public static boolean No;
   private final agB Np;
   private final Hy<?> Nq;
   private final Ah<?> Nr;
   private final Ah<?> Ns;
   private final Ah<?> Nt;
   private final Ho Nu;
   private boolean Nv;

   public sv() {
      this.aI(false);
      this.Np = db.getInstance().getWrapper().getActiveModProfile().getReplay().azn();
      int var1 = this.Np.azo().aBW();
      int var2 = this.Np.azo().aBX();
      No = true;
      Ab var3 = (Ab)((Ab)new Ab().bT("replay-render-menu-container"))
         .d(
            new zu[]{
               new Ac().BV(),
               new zt()
                  .bT("replay-render-menu-main-container")
                  .d(
                     new zu[]{
                        new zt()
                           .bT("replay-render-menu-wrapper-container")
                           .d(
                              new zu[]{
                                 this.Nu = new Ho(this.Np).aH(1).bT("replay-render-menu-preview"),
                                 new zt()
                                    .bT("replay-render-menu-preview-top")
                                    .d(
                                       new zu[]{
                                          new Ar(new sw(this), true).bT("replay-render-menu-checkbox"),
                                          new Ah(LC.b("Show Preview (Performance might suffer)")).bT("replay-render-menu-text")
                                       }
                                    ),
                                 new zt()
                                    .bT("replay-render-menu-preview-middle")
                                    .d(
                                       new zu[]{
                                          this.Ns = new Ah<Ah<?>>(LC.b("Render Time: {0} seconds", this.formatTime(this.Np.aAk())))
                                             .bT("replay-render-menu-text"),
                                          this.Nt = new Ah<Ah<?>>(LC.b("Time Left: {0} seconds", this.formatTime(this.Np.aAl()))).bT("replay-render-menu-text")
                                       }
                                    ),
                                 this.Nq = new Hy<Hy<Hy<?>>>()
                                    .bT("replay-render-menu-preview-bar")
                                    .cv(true)
                                    .d(
                                       new zu[]{
                                          this.Nr = new Ah<Ah<?>>(LC.b("Frames Rendered: {0}/{1}", this.Np.frames, this.Np.aAj()))
                                             .bT("replay-render-menu-text-inverted")
                                       }
                                    )
                              }
                           ),
                        ((Ab)new Ab().bT("replay-render-menu-preview-bottom"))
                           .d(
                              new zu[]{
                                 ((AO)new AO(LC.b("Cancel Rendering")).f(new sx(this))).bT("replay-render-menu-button"),
                                 ((AO)new AO(LC.b("Pause Rendering")).f(new sy(this))).bT("replay-render-menu-button")
                              }
                           )
                     }
                  )
            }
         );
      this.Np.azo().fb(this.Nu.isShowing());
      this.p(var3);
      this.init();
      this.I(var1, var2);
   }

   @Override
   public void render() {
      super.render();
      if (!this.isClosed()) {
         if (this.Np.running) {
            this.Nt.ca(LC.b("Render Time: {0}", this.formatTime(this.Np.aAk())));
            this.Ns.ca(LC.b("Time Left: {0}", this.formatTime(this.Np.aAl())));
            this.Nq.aK((float)this.Np.frames / this.Np.aAj());
            this.Nr.ca(LC.b("Frames Rendered: {0}/{1}", this.Np.frames, this.Np.aAj()));
         } else if (!this.Nv) {
            this.Nv = true;
            String var1;
            if (this.Np.error == 1) {
               var1 = LC.b("Video recording was stopped due to window resize. Whatever was recorded is saved.");
            } else {
               var1 = LC.b("Your video was successfully rendered. How would you like to proceed?");
            }

            qk var2 = new qk(LC.b("Rendering Complete"), var1, LC.b("Open Video Folder"), LC.b("Cancel"), new sz(this));
            yM var3 = db.getInstance().fI().f(var2);
            if (var3 != null) {
               var3.focus();
            }
         }
      }
   }

   @Override
   public void close(boolean var1) {
      this.Np.stop();
      super.close(var1);
      No = false;
      db.minecraft.k(null);
   }

   private String formatTime(long var1) {
      if (var1 >= 2147483647L) {
         return "...";
      } else {
         long var3 = var1 / 1000L;
         long var5 = 0L;
         long var7 = 0L;
         if (var3 > 60L) {
            var5 = var3 / 60L;
            var3 %= 60L;
         }

         if (var5 > 60L) {
            var7 = var5 / 60L;
            var5 %= 60L;
         }

         String var9 = LC.b("{0} seconds", var3);
         if (var5 > 0L) {
            var9 = LC.b("{0} minutes", var5) + ", " + var9;
         }

         if (var7 > 0L) {
            var9 = LC.b("{0} hours", var7) + ", " + var9;
         }

         return var9;
      }
   }
}
