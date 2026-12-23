package net.badlion.a;
import mc.*;

public enum XS {
   CARROT("Carrot", Vl.CARROT),
   POTATO("Potato", Vl.POTATO),
   COCOA_BEANS("Cocoa Beans", Vl.COCOA_BEANS),
   SUGAR_CANE("Sugar Cane", Vl.REEDS),
   PUMPKIN("Pumpkin", UX.PUMPKIN),
   MELON("Melon", Vl.MELON_SLICE),
   CACTUS("Cactus", UX.CACTUS),
   WHEAT("Wheat", Vl.WHEAT),
   MUSHROOM("Mushroom", UX.RED_MUSHROOM),
   NETHER_WART("Nether Wart", Vl.NETHER_WART),
   NONE("", Vl.AIR);

   private final String name;
   private final Vg cropItem;

   private XS(String var3, Vl var4) {
      this.name = var3;
      if (var4 == Vl.COCOA_BEANS && !db.getInstance().fr().is1_14AndUp()) {
         this.cropItem = db.minecraft.UW().a(Vl.DYE, 1, 3);
      } else {
         this.cropItem = db.minecraft.UW().b(var4);
      }
   }

   private XS(String var3, UX var4) {
      this.name = var3;
      this.cropItem = db.minecraft.UW().b(var4);
   }

   public String getName() {
      return this.name;
   }

   public Vg getCropItem() {
      return this.cropItem;
   }

   public static XS getTypeByName(String var0) {
      for (XS var4 : values()) {
         if (var4.getName().equals(var0)) {
            return var4;
         }
      }

      return NONE;
   }
}
