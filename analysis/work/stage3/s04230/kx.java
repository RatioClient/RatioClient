package net.badlion.a;
import mc.*;

import java.net.URISyntaxException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class kx extends kj {
   private static final Logger LOGGER = LogManager.getLogger(kx.class);
   @aBV
   public static final String CQ = LC.b("Spray Menu");

   public kx() {
      super(aNH.SPRAY);
   }

   @Override
   public boolean aG(String var1) {
      return aFL.X(Integer.parseInt(var1));
   }

   @Override
   public String aH(String var1) {
      ed var2 = db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
      aFJ var3 = var2.Z(var1);
      return var3 != null ? var3.hs(false) : null;
   }

   @Override
   public void aI(String var1) {
      ed var2 = db.getInstance().getWrapper().getActiveModProfile().getSpraySettings();
      aFJ var3 = var2.Z(var1);
      if (var3 != null) {
         var3.getKey();
      }
   }

   @Override
   public String qz() {
      try {
         return XR.a("https://store.badlion.net/category/spray/badlion", "store", "minecraft", "sprays");
      } catch (URISyntaxException var2) {
         LOGGER.error(var2);
         return "https://store.badlion.net/category/spray/badlion";
      }
   }
}
