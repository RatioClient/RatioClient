package net.badlion.a;
import mc.*;

public enum alL {
   SPAWN(WY.GREEN, true),
   NORMAL(WY.GRAY, false),
   PUZZLE(WY.DARK_PURPLE, false),
   MINIBOSS(WY.YELLOW, true),
   FAIRY(WY.LIGHT_PURPLE, true),
   BLOOD(WY.RED, true),
   TRAP(WY.GOLD, false),
   UNKNOWN(WY.GRAY, false),
   WITHER(WY.GRAY, false);

   private final boolean is0Secrets;
   private final WY chatColor;

   private alL(WY var3, boolean var4) {
      this.chatColor = var3;
      this.is0Secrets = var4;
   }

   public boolean is0Secrets() {
      return this.is0Secrets;
   }

   public WY getChatColor() {
      return this.chatColor;
   }

   @Override
   public String toString() {
      return asA.kg(this.name());
   }
}
