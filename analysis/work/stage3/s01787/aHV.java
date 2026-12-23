package net.badlion.a;
import mc.*;

public enum aHV {
   NONE(LC.cW("None")),
   FRIENDS(LC.cW("Friends")),
   EVERYONE(LC.cW("Everyone"));

   private final String translation;

   private aHV(String var3) {
      this.translation = var3;
   }

   public String getTranslation() {
      return LC.translate(this.translation);
   }
}
