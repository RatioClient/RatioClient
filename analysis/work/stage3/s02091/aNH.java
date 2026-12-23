package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;

@aNJ
public enum aNH {
   CAPE(aNG.CLOAKS, "cloak"),
   WINGS(aNG.WINGS, "wing"),
   SHIELD(aNG.SHIELDS, "shield"),
   INSIDER_NAMETAG_ICON(aNG.NAMETAG_ICONS, "insider_nametag"),
   INSIDER_NAMETAG_MESSAGE(aNG.OTHER),
   HAT(aNG.ACCESSORY, "hat"),
   EARS(aNG.ACCESSORY, "ears"),
   NOSE(aNG.ACCESSORY, "nose"),
   MOUTH(aNG.ACCESSORY, "mouth"),
   EYES(aNG.ACCESSORY, "eyes"),
   NECK(aNG.ACCESSORY, "neck"),
   TAIL(aNG.ACCESSORY, "tail"),
   MASK(aNG.ACCESSORY, "mask"),
   BELT(aNG.ACCESSORY, "belt"),
   BOW(aNG.WEAPONS, "bow"),
   SWORD(aNG.WEAPONS, "sword"),
   PROJECTILE(aNG.WEAPONS, "projectile"),
   BANDANA(aNG.BANDANAS, "bandana"),
   EMOTE(aNG.OTHER),
   SPRAY(aNG.SPRAYS, "spray"),
   HD_SKIN(aNG.OTHER),
   BLC_NAMETAG_ICON(aNG.NAMETAG_ICONS),
   INSIDER_NAMETAG_BORDER(aNG.OTHER),
   SUPPORTER_PASS_ICON(aNG.NAMETAG_ICONS),
   ARM_BAND(aNG.ACCESSORY, "armband"),
   BACK(aNG.ACCESSORY, "back"),
   PET(aNG.PETS, "pet"),
   PLAYER_PET(aNG.PETS, "player_pet"),
   AURA(aNG.AURA, "aura"),
   BOOTS(aNG.BOOTS, "boots");

   private final aNG category;
   private final String dirName;

   private aNH(aNG var3) {
      this(var3, null);
   }

   private aNH(aNG var3, String var4) {
      this.category = var3;
      this.dirName = var4;
   }

   public boolean isHatType() {
      return this.equals(HAT)
         || this.equals(EARS)
         || this.equals(NOSE)
         || this.equals(MOUTH)
         || this.equals(EYES)
         || this.equals(NECK)
         || this.equals(BANDANA)
         || this.equals(TAIL)
         || this.equals(MASK)
         || this.equals(BELT);
   }

   public boolean isItemType() {
      return this.equals(SWORD) || this.equals(BOW) || this.equals(SHIELD);
   }

   public static aNH byDirName(String var0) {
      ArrayList var1 = new ArrayList<>(Arrays.asList(values()));
      Collections.sort(var1, new aNI());

      for (aNH var3 : var1) {
         if (var3.getDirName() != null && var0.startsWith(var3.getDirName())) {
            return var3;
         }
      }

      return CAPE;
   }

   public aNG getCategory() {
      return this.category;
   }

   public String getDirName() {
      return this.dirName;
   }
}
