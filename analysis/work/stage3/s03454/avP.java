package net.badlion.a;
import mc.*;

public enum avP {
   DANDELION(-919294, 37, 0),
   POPPY(-588017, 38, 0),
   BLUE_ORCHID(-14045445, 38, 1),
   ALLIUM(-4692485, 38, 2),
   HOUSTONIA(-855396, 38, 3),
   AZURE_BLUET(-855396),
   RED_TULIP(-588017, 38, 4),
   ORANGE_TULIP(-2198753, 38, 5),
   WHITE_TULIP(-1, 38, 6),
   PINK_TULIP(-1392918, 38, 7),
   OXEYE_DAISY(-2236963, 38, 8),
   CORNFLOWER(-12162325),
   LILY_OF_THE_VALLEY(-1579033),
   WITHER_ROSE(-15068400),
   SUNFLOWER(-924636, 175, 0),
   SYRINGA(-6326108, 175, 1),
   LILAC(-6326108),
   ROSE(-588017, 175, 4),
   ROSE_BUSH(-588017),
   PAEONIA(-1720841, 175, 5),
   PEONY(-1720841);

   private final int flowerColor;
   private final int legacyBlockId;
   private final int legacyBlockMeta;

   private avP() {
      this(-1);
   }

   private avP(int var3) {
      this(var3, -1, -1);
   }

   private avP(int var3, int var4, int var5) {
      this.flowerColor = var3;
      this.legacyBlockId = var4;
      this.legacyBlockMeta = var5;
   }

   public int getFlowerColor() {
      return this.flowerColor;
   }

   public static avP getFlowerByMeta(int var0, int var1) {
      for (avP var5 : values()) {
         if (var0 == var5.legacyBlockId && var1 == var5.legacyBlockMeta) {
            return var5;
         }
      }

      return null;
   }
}
