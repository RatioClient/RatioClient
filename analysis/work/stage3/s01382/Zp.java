package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Zp extends YN<Zp, gm> {
   private final gm aSB;
   @Nullable
   private final net.badlion.clientcommon.util.cx<gm> Pk;
   private MutableBoolean aSn;

   public Zp(String var1, @NotNull gm var2) {
      this(var1, var2, null);
   }

   public Zp(String var1, @NotNull gm var2, @Nullable net.badlion.clientcommon.util.cx<gm> var3) {
      super(var1);
      this.aSB = var2;
      this.Pk = var3;
   }

   public Zp(String var1, String var2, @NotNull gm var3, @Nullable net.badlion.clientcommon.util.cx<gm> var4) {
      super(var1, var2);
      this.aSB = var3;
      this.Pk = var4;
   }

   public Zp(String var1, String var2, @NotNull gm var3) {
      this(var1, var2, var3, null);
   }

   @Override
   public zu<FH> a(YR var1, Yq var2, float var3) {
      return var1.a(this, var2, var3);
   }

   public gm aoU() {
      return this.aSB;
   }

   @Nullable
   public net.badlion.clientcommon.util.cx<gm> aoI() {
      return this.Pk;
   }

   public Zp Q(MutableBoolean var1) {
      this.aSn = var1;
      return this;
   }

   public MutableBoolean aoC() {
      return this.aSn;
   }
}
