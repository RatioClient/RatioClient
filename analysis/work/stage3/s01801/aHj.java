package net.badlion.a;
import mc.*;

public enum aHj {
   MODS(LC.cW("Mods"), nc::rb),
   SETTINGS(LC.cW("Settings"), wx::rb),
   PROFILES(LC.cW("Profiles"), qW::rb),
   PREMIUM(LC.cW("Premium"), lV::rb),
   SKYBLOCK_STATS(LC.cW("Stats"), oZ::rb);

   private final String name;
   private final net.badlion.clientcommon.util.co<Class<? extends yM>> menuSupplier;

   private aHj(String var3, net.badlion.clientcommon.util.co<Class<? extends yM>> var4) {
      this.name = var3;
      this.menuSupplier = var4;
   }

   public String getName() {
      return LC.translate(this.name);
   }

   public net.badlion.clientcommon.util.co<Class<? extends yM>> getMenuSupplier() {
      return this.menuSupplier;
   }
}
