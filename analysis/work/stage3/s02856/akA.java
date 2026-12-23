package net.badlion.a;
import mc.*;

public enum akA {
   HEALER(Vl.POTION, "Healer"),
   ARCHER(Vl.BOW, "Archer"),
   TANK(Vl.LEATHER_CHESTPLATE, "Tank"),
   MAGE(Vl.BLAZE_ROD, "Mage"),
   BERSERKER(Vl.IRON_SWORD, "Berserk");

   private final char firstLetter = this.name().charAt(0);
   private final Vg item;
   private final String chatDisplayName;

   private akA(Vl var3, String var4) {
      this.item = db.minecraft.UW().b(var3);
      this.chatDisplayName = var4;
   }

   public static akA fromFirstLetter(char var0) {
      for (akA var4 : values()) {
         if (var4.firstLetter == var0) {
            return var4;
         }
      }

      return null;
   }

   public static akA fromDisplayName(String var0) {
      for (akA var4 : values()) {
         if (var4.chatDisplayName.equals(var0)) {
            return var4;
         }
      }

      return null;
   }

   public Vg getItem() {
      return this.item;
   }

   public char getFirstLetter() {
      return this.chatDisplayName.charAt(0);
   }

   @Override
   public String toString() {
      return asA.kg(this.name());
   }
}
