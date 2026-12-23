package net.badlion.a;
import mc.*;

import java.util.Locale;

@aBN
public class pH implements aBM {
   private String id;
   private String ipv4;
   private int port;
   private String region;
   private String hostname;
   private pH.a minecraftPlayers;
   private pH.b minecraftVersion;
   private String fixedName = null;

   public String vf() {
      return this.ipv4 + ":" + this.port;
   }

   @Override
   public String getName() {
      if (this.fixedName != null) {
         return this.fixedName;
      } else {
         String[] var1 = this.hostname.split(".badlion.host");
         if (var1.length >= 1) {
            this.fixedName = var1[0] + " - " + this.minecraftVersion.type.toUpperCase(Locale.ROOT);
         } else {
            this.fixedName = this.hostname + " - " + this.minecraftVersion.type.toUpperCase(Locale.ROOT);
         }

         return this.fixedName;
      }
   }

   public String kP() {
      return this.minecraftVersion.type;
   }

   public String getRegion() {
      return this.region;
   }

   public String getVersion() {
      return this.minecraftVersion.version;
   }

   @Override
   public int vg() {
      return this.minecraftPlayers.Ks;
   }

   private class a {
      private int max;
      private int Ks;
   }

   private class b {
      private String type;
      private String version;
   }
}
