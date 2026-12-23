package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Zk extends Zl {
   private aCN color;
   private net.badlion.clientcommon.util.cx<aCN> Pk;
   private boolean aSs = true;

   public Zk(@NotNull String var1, @Nullable String var2, @Nullable Iq.a var3, float var4, float var5, float var6, float var7) {
      super(var1, var2, var3, var4, var5, var6, var7);
   }

   public Zk(String var1, @Nullable Iq.a var2, float var3, float var4, float var5, float var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   public Zk(String var1, MutableFloat var2, float var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
   }

   public Zk(String var1, MutableDouble var2, float var3, float var4) {
      super(var1, var2, var3, var4);
   }

   public Zk(String var1, MutableDouble var2, float var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
   }

   public Zk(String var1, String var2, MutableDouble var3, float var4, float var5, float var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   public Zk(String var1, String var2, MutableFloat var3, float var4, float var5, float var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public zu<FH> a(YR var1, Yq var2, float var3) {
      return var1.a(this, var2, var3);
   }

   public Zk C(aCN var1) {
      this.color = var1;
      return this;
   }

   public Zk eB(boolean var1) {
      this.aSs = var1;
      return this;
   }

   public Zk L(net.badlion.clientcommon.util.cx<aCN> var1) {
      this.Pk = var1;
      return this;
   }

   public aCN getColor() {
      return this.color;
   }

   public boolean aoP() {
      return this.aSs;
   }

   public net.badlion.clientcommon.util.cx<aCN> aoI() {
      return this.Pk;
   }
}
