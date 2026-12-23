package net.badlion.a;
import mc.*;

public enum tx {
   ENVIRONMENT(LC.cW("Environment")),
   VISUAL(LC.cW("Visual")),
   PLAYER(LC.cW("Player"));

   private final String niceName;

   private tx(String var3) {
      this.niceName = var3;
   }

   @Override
   public String toString() {
      return LC.translate(this.niceName);
   }
}
