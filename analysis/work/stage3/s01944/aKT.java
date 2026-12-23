package net.badlion.a;
import mc.*;

public enum aKT {
   ITEM("item"),
   ENCHANTMENT("enchantment"),
   ARMOR("armor"),
   ELYTRA("elytra");

   private final String key;

   private aKT(String var3) {
      this.key = var3;
   }

   @Override
   public String toString() {
      return this.key;
   }
}
