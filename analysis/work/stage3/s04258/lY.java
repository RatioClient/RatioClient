package net.badlion.a;
import mc.*;

import java.net.URISyntaxException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class lY extends qH {
   private static final Logger LOGGER = LogManager.getLogger(lY.class);

   public lY(String var1) {
      zu var2 = ((Ab)new Ab().bT("popup-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("popup-menu-header"))
                  .d(new zu[]{new Ah(LC.b("Upgrade Today!")).bT("popup-menu-header-title"), new AB("popup-menu").f(() -> this.close(true))}),
               new zt().bT("popup-menu-anchor").bT("popup-insider-anchor").d(new zu[]{new Ae(gP.wp).bT("popup-insider-image")}),
               new zt()
                  .bT("popup-menu-anchor")
                  .d(new zu[]{new Ah(LC.b("Come check out the store and see what being a member of Badlion's Premium is all about!")).bT("popup-menu-label")}),
               ((Ab)new Ab().bT("popup-menu-footer"))
                  .d(new zu[]{((AO)new AO(LC.b("Close")).bT("popup-menu-btn")).f(this::close), ((AO)((AO)new AO(LC.b("Purchase")).f(() -> {
                     try {
                        db.minecraft.dI(XR.a("https://store.badlion.net/category/premium", "premium-sales", "minecraft-client", var1));
                     } catch (URISyntaxException var3) {
                        LOGGER.error(var3);
                        db.minecraft.dI("https://store.badlion.net/category/premium");
                     }

                     this.close();
                  })).bT("popup-confirm")).bT("popup-menu-btn")})
            }
         );
      this.p(var2);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
