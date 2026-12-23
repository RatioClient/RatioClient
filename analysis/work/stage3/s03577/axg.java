package net.badlion.a;
import mc.*;

@aBN
public enum axg {
   SET_SEED(LC.cW("Set Seed"), "SS"),
   RANDOM_SEED(LC.cW("Random Seed"), "RS");

   private final String name;
   private final String shortName;

   private axg(String var3, String var4) {
      this.name = var3;
      this.shortName = var4;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public String getShortName() {
      return this.shortName;
   }
}
