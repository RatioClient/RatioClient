package net.badlion.a;
import mc.*;

public enum wF implements Df {
   NONE(LC.cW("Overview"), gP.yx, gP.yH),
   GENERAL(LC.cW("General"), gP.yy, gP.yI),
   GRAPHICS(LC.cW("Graphics"), gP.yz, gP.yJ),
   BETTER_FRAMES(LC.cW("Betterframes"), gP.yA, gP.yK),
   CONTROLS(LC.cW("Controls"), gP.yG, gP.yQ),
   MENUS(LC.cW("Menus"), gP.yD, gP.yN),
   COSMETICS(LC.cW("Cosmetics"), gP.yE, gP.yO),
   EMOTES(LC.cW("Emotes"), gP.yF, gP.yP),
   FRIENDS(LC.cW("Social"), gP.yB, gP.yL);

   private final String name;
   private final gN texture;
   private final gN liteTexture;

   private wF(String var3, gN var4, gN var5) {
      this.name = var3;
      this.texture = var4;
      this.liteTexture = var5;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   @Override
   public String getTexture() {
      return this.texture.nz();
   }

   public String getLiteTexture() {
      return this.liteTexture.nz();
   }

   public static wF[] settings() {
      return db.eX() ? values() : new wF[]{NONE, GENERAL, GRAPHICS, BETTER_FRAMES, FRIENDS, MENUS, COSMETICS, EMOTES};
   }
}
