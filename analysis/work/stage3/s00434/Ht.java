package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Ht extends HA {
   private static final Logger LOGGER = LogManager.getLogger(Ht.class);

   public Ht(uT var1, String var2) {
      super(var1);
      BufferedImage var3 = null;

      try {
         var3 = net.badlion.clientcommon.hooks.o.readBufferedImage(net.badlion.clientcommon.util.x.getResourceAsStream("pack.png"));
      } catch (Throwable var5) {
         LOGGER.error("Failed to get pack.png", var5);
      }

      this.bT("resource-pack-menu-column-resource-pack-container")
         .d(
            new zu[]{
               new Ae(var3).by(true).bT("resource-pack-menu-column-resource-pack-image"),
               new zt()
                  .bT("resource-pack-menu-column-resource-pack-info")
                  .d(
                     new zu[]{
                        ((Ah)new Ah("Default Pack").bT("resource-pack-menu-column-resource-pack-title")).bT(var2),
                        ((Ah)new Ah(
                                 db.getInstance().fr().is1_16AndUp() ? LC.b("The default look and feel of Minecraft") : LC.b("The default look of Minecraft")
                              )
                              .bT("resource-pack-menu-column-resource-pack-description"))
                           .bT(var2)
                     }
                  )
            }
         );
   }
}
