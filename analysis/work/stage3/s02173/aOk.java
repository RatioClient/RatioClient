package net.badlion.a;
import mc.*;

@aNJ
public enum aOk {
   WATER_DROP(0, 1, true),
   WATER_BUBBLE(0, 2, true),
   SPELL_MOB(4, 8, false),
   END_ROD(0, 11, false),
   EXPLODE(0, 0, false),
   SMOKE(0, 0, false),
   SNOW_PUFF(3, 11, true),
   FLAME(0, 3, true),
   CLOUD(0, 0, false),
   NOTE(0, 4, false),
   HEART(0, 5, true),
   VILLAGER_ANGRY(1, 5, true),
   VILLAGER_HAPPY(2, 5, true),
   CRIT(1, 4, false),
   CRIT_ENCHANT(2, 4, false),
   ENCHANT_GLYPHS(0, 14, false),
   POPCORN(0, 0, false),
   SALT(0, 0, false),
   CLOAK(0, 0, true);

   private final int textureIndexX;
   private final int textureIndexY;
   private final boolean colored;

   private aOk(int var3, int var4, boolean var5) {
      this.textureIndexX = var3;
      this.textureIndexY = var4;
      this.colored = var5;
   }

   public boolean shouldCycle() {
      return this == SPELL_MOB || this == SMOKE || this == CLOUD || this == END_ROD || this == SNOW_PUFF || this == WATER_DROP || this == ENCHANT_GLYPHS;
   }

   public int getTextureIndexX() {
      return this.textureIndexX;
   }

   public int getTextureIndexY() {
      return this.textureIndexY;
   }

   public boolean isColored() {
      return this.colored;
   }
}
