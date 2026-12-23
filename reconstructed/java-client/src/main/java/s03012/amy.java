package net.badlion.a;
import mc.*;


import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.util.ArrayList;
import java.util.Calendar;
import java.util.HashSet;
import java.util.List;
import java.util.Set;
import java.util.TimeZone;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.stream.Collectors;
import java.util.stream.Stream;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class amy extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.a.amy.class);
   private final AtomicBoolean bxD = new AtomicBoolean(false);
   private long bxE = 0L;
   private String bxF = null;
   private String bxG = null;
   private Set<String> bxH = new HashSet<>();
   private long bxI = asA.baZ();

   public String aNg() {
      return this.bxF;
   }

   public boolean a(net.badlion.a.amy.c var1) {
      return this.bxH.contains(var1.getName());
   }

   @Deprecated
   public String aNh() {
      return this.bxG;
   }

   @aiG
   private void e(fT var1) {
      if (!this.bxD.get()) {
         long var2 = Calendar.getInstance(TimeZone.getTimeZone("UTC")).getTimeInMillis();
         if (var2 - this.bxE >= 30000L) {
            if (this.bxF == null) {
               this.bxD.set(true);
               this.bxE = var2;
               db.jp.l(new net.badlion.a.amy.b(false, null));
            } else {
               if (var2 > this.bxI) {
                  this.bxE = var2;
                  db.jp.l(new net.badlion.a.amy.b(true, null));
               }
            }
         }
      }
   }

   @aBN
   private static class a {
      public boolean success;
      public net.badlion.a.amy.a.aR mayor = new net.badlion.a.amy.a.aR(null);

      @aBN
      private static class aR {
         public String key = "";
         public String name = "";
         public List<net.badlion.a.amy.a.b> perks = new ArrayList<>();
         public net.badlion.a.amy.a.c minister = new net.badlion.a.amy.a.c(null);

         private aR() {
         }

         aR(net.badlion.a.amz var1) {
            this();
         }
      }

      @aBN
      private static class b {
         public String name = "";
         public boolean minister;

         private b(boolean var2) {
         }

         b( boolean v0,  net.badlion.a.amz v1) {
            this(v0);
         }

         b(net.badlion.a.amz var1) {
            this(false);
         }
      }

      @aBN
      private static class c {
         public net.badlion.a.amy.a.b perk = new net.badlion.a.amy.a.b(null);

         private c() {
         }

         c(net.badlion.a.amz var1) {
            this();
         }
      }
   }

   private class b implements Runnable {
      private final boolean bxJ;

      private b(boolean var2) {
         this.bxJ = var2;
      }

      b(boolean var2, amz var3) {
         this(var2);
      }

      @Override
      public void run() {
         HttpURLConnection var1 = null;

         try {
            try {
               var1 = (HttpURLConnection)new URL("https://api.hypixel.net/resources/skyblock/election").openConnection();
               var1.setDoOutput(true);

               net.badlion.a.amy.a var2;
               try (InputStream var3 = var1.getInputStream()) {
                  var2 = (net.badlion.a.amy.a)db.iR.fromJson(new InputStreamReader(var3), net.badlion.a.amy.a.class);
               }

               if (!var2.success) {
                  throw new IllegalStateException("Success is false");
               }

               net.badlion.a.amy.LOGGER.debug("Found skyblock mayor: " + var2.mayor.name + " (" + var2.mayor.key + ")");
               if (this.bxJ) {
                  if (var2.mayor.key.equals(amy.this.bxF)) {
                     return;
                  }

                  amy.this.bxI = asA.baZ();
               }

               amy.this.bxF = var2.mayor.key;
               amy.this.bxG = var2.mayor.name;
               amy.this.bxH = Stream.concat(var2.mayor.perks.stream(), Stream.of(var2.mayor.minister.perk)).map(var0 -> var0.name).collect(Collectors.toSet());
            } catch (Exception var31) {
               net.badlion.a.amy.LOGGER.warn("Failed to fetch skyblock mayor: " + var31.getMessage(), var31);
            }
         } finally {
            amy.this.bxD.set(false);

            try {
               if (var1 != null) {
                  var1.disconnect();
               }
            } catch (Exception var27) {
            }
         }
      }
   }

   public static enum c {
      SLAYER_EXP_BUFF("Slayer XP Buff"),
      FISHING_FESTIVAL("Fishing Festival"),
      EXTRA_EVENT("Extra Event"),
      MYTHOLOGICAL_RITUAL("Mythological Ritual"),
      PET_EXP_BUFF("Pet XP Buff"),
      EZPZ("EZPZ");

      private final String name;

      private c(String var3) {
         this.name = var3;
      }

      public String getName() {
         return this.name;
      }
   }
}
