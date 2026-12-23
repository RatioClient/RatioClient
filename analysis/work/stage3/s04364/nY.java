package net.badlion.a;
import mc.*;

import java.util.Comparator;

public enum nY {
   ALPHABETICAL(LC.cW("Sort by Alphabetical"), gP.vY, new nZ()),
   RARITY(LC.cW("Sort by Rarity"), gP.vx, new oa()),
   ITEM_WORTH(LC.cW("Sort by Item Worth"), gP.vZ, new ob()),
   AVG_AH(LC.cW("Average AH Price"), gP.vZ, new oc()),
   AVG_BIN(LC.cW("Average BIN Price"), gP.vZ, new od()),
   BAZAAR_SELL(LC.cW("Bazaar Sell Price"), gP.vZ, new oe()),
   BAZAAR_BUY(LC.cW("Bazaar Buy Price"), gP.vZ, new of());

   private final String text;
   private final gN texture;
   private final Comparator<aoH> comparator;

   private nY(String var3, gN var4, Comparator<aoH> var5) {
      this.text = var3;
      this.texture = var4;
      this.comparator = var5;
   }

   public String getText() {
      return LC.translate(this.text);
   }

   public gN getTexture() {
      return this.texture;
   }

   public Comparator<aoH> getComparator() {
      return this.comparator;
   }
}
