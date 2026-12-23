package net.badlion.a;
import mc.*;

public enum oY {
   PLAYER(LC.cW("Player"), pf.class),
   OVERALL(LC.cW("Overall"), pe.class),
   SLAYER(LC.cW("Slayer"), pg.class),
   CRIMSON_ISLE(LC.cW("Crimson Isles"), pa.class),
   LOADING("", pc.class),
   NO_STATS_FOUND("", pd.class);

   private final String fancyName;
   private final Class<? extends ph> providerClass;

   private oY(String var3, Class<? extends ph> var4) {
      this.fancyName = var3;
      this.providerClass = var4;
   }

   public Class<? extends ph> getProviderClass() {
      return this.providerClass;
   }

   public String getFancyName() {
      return LC.translate(this.fancyName);
   }
}
