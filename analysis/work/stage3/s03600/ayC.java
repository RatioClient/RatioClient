package net.badlion.a;
import mc.*;

import java.util.Collection;
import java.util.List;
import java.util.function.Consumer;

public class ayC extends qH {
   private final ayD cnO;

   public ayC(Collection<axS> var1, Consumer<List<axS>> var2) {
      super(false);
      zu var3 = ((Ab)new Ab().c(new String[]{"popup-menu", "lite-popup-menu"}))
         .d(
            new zu[]{
               ((Ab)new Ab().c(new String[]{"popup-menu-header", "lite-popup-menu-header"}))
                  .d(
                     new zu[]{
                        new Ah(LC.b("Import Waypoints")).c(new String[]{"popup-menu-header-title", "lite-popup-menu-header-title"}),
                        new AB("lite-popup-menu").f(() -> this.close(true))
                     }
                  ),
               new zt()
                  .c(new String[]{"popup-menu-anchor", "lite-popup-menu-anchor", "export-waypoints-popup-container"})
                  .d(new zu[]{this.cnO = new ayD(600.0F, var1, true)}),
               ((Ab)new Ab().c(new String[]{"popup-menu-footer", "lite-popup-menu-footer"}))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Close")).f(() -> this.close(true))).c(new String[]{"popup-menu-btn", "lite-popup-menu-btn"}),
                        ((AO)new AO(LC.b("Import")).f(() -> {
                           var2.accept(this.cnO.blH());
                           this.close(true);
                        })).c(new String[]{"popup-menu-btn", "lite-popup-menu-btn"})
                     }
                  )
            }
         );
      this.p(var3);
      this.bQ("waypoints-edit-waypoint-visual-menu");
      this.init();
      this.aG(false);
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
