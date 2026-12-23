package net.badlion.a;
import mc.*;

public class amg {
   public static final amg bxj = new amg(false, false, amu.NONE, false);
   @aBP
   private final boolean aote;
   @aBP
   private final boolean etherwarp;
   @aBP
   private final amu pickaxeTier;
   @aBP
   private final boolean pearls;

   public amg(boolean var1, boolean var2, boolean var3) {
      this(var1, var2, amu.NONE, var3);
   }

   public amg(boolean var1, boolean var2, amu var3, boolean var4) {
      this.aote = var1;
      this.etherwarp = var2;
      this.pickaxeTier = var3;
      this.pearls = var4;
   }

   public static amg a(amg var0, amg var1) {
      if (var0.pearls != var1.pearls) {
         return var0.pearls ? var0 : var1;
      } else if (var0.etherwarp != var1.etherwarp) {
         return var0.etherwarp ? var0 : var1;
      } else if (var0.aote != var1.aote) {
         return var0.aote ? var0 : var1;
      } else if (var0.pickaxeTier.ordinal() != var1.pickaxeTier.ordinal()) {
         return var0.pickaxeTier.ordinal() > var1.pickaxeTier.ordinal() ? var0 : var1;
      } else {
         return var0;
      }
   }

   public boolean c(amg var1) {
      if (this.pearls && !var1.pearls) {
         return false;
      } else {
         return this.aote && !var1.aote ? false : !this.etherwarp || var1.etherwarp;
      }
   }

   public boolean d(amg var1) {
      if (var1.pearls && !this.pearls) {
         return false;
      } else if (var1.etherwarp && !this.etherwarp) {
         return false;
      } else if (var1.aote && !this.aote) {
         return false;
      } else {
         return this.pickaxeTier == amu.NONE && var1.pickaxeTier == amu.ANY ? false : var1.pickaxeTier.ordinal() <= this.pickaxeTier.ordinal() + 1;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (!(var1 instanceof amg)) {
         return false;
      } else {
         amg var2 = (amg)var1;
         return var2.etherwarp == this.etherwarp && var2.aote == this.aote && var2.pickaxeTier == this.pickaxeTier;
      }
   }

   public amu aML() {
      return this.pickaxeTier;
   }

   public amg b(amu var1) {
      return new amg(this.aote, this.etherwarp, var1, this.pearls);
   }

   public amg fw(boolean var1) {
      return new amg(this.aote, var1, this.pickaxeTier, this.pearls);
   }

   public amg fx(boolean var1) {
      return new amg(var1, this.etherwarp, this.pickaxeTier, this.pearls);
   }

   public amg fy(boolean var1) {
      return new amg(this.aote, this.etherwarp, this.pickaxeTier, var1);
   }

   public boolean aMR() {
      return this.etherwarp;
   }

   public boolean aMS() {
      return this.aote;
   }

   public boolean aMT() {
      return this.pearls;
   }
}
