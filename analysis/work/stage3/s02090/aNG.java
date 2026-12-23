package net.badlion.a;
import mc.*;

@aNJ
public enum aNG {
   OTHER("cloak", 0, 0, true),
   PREMIUM("premium", 0, 0, false),
   CLOAKS("cloak", 28, 32, true),
   ACCESSORY("hat", 32, 22, true),
   BOOTS("boots", 40, 40, true),
   BANDANAS("bandana", 40, 18, true),
   SHIELDS("shield", 26, 30, true),
   WINGS("wings", 42, 22, true),
   SPRAYS("spray", 23, 32, true),
   WEAPONS("weapon", 29, 34, true),
   PETS("companion", 32, 32, true),
   AURA("aura", 32, 32, false),
   NAMETAG_ICONS("icons", 32, 32, false);

   private final String iconName;
   private final int sizeX;
   private final int sizeY;
   private final boolean store;

   private aNG(String var3, int var4, int var5, boolean var6) {
      this.iconName = var3;
      this.sizeX = var4;
      this.sizeY = var5;
      this.store = var6;
   }

   public String getIconName() {
      return this.iconName;
   }

   public int getSizeX() {
      return this.sizeX;
   }

   public int getSizeY() {
      return this.sizeY;
   }

   public boolean isStore() {
      return this.store;
   }
}
