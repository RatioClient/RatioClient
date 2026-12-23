package net.badlion.a;
import mc.*;

public class aed {
   protected aee aYi;
   protected aee aYj;
   protected aee aYk;
   protected aee aYl;
   protected aed aYm;
   protected aed aYn;
   protected aed aYo;
   protected aed aYp;
   protected boolean removed;
   protected boolean aYq;

   public aed(aee var1, aee var2, aee var3, aee var4) {
      this.aYi = var1;
      this.aYj = var2;
      this.aYk = var3;
      this.aYl = var4;
   }

   public boolean d(aed var1) {
      return var1 != null && !var1.removed && !var1.aYq
         ? this.a(var1.aYk, var1.aYj, this.aYk, this.aYj) && this.a(var1.aYl, var1.aYi, this.aYl, this.aYi)
         : false;
   }

   public boolean e(aed var1) {
      return var1 != null && !var1.removed && !var1.aYq
         ? this.a(var1.aYk, var1.aYl, this.aYk, this.aYl) && this.a(var1.aYj, var1.aYi, this.aYj, this.aYi)
         : false;
   }

   private boolean a(aee var1, aee var2, aee var3, aee var4) {
      return var1.aYr == var2.aYr
         && var1.aYr == var3.aYr
         && var1.aYr == var4.aYr
         && var1.g == var2.g
         && var1.g == var3.g
         && var1.g == var4.g
         && var1.b == var2.b
         && var1.b == var3.b
         && var1.b == var4.b
         && var1.aYt == var2.aYt
         && var1.aYt == var3.aYt
         && var1.aYt == var4.aYt;
   }
}
