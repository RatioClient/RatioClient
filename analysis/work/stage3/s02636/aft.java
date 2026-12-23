package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.atomic.AtomicReference;
import org.apache.commons.lang3.RandomStringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

class aft {
   private static final String bbA = "https://assets.badlion.net/mods/nickhider-words.json";
   private static final Logger LOGGER = LogManager.getLogger(aft.class);
   private final AtomicReference<List<String>> bbB;
   private final String bbC = RandomStringUtils.random(6, true, true);
   private boolean initialized;

   aft() {
      this.bbB = new AtomicReference<>();
      this.bbB.set(new ArrayList<>());
      this.initialized = false;
   }

   void init() {
      if (!this.initialized) {
         this.initialized = true;
         net.badlion.clientcommon.util.t.c("https://assets.badlion.net/mods/nickhider-words.json", new afu(this));
      }
   }

   private void axu() {
      db.jp.l(new afw(this));
   }

   String a(afn var1, String var2) {
      int var3 = var2.hashCode() + this.bbC.hashCode();
      if (var3 < 0) {
         var3 = -var3;
      }

      List var4 = this.bbB.get();
      String var5 = "error";
      int var6 = var4.size();
      if (var6 > 0) {
         var5 = (String)var4.get(var3 % var6);
      }

      return var1.prefix + var5 + var1.suffix + (var1.prefix.equalsIgnoreCase("Player-") ? "" : "*");
   }
}
