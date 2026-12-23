package net.badlion.a;
import mc.*;

import java.net.URISyntaxException;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class kv extends kj {
   private static final Logger LOGGER = LogManager.getLogger(kv.class);
   @aBV
   public static final String CO = LC.b("Emote Menu");

   public kv() {
      super(aNH.EMOTE);
   }

   @Override
   public boolean aG(String var1) {
      return ej.V(var1);
   }

   @Override
   public String aH(String var1) {
      dI var2 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
      net.badlion.clientcommon.emotes.emotes.a var3 = var2.U(var1);
      return var3 == null ? "" : var3.ks();
   }

   @Override
   public void aI(String var1) {
      dI var2 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings();
      net.badlion.clientcommon.emotes.emotes.a var3 = var2.U(var1);
      if (var3 != null) {
         var3.jI();
      }
   }

   @Override
   public String qz() {
      try {
         return XR.a("https://store.badlion.net/category/emote/badlion", "store", "minecraft", "emotes");
      } catch (URISyntaxException var2) {
         LOGGER.error(var2);
         return "https://store.badlion.net/category/emote/badlion";
      }
   }

   @Override
   protected void open() {
      super.open();
      db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Emotes").d("wheelMenu", false).Qr());
   }
}
