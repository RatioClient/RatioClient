package net.badlion.a;
import mc.*;

public enum oi {
   ALL(LC.cW("All Items")),
   ANY_DUNGEON(LC.cW("Any Dungeon")),
   STAR_1("§6✪§7✪✪✪✪"),
   STAR_2("§6✪✪§7✪✪✪"),
   STAR_3("§6✪✪✪§7✪✪"),
   STAR_4("§6✪✪✪✪§7✪"),
   STAR_5("§6✪✪✪✪✪"),
   MASTER_STAR_1("§c✪§6✪✪✪✪"),
   MASTER_STAR_2("§c✪✪§6✪✪✪"),
   MASTER_STAR_3("§c✪✪✪§6✪✪"),
   MASTER_STAR_4("§c✪✪✪✪§6✪"),
   MASTER_STAR_5("§c✪✪✪✪✪");

   private final String name;

   private oi(String var3) {
      this.name = var3;
   }

   public String getName() {
      return LC.translate(this.name);
   }
}
