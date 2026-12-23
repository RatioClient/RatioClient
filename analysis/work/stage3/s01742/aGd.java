package net.badlion.a;
import mc.*;

public enum aGd {
   EVERYONE(LC.cW("Everyone")),
   MUTUAL(LC.cW("Friends of friends")),
   NONE(LC.cW("Nobody"));

   private final String message;

   private aGd(String var3) {
      this.message = var3;
   }

   @Override
   public String toString() {
      return LC.translate(this.message);
   }
}
