package net.badlion.a;
import mc.*;

public enum akz {
   ASPECT_OF_THE_DRAGONS("Aspect of The Dragons", asF.LEGENDARY),
   ENDER_DRAGON_PET("Ender Dragon Pet", asF.LEGENDARY),
   SUPERIOR("Superior", asF.LEGENDARY);

   private final String displayName;
   private final asF itemRarity;

   private akz(String var3, asF var4) {
      this.displayName = var3;
      this.itemRarity = var4;
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public asF getItemRarity() {
      return this.itemRarity;
   }
}
