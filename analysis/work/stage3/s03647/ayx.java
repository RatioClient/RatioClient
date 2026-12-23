package net.badlion.a;
import mc.*;

public enum ayx {
   NORMAL(LC.cW("Normal")),
   ORDERED_LINES(LC.cW("Ordered"));

   private final String prettyName;

   private ayx(String var3) {
      this.prettyName = var3;
   }

   public String prettyName() {
      return LC.translate(this.prettyName);
   }
}
