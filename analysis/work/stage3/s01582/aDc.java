package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.Map;

public class aDc {
   private static final Map<aNG, String> cuv = new EnumMap<>(aNG.class);

   public static String i(aNG var0) {
      return LC.translate(cuv.get(var0));
   }

   static {
      cuv.put(aNG.PREMIUM, LC.cW("Premium"));
      cuv.put(aNG.OTHER, LC.cW("All Cosmetics"));
      cuv.put(aNG.CLOAKS, LC.cW("Cloaks"));
      cuv.put(aNG.ACCESSORY, LC.cW("Accessories"));
      cuv.put(aNG.BOOTS, LC.cW("Boots"));
      cuv.put(aNG.BANDANAS, LC.cW("Bandanas"));
      cuv.put(aNG.SHIELDS, LC.cW("Shields"));
      cuv.put(aNG.WINGS, LC.cW("Wings"));
      cuv.put(aNG.SPRAYS, LC.cW("Sprays"));
      cuv.put(aNG.WEAPONS, LC.cW("Weapons"));
      cuv.put(aNG.PETS, LC.cW("Companions"));
      cuv.put(aNG.AURA, LC.cW("Auras"));
      cuv.put(aNG.NAMETAG_ICONS, LC.cW("Icons"));
   }
}
