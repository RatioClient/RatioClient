package net.badlion.a;
import mc.*;


import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Zl extends YN<Zl, Float> {
   @Nullable
   private final Iq.a aSt;
   private final float value;
   private final float aSu;
   private final float aSv;
   private final float aSw;
   private MutableBoolean aSn;
   private At.a aSx;
   private net.badlion.clientcommon.util.cx<Boolean> ago;

   public Zl(@NotNull String var1, @Nullable String var2, @Nullable Iq.a var3, float var4, float var5, float var6, float var7) {
      super(var1, var2);
      this.aSu = var5;
      this.aSv = var6;
      this.aSw = var7;
      this.value = var4;
      this.aSt = var3;
   }

   public Zl(String var1, @Nullable Iq.a var2, float var3, float var4, float var5, float var6) {
      this(var1, null, var2, var3, var4, var5, var6);
   }

   public Zl(String var1, MutableFloat var2, float var3, float var4, float var5) {
      this(var1, new Zl.b(var2, null), var2.floatValue(), var3, var4, var5);
   }

   public Zl(String var1, MutableDouble var2, float var3, float var4) {
      this(var1, new Zl.a(var2, null), var2.floatValue(), var3, var4, -1.0F);
   }

   public Zl(String var1, MutableDouble var2, float var3, float var4, float var5) {
      this(var1, new Zl.a(var2, null), var2.floatValue(), var3, var4, var5);
   }

   public Zl(String var1, String var2, MutableDouble var3, float var4, float var5, float var6) {
      this(var1, var2, new Zl.a(var3, null), var3.floatValue(), var4, var5, var6);
   }

   public Zl(String var1, String var2, MutableFloat var3, float var4, float var5, float var6) {
      this(var1, var2, new Zl.b(var3, null), var3.floatValue(), var4, var5, var6);
   }

   public Zl q(At.a var1) {
      this.aSx = var1;
      return this;
   }

   public Zl P(MutableBoolean var1) {
      this.aSn = var1;
      return this;
   }

   public At.a aoQ() {
      return this.aSx;
   }

   @Nullable
   public Iq.a aoR() {
      return this.aSt;
   }

   public float getMinimum() {
      return this.aSu;
   }

   public float getMaximum() {
      return this.aSv;
   }

   public float aoS() {
      return this.aSw;
   }

   public float getValue() {
      return this.value;
   }

   public MutableBoolean aoC() {
      return this.aSn;
   }

   public net.badlion.clientcommon.util.cx<Boolean> aoO() {
      return this.ago;
   }

   public Zl M(net.badlion.clientcommon.util.cx<Boolean> var1) {
      this.ago = var1;
      return this;
   }

   @Override
   public zu<FH> a(YR var1, Yq var2, float var3) {
      return var1.a(this, var2, var3);
   }

   private static class a implements Iq.a {
      private final MutableDouble aSy;

      private a(MutableDouble var1) {
         this.aSy = var1;
      }

      a(org.apache.commons.lang3.mutable.MutableDouble v0,  net.badlion.a.Zm v1) {
         this(v0);
      }

      @Override
      public void slide(Iq<?> var1, float var2) {
         this.aSy.setValue(var2);
      }
   }

   private static class b implements Iq.a {
      private final MutableFloat aSz;

      private b(MutableFloat var1) {
         this.aSz = var1;
      }

      b(org.apache.commons.lang3.mutable.MutableFloat v0,  net.badlion.a.Zm v1) {
         this(v0);
      }

      @Override
      public void slide(Iq<?> var1, float var2) {
         this.aSz.setValue(var2);
      }
   }
}
