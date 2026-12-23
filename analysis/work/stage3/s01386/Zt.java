package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Zt extends YN<Zt, gm> {
   private final WD aSD;
   @Nullable
   private final net.badlion.clientcommon.util.cx<Integer> Pk;

   public Zt(String var1, @NotNull WD var2, @Nullable net.badlion.clientcommon.util.cx<Integer> var3) {
      super(var1);
      this.aSD = var2;
      this.Pk = var3;
   }

   @Override
   public zu<FH> a(YR var1, Yq var2, float var3) {
      return var1.a(this, var2, var3);
   }

   public WD aoX() {
      return this.aSD;
   }

   @Nullable
   public net.badlion.clientcommon.util.cx<Integer> aoI() {
      return this.Pk;
   }
}
