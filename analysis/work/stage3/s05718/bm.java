package net.badlion.clientcommon.util;
import mc.*;

import com.google.gson.JsonObject;
import java.util.HashSet;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.UUID;
import net.badlion.a.Yq;
import net.badlion.a.Yt;
import net.badlion.a.aBN;
import net.badlion.a.aDp;
import net.badlion.a.axR;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

@aBN
public class bm {
   private static final Logger LOGGER = LogManager.getLogger(bm.class);
   private final Set<Yq> supportedMods = new HashSet<>();

   public void v(JsonObject var1) {
      if (var1.has("clicksPerSecondLimitRight") || var1.has("clicksPerSecondLimit")) {
         db.jE.kE(var1.toString());
      }

      if (var1.has("modsDisallowed")) {
         db.getInstance().getModProfileManager().fd(var1.get("modsDisallowed").getAsJsonObject().toString());
      }

      if (var1.has("type") && var1.has("payload")) {
         String var8 = var1.get("type").getAsString();
         if ("notification".equals(var8)) {
            JsonObject var9 = var1.get("payload").getAsJsonObject();
            if (var9.has("type") && "modapi".equals(var9.get("type").getAsString())) {
               db.getInstance().fJ().g(var9);
            }
         }

         if ("cosmetics".equals(var8)) {
            JsonObject var10 = var1.get("payload").getAsJsonObject();
            db.getInstance().eY().a((aDp)db.iR.fromJson(var10, aDp.class));
         }
      } else if (var1.has("mod") && var1.has("payload")) {
         String var2 = var1.get("mod").getAsString();
         JsonObject var3 = var1.get("payload").getAsJsonObject();
         if (var2 == null || var3 == null) {
            return;
         }

         Yq var4 = null;

         for (Yq var6 : this.supportedMods) {
            String var7 = var6.getName().toLowerCase(Locale.ROOT).replaceAll(" ", "");
            if (var7.equalsIgnoreCase(var2) || var7.startsWith(var2.toLowerCase(Locale.ROOT))) {
               var4 = var6;
               break;
            }
         }

         if (var4 == null) {
            return;
         }

         ((Yt)var4).h(var3);
      }
   }

   public void anD() {
      for (Yq var2 : this.supportedMods) {
         ((Yt)var2).anD();
      }

      db.getInstance().eY().bsL();
   }

   public void t(Yq var1) {
      this.supportedMods.add(var1);
   }

   @aBN
   public static class a {
      private String world;
      private double x;
      private double y;
      private double z;

      public a(String var1, double var2, double var4, double var6) {
         this.world = var1;
         this.x = var2;
         this.y = var4;
         this.z = var6;
      }

      public String bCd() {
         return this.world;
      }

      public double getX() {
         return this.x;
      }

      public double getY() {
         return this.y;
      }

      public double lg() {
         return this.z;
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (var1 != null && this.getClass() == var1.getClass()) {
            bm.a var2 = (bm.a)var1;
            return this.world.equals(var2.bCd()) && this.getX() == var2.getX() && this.getY() == var2.getY() && this.lg() == var2.lg();
         } else {
            return false;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.world, this.x, this.y, this.z);
      }
   }

   @aBN
   public static class b {
      private final UUID uuid;
      private final int color;
      private final double x;
      private final double y;
      private final double z;

      public b(UUID var1, int var2, double var3, double var5, double var7) {
         this.uuid = var1;
         this.color = var2;
         this.x = var3;
         this.y = var5;
         this.z = var7;
      }

      public UUID getUuid() {
         return this.uuid;
      }

      public int getColor() {
         return this.color;
      }

      public double getX() {
         return this.x;
      }

      public double getY() {
         return this.y;
      }

      public double lg() {
         return this.z;
      }
   }

   @aBN
   public static class c {
      private long id;
      private bm.a location;
      private String name;
      private boolean allowToAdd;
      private boolean sentBefore;
      private transient axR blcWaypoint;

      public c(long var1, bm.a var3, String var4, boolean var5, boolean var6) {
         this.id = var1;
         this.location = var3;
         this.name = var4;
         this.allowToAdd = var5;
         this.sentBefore = var6;
      }

      public axR bCe() {
         if (this.blcWaypoint == null) {
            axR var1 = new axR();
            var1.B(this.location.getX());
            var1.C(this.location.getY());
            var1.D(this.location.lg());
            var1.setName(this.name);
            this.blcWaypoint = var1;
         }

         return this.blcWaypoint;
      }

      public long getId() {
         return this.id;
      }

      public bm.a bCf() {
         return this.location;
      }

      public String getName() {
         return this.name;
      }

      public boolean bCg() {
         return this.allowToAdd;
      }

      public boolean bCh() {
         return this.sentBefore;
      }
   }
}
