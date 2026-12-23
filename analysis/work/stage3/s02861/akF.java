package net.badlion.a;
import mc.*;

public enum akF {
   D(0, gP.yd),
   C(100, gP.ye),
   B(160, gP.yf),
   A(230, gP.yg),
   S(270, gP.yh),
   S_PLUS(300, gP.yi);

   private final int scoreRequired;
   private final gN texture;

   private akF(int var3, gN var4) {
      this.scoreRequired = var3;
      this.texture = var4;
   }

   public int getScoreRequired() {
      return this.scoreRequired;
   }

   public gN getTexture() {
      return this.texture;
   }
}
