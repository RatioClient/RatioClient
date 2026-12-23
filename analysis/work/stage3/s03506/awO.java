package net.badlion.a;
import mc.*;

import java.util.Locale;

public class awO {
   public Vg itemStack;
   public int clg;
   public int total;
   public int clh;

   public awO(Vg var1) {
      this(var1, 0, 0);
   }

   public awO(Vg var1, int var2, int var3) {
      this.itemStack = var1;
      this.clg = var2;
      this.total = var3;
   }

   public String bkO() {
      return this.itemStack.kC().h(this.itemStack);
   }

   public String bkP() {
      int var1 = this.clg < this.total ? 99 : 97;
      return String.format(Locale.ROOT, "§%c%s§r/%s", Character.valueOf((char)var1), c(this.itemStack, this.clg), c(this.itemStack, this.total));
   }

   public String Z(String var1, String var2) {
      int var3 = this.total - (this.clh + this.clg);
      return this.clh != -1 && var3 > 0 ? String.format(Locale.ROOT, "§c%s: %s", var2, c(this.itemStack, var3)) : String.format(Locale.ROOT, "§a%s", var1);
   }

   private static String c(Vg var0, int var1) {
      int var2 = var0.getMaxStackSize();
      return String.format(Locale.ROOT, "%d", var1);
   }
}
