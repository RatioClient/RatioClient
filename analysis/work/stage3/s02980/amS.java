package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;

public class amS {
   @NotNull
   private final Vg itemStack;
   private String bze = null;

   public amS(@NotNull Vg var1) {
      this.itemStack = db.minecraft.UW().b(var1.kC());
      this.aOB();
   }

   public amS(@NotNull Vg var1, String var2) {
      this.itemStack = var1.aaL();
      this.bze = var2;
      this.itemStack.aaU();
   }

   @NotNull
   public Vg BB() {
      return this.itemStack;
   }

   public String aOA() {
      if (this.bze == null) {
         WY var1 = WY.AQUA;
         return var1 + "55% (§a40❈" + var1 + ")";
      } else {
         return this.bze;
      }
   }

   public void hS(String var1) {
      this.bze = var1;
   }

   private void aOB() {
      this.itemStack.cR(0);
   }
}
