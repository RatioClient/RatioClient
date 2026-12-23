package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Collection;
import java.util.List;
import net.badlion.clientcommon.util.Pair;

public class ayB extends qH {
   private final ayD cnO;
   private String cnP = net.badlion.a.ayn.bmL()[0].getA();
   private String[] cnQ = Arrays.stream(net.badlion.a.ayn.bmL()).map(var0 -> var0.getA()).toArray(String[]::new);

   public ayB(List<axS> var1) {
      super(false);
      axJ var2 = db.getInstance().getActiveModProfile().getWaypoints();
      zu var3 = ((Ab)new Ab().c(new String[]{"popup-menu", "lite-popup-menu"}))
         .d(
            new zu[]{
               ((Ab)new Ab().c(new String[]{"popup-menu-header", "lite-popup-menu-header"}))
                  .d(
                     new zu[]{
                        new Ah(LC.b("Export Waypoints")).c(new String[]{"popup-menu-header-title", "lite-popup-menu-header-title"}),
                        new AB("lite-popup-menu").f(() -> this.close(true))
                     }
                  ),
               new zt()
                  .c(new String[]{"popup-menu-anchor", "lite-popup-menu-anchor", "export-waypoints-popup-container"})
                  .d(
                     new zu[]{
                        (zu)new Ze<>(LC.b("Export format"), this.cnP, this.cnQ, var1x -> this.cnP = var1x)
                           .a(var2, 600 + (db.getInstance().fu().hl() == nd.CENTER ? 16 : 12))
                           .getValue(),
                        this.cnO = new ayD(600.0F, var1, false)
                     }
                  ),
               ((Ab)new Ab().c(new String[]{"popup-menu-footer", "lite-popup-menu-footer"}))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Close")).f(() -> this.close(true))).c(new String[]{"popup-menu-btn", "lite-popup-menu-btn"}),
                        ((AO)new AO(LC.b("Export to Clipboard")).f(() -> {
                           this.export();
                           this.close(true);
                        })).c(new String[]{"popup-menu-btn", "lite-popup-menu-btn", "waypoints-export-export-button"})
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

   private void export() {
      try {
         net.badlion.a.ayn var1 = null;

         for (Pair var5 : net.badlion.a.ayn.bmL()) {
            if (((String)var5.getA()).equals(this.cnP)) {
               var1 = (net.badlion.a.ayn)((Class)var5.getB()).getConstructor(Collection.class).newInstance(this.cnO.blH());
            }
         }

         String var7 = var1.bmM();
         db.jG.eH(var7);
      } catch (Exception var6) {
         db.jp.b(() -> db.getInstance().fI().a(new qk(LC.b("An error occured"), LC.b("Failed to export your waypoints!"), LC.b("OK"), null, null), true), 50L);
      }
   }
}
