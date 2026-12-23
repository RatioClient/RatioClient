package net.badlion.a;
import mc.*;

import com.google.common.base.Predicate;

public enum nK {
   REFORGES(gP.wd, LC.cW("Reforges"), new nL()),
   ENCHANTS(gP.wc, LC.cW("Enchants"), new nM()),
   COSMETICS(gP.yk, LC.cW("Cosmetics"), new nN()),
   ACCESSORIES(gP.wa, LC.cW("Accessories"), new nO()),
   ARMOR(gP.vX, LC.cW("Armor"), new nP()),
   WEAPONS(gP.vW, LC.cW("Weapons"), new nQ()),
   PETS(gP.vV, LC.cW("Pets"), new nR()),
   MOBS(gP.wb, LC.cW("Mobs"), new nS());

   private final gN texture;
   private final String name;
   private final Predicate<aoH> predicate;

   private nK(gN var3, String var4, Predicate<aoH> var5) {
      this.texture = var3;
      this.name = var4;
      this.predicate = var5;
   }

   public gN getTexture() {
      return this.texture;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public Predicate<aoH> getPredicate() {
      return this.predicate;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public aoJ getCategory() {
      switch (this) {
         case REFORGES:
            return aoJ.REFORGE;
         case COSMETICS:
            return aoJ.COSMETIC;
         case ACCESSORIES:
            return aoJ.ACCESSORY;
         case WEAPONS:
            return aoJ.WEAPON;
         case PETS:
            return aoJ.PET;
         case ARMOR:
            return aoJ.ARMOR;
         default:
            return null;
      }
   }
}
