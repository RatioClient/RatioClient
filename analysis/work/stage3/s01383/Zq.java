package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Zq extends Zl {
   private At.a aSx;

   public Zq(@NotNull String var1, @Nullable String var2, @Nullable Iq.a var3, float var4, float var5, float var6, float var7) {
      super(var1, var2, var3, var4, var5, var6, var7);
   }

   public Zq(String var1, @Nullable Iq.a var2, float var3, float var4, float var5, float var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   public Zq(String var1, MutableFloat var2, float var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
   }

   public Zq(String var1, MutableDouble var2, float var3, float var4) {
      super(var1, var2, var3, var4);
   }

   public Zq(String var1, MutableDouble var2, float var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
   }

   public Zq(String var1, String var2, MutableDouble var3, float var4, float var5, float var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   public Zq r(At.a var1) {
      this.aSx = var1;
      return this;
   }

   @Override
   public At.a aoQ() {
      return this.aSx;
   }
}
