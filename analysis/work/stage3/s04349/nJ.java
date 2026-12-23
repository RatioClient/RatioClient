package net.badlion.a;
import mc.*;

public enum nJ {
   SCROLL(LC.cW("Scrolling")),
   PAGINATION(LC.cW("Pagination"));

   private final String name;

   private nJ(String var3) {
      this.name = var3;
   }

   public String getName() {
      return LC.translate(this.name);
   }
}
