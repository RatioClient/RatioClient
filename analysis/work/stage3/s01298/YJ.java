package net.badlion.a;
import mc.*;

public enum YJ {
   NONE("~~NONE~~"),
   GENERAL(LC.cW("General")),
   COLOR(LC.cW("Color")),
   ADVANCED(LC.cW("Advanced"), true),
   COSMETIC(LC.cW("Cosmetic ")),
   SOUND(LC.cW("Sound")),
   INTEGRATIONS(LC.cW("Integrations"));

   private final String name;
   private final boolean collapsed;

   private YJ(String var3) {
      this(var3, false);
   }

   private YJ(String var3, boolean var4) {
      this.name = var3;
      this.collapsed = var4;
   }

   public String getName() {
      return this == NONE ? this.name : LC.translate(this.name);
   }

   public boolean isCollapsed() {
      return this.collapsed;
   }
}
