package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Zo extends Zl {
   private net.badlion.clientcommon.util.cx<MutableBoolean> Ln;

   public Zo(@NotNull String var1, @Nullable String var2, @Nullable Iq.a var3, float var4, float var5, float var6, float var7) {
      super(var1, var2, var3, var4, var5, var6, var7);
   }

   public Zo(String var1, @Nullable Iq.a var2, float var3, float var4, float var5, float var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   public Zo(String var1, MutableFloat var2, float var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
   }

   public Zo(String var1, MutableDouble var2, float var3, float var4) {
      super(var1, var2, var3, var4);
   }

   public Zo(String var1, MutableDouble var2, float var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
   }

   public Zo(String var1, String var2, MutableDouble var3, float var4, float var5, float var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   public Zo(String var1, String var2, MutableFloat var3, float var4, float var5, float var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public zu<FH> a(YR var1, Yq var2, float var3) {
      return var1.a(this, var2, var3);
   }

   public void c(net.badlion.clientcommon.util.cx<MutableBoolean> var1) {
      this.Ln = var1;
   }

   public net.badlion.clientcommon.util.cx<MutableBoolean> Dw() {
      return this.Ln;
   }
}
