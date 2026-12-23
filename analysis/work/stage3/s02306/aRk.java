package net.badlion.a;
import mc.*;

public enum aRk {
   COMMON("Common"),
   UNCOMMON("Uncommon"),
   RARE("Rare"),
   EPIC("Epic"),
   LEGENDARY("Legendary"),
   MYTHIC("Mythic"),
   DIVINE("Divine"),
   SUPREME("Supreme"),
   SPECIAL("Special"),
   VERY_SPECIAL("Very Special"),
   ULTIMATE("ULTIMATE"),
   UNOBTAINABLE("Unobtainable");

   private final String prettyName;

   private aRk(String var3) {
      this.prettyName = var3;
   }

   public String getPrettyName() {
      return this.prettyName;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public aRk commoner() {
      switch (this) {
         case COMMON:
         case UNCOMMON:
            return COMMON;
         case RARE:
            return UNCOMMON;
         case EPIC:
            return RARE;
         case LEGENDARY:
            return EPIC;
         case MYTHIC:
            return LEGENDARY;
         case DIVINE:
            return MYTHIC;
         case SUPREME:
            return DIVINE;
         case SPECIAL:
            return SUPREME;
         case VERY_SPECIAL:
            return SPECIAL;
         case ULTIMATE:
            return VERY_SPECIAL;
         case UNOBTAINABLE:
            return ULTIMATE;
         default:
            throw new IllegalStateException("Switch should cover all cases!");
      }
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public aRk rarer() {
      switch (this) {
         case COMMON:
            return UNCOMMON;
         case UNCOMMON:
            return RARE;
         case RARE:
            return EPIC;
         case EPIC:
            return LEGENDARY;
         case LEGENDARY:
            return MYTHIC;
         case MYTHIC:
            return DIVINE;
         case DIVINE:
            return SUPREME;
         case SUPREME:
            return SPECIAL;
         case SPECIAL:
            return VERY_SPECIAL;
         case VERY_SPECIAL:
            return ULTIMATE;
         case ULTIMATE:
         case UNOBTAINABLE:
            return UNOBTAINABLE;
         default:
            throw new IllegalStateException("Switch should cover all cases!");
      }
   }
}
