package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableDouble;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class Zn extends Zl {
   private net.badlion.clientcommon.mods.render.crosshair.b aSA;
   private net.badlion.clientcommon.util.cx<net.badlion.clientcommon.mods.render.crosshair.b> Pk;

   public Zn(@NotNull String var1, @Nullable String var2, @Nullable Iq.a var3, float var4, float var5, float var6, float var7) {
      super(var1, var2, var3, var4, var5, var6, var7);
   }

   public Zn(String var1, @Nullable Iq.a var2, float var3, float var4, float var5, float var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   public Zn(String var1, MutableFloat var2, float var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
   }

   public Zn(String var1, MutableDouble var2, float var3, float var4) {
      super(var1, var2, var3, var4);
   }

   public Zn(String var1, MutableDouble var2, float var3, float var4, float var5) {
      super(var1, var2, var3, var4, var5);
   }

   public Zn(String var1, String var2, MutableDouble var3, float var4, float var5, float var6) {
      super(var1, var2, var3, var4, var5, var6);
   }

   @Override
   public zu<FH> a(YR var1, Yq var2, float var3) {
      return var1.a(this, var2, var3);
   }

   public Zn a(net.badlion.clientcommon.mods.render.crosshair.b var1) {
      this.aSA = var1;
      return this;
   }

   public Zn N(net.badlion.clientcommon.util.cx<net.badlion.clientcommon.mods.render.crosshair.b> var1) {
      this.Pk = var1;
      return this;
   }

   public net.badlion.clientcommon.mods.render.crosshair.b aoT() {
      return this.aSA;
   }

   public net.badlion.clientcommon.util.cx<net.badlion.clientcommon.mods.render.crosshair.b> aoI() {
      return this.Pk;
   }
}
