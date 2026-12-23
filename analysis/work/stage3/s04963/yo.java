package net.badlion.a;
import mc.*;

public class yo extends yM {
   public yo() {
      this.aI(false);
      this.aN(true);
      this.aM(true);
      this.c(
         new zu[]{
            new zt()
               .bT("unsupported-menu")
               .d(
                  new zu[]{
                     ((Ab)new Ab().bT("unsupported-menu-container"))
                        .d(
                           new zu[]{
                              new Ah(LC.b("Important Notice!")).bT("unsupported-menu-title"),
                              new Ah(LC.b("This version of the launcher is no longer supported.")).bT("unsupported-menu-text"),
                              new Ah(LC.b("Please download the launcher again from our website and install the client again.")).bT("unsupported-menu-text"),
                              new Ah(LC.b("This process will not reset your settings and is required to continue playing!")).bT("unsupported-menu-text"),
                              ((AO)new AO(LC.b("Download Launcher")).bT("unsupported-menu-button")).f(new yp(this))
                           }
                        )
                  }
               )
         }
      );
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
