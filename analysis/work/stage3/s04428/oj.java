package net.badlion.a;
import mc.*;

public enum oj {
   SHOW_ALL(LC.cW("Show All")),
   CLEAN_ONLY(LC.cW("Clean Only")),
   ENCH_ONLY(LC.cW("Enchanted Only")),
   ENCH_HPB_ONLY(LC.cW("Ench/HPB Only")),
   ONE_ENCHANTMENT(LC.cW("One Enchantment Only"));

   private final String name;

   private oj(String var3) {
      this.name = var3;
   }

   public String getName() {
      return this.name;
   }
}
