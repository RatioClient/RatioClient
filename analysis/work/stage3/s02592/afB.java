package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

public enum afB {
   ARROW(LC.cW("Bow"), null),
   MELEE(LC.cW("Melee"), null),
   ROD(LC.cW("Rod"), null),
   THROWABLE(LC.cW("Projectile"), null),
   PLAYER_KILL(
      LC.cW("Player Kill"), LC.cW("Triggered by a generic kill message from chat \"{player} killed/slain by {your name}.\"\nOverrides the other kill sounds!")
   ),
   BEDWARS_WIN(LC.cW("Bedwars Victory"), LC.cW("Triggered by a Hypixel Bedwars win"));

   private final String displayName;
   private final String description;

   private afB(String var3, String var4) {
      this.displayName = var3;
      this.description = var4;
   }

   public String getDisplayName() {
      return LC.translate(this.displayName);
   }

   @Nullable
   public String getDescription() {
      return this.description == null ? null : LC.translate(this.description);
   }
}
