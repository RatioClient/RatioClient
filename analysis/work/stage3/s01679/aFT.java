package net.badlion.a;
import mc.*;

public enum aFT {
   ADVENTURE(LC.cW("Adventure")),
   ITEM(LC.cW("Items")),
   BLOCK(LC.cW("Blocks")),
   WORLD(LC.cW("World Generation")),
   MOBS(LC.cW("Mobs")),
   GAMEMODE(LC.cW("Gamemode/Minigame")),
   COMBAT(LC.cW("Combat")),
   QOL(LC.cW("Quality Of Life")),
   MECHANIC(LC.cW("Mechanic")),
   OTHER(LC.cW("Other"));

   private final String niceName;

   private aFT(String var3) {
      this.niceName = var3;
   }

   public String getNiceName() {
      return LC.translate(this.niceName);
   }
}
