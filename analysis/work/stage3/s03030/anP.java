package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.List;

public enum anP {
   WARNING_FLARE("§aWarning Flare", 0.0, 0.0, "warning_flare", "§4+10♨ Vitality", "§r+10❂ True Defence"),
   ALERT_FLARE("§9Alert Flare", 0.0, 0.5, "alert_flare", "§4+20♨ Vitality", "§r+20❂ True Defence", "§c+10⫽ Ferocity"),
   SOS_FLARE("§5SOS Flare", 0.0, 1.25, "sos_flare", "§4+30♨ Vitality", "§r+25❂ True Defence", "§c+10⫽ Ferocity", "§e+5⚔ Bonus Attack Speed"),
   RADIANT("§aRadiant", 0.01, 0.0, "radiant"),
   MANA_FLUX("§9Mana Flux", 0.02, 0.5, "manaflux", "§4+10 ❁"),
   OVERFLUX("§5Overflux", 0.025, 1.0, "overflux", "§4+25 ❁", "§2+5% Healing"),
   PLASMAFLUX("§d§lPlasmaflux", 0.03, 1.25, "plasmaflux", "§4+35 ❁", "§2+7.5% Healing");

   private static final int RADIUS_SQUARED = 324;
   private static final int RADIUS_SQUARED_PLASMAFLUX = 400;
   private static final int RADIUS_SQ_FLARE = 1600;
   private final String display;
   private final double healthRegen;
   private final double manaRegen;
   private final WJ resourceLocation;
   private final List<String> displayLines;

   private anP(String var3, double var4, double var6, String var8, String... var9) {
      this.display = var3;
      this.healthRegen = var4;
      this.manaRegen = var6;
      this.displayLines = Arrays.asList(var9);
      this.resourceLocation = db.jd.n("skyblockaddons", "powerorbs/" + var8 + ".png");
   }

   public boolean isInRadius(double var1) {
      if (this == PLASMAFLUX) {
         return var1 <= 400.0;
      } else {
         return this.isFlare() ? var1 <= 1600.0 : var1 <= 324.0;
      }
   }

   public boolean isFlare() {
      return this == WARNING_FLARE || this == ALERT_FLARE || this == SOS_FLARE;
   }

   public static anP getByDisplayname(String var0) {
      for (anP var4 : values()) {
         if (var0.startsWith(var4.display)) {
            return var4;
         }
      }

      return null;
   }

   public double getManaRegen() {
      return this.manaRegen;
   }

   public double getHealthRegen() {
      return this.healthRegen;
   }

   public WJ getResourceLocation() {
      return this.resourceLocation;
   }

   public List<String> getDisplayLines() {
      return this.displayLines;
   }
}
