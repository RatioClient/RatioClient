package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.List;
import java.util.concurrent.Callable;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class ayZ {
   private static final Logger LOGGER = LogManager.getLogger(ayZ.class);
   private final String source;
   private final String eventName;
   private final List<Pair<String, String>> cow = new ArrayList<>();

   public ayZ(String var1, String var2) {
      this.source = var1;
      this.eventName = var2;
   }

   public static boolean bnf() {
      return aKC.bEz();
   }

   public ayZ j(String var1, Object var2) {
      this.cow.add(Pair.of(var1, String.valueOf(var2)));
      return this;
   }

   public void execute() {
      if (bnf()) {
         JsonObject var1 = new JsonObject();
         var1.addProperty("source", this.source);
         var1.addProperty("event", this.eventName);
         var1.addProperty("voiceModEnabled", net.badlion.a.aza.bnA().isEnabled());
         var1.addProperty("publicProximityEnabled", net.badlion.a.aza.bnA().bnw().isTrue());
         net.badlion.a.aza.bnx().a(this);

         for (Pair var3 : this.cow) {
            var1.addProperty((String)var3.getA(), (String)var3.getB());
         }

         LOGGER.info("Voice LOG:\n" + db.iQ.toJson(var1));
      }
   }

   @Nullable
   public <R> R d(Callable<R> var1) {
      try {
         Object var2 = var1.call();
         this.j("methodResult", var2);
         this.execute();
         return (R)var2;
      } catch (Exception var3) {
         this.j("methodError", var3.getMessage());
         this.execute();
         LOGGER.throwing(var3);
         return null;
      }
   }

   public boolean N(Runnable var1) {
      try {
         var1.run();
         this.execute();
         return true;
      } catch (Exception var3) {
         this.j("methodError", var3.getMessage());
         this.execute();
         LOGGER.throwing(var3);
         return false;
      }
   }

   public static String d(net.badlion.a.azc var0) {
      if (var0 == null) {
         return "null";
      } else {
         JsonObject var1 = new JsonObject();
         var1.addProperty("handle", var0.getHandle());
         var1.addProperty("activePeerCount", var0.bnI().size());
         var1.addProperty("roomData", db.iR.toJson(var0.bnH()));
         return db.iR.toJson(var1);
      }
   }

   public static String d(net.badlion.a.azb var0) {
      if (var0 == null) {
         return "null";
      } else {
         JsonObject var1 = new JsonObject();
         var1.addProperty("handle/peerId", var0.getHandle());
         var1.addProperty("mcUuid", String.valueOf(var0.bnD()));
         if (var0.bnE().isPresent()) {
            var1.addProperty("peerData", db.iR.toJson(var0.bnE().get()));
         } else {
            var1.addProperty("peerData", "Not present");
         }

         return db.iR.toJson(var1);
      }
   }
}
