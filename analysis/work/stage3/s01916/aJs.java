package net.badlion.a;
import mc.*;

public enum aJs {
   SURVIVAL(LC.cW("Survival"), LC.cW("Search for resources, crafting, gain levels, health and hunger")),
   HARDCORE(LC.cW("Hardcore"), LC.cW("Same as survival mode, locked at hardest difficulty, and one life only")),
   CREATIVE(LC.cW("Creative"), LC.cW("Unlimited resources, free flying and destroy blocks instantly"));

   private final String name;
   private final String description;

   private aJs(String var3, String var4) {
      this.name = var3;
      this.description = var4;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public String getDescription() {
      return LC.translate(this.description);
   }
}
