package net.badlion.a;
import mc.*;

public class hS extends yM {
   public hS() {
      this.aM(true);
      this.c(
         new zu[]{
            new zt()
               .bT("full-screen-anchor-center-top")
               .d(
                  new zu[]{
                     new zt()
                        .bT("esc-menu-container")
                        .d(
                           new zu[]{
                              new zt().bT("esc-menu-header").d(new zu[]{new Fl("esc-menu")}),
                              new zt()
                                 .bT("esc-menu-buttons-container")
                                 .d(
                                    new zu[]{
                                       new AO("esc-menu-large-button", db.jg.cM()).f(new hT(this)),
                                       new AO("esc-menu-button", db.jg.getOptions()).f(new hU(this)),
                                       new AO("esc-menu-button", LC.b("Replay Options")).f(new hV(this)),
                                       new AO("esc-menu-large-button", LC.b("Exit Replay")).f(new hW(this))
                                    }
                                 )
                           }
                        )
                  }
               )
         }
      );
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   protected void open() {
      for (yM var2 : db.getInstance().fI().zZ()) {
         if (var2 instanceof tX) {
            tX var3 = (tX)var2;
            var3.az(true);
            var3.close();
         }

         if (var2 instanceof tN) {
            var2.close();
         }
      }

      super.open();
   }
}
