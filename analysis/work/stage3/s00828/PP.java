package net.badlion.a;
import mc.*;

import java.util.Collections;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class PP {
   public static final Uh aGA = new Ug(Collections.singletonList("optifine/lang/"));
   private final PO aGB;
   private PW aGC = null;

   public PP(PO var1) {
      this.aGB = var1;
   }

   public PP dw(String var1) {
      this.aGB.setTitle(var1);
      return this;
   }

   public PP Tn() {
      this.aGB.m(true);
      return this;
   }

   public PP b(Uk var1) {
      this.aGB.a(var1);
      return this;
   }

   public PP b(Ul var1) {
      this.aGB.a(var1);
      return this;
   }

   public <V> PP a(Qa var1, int var2, int var3, @NotNull V[] var4, @Nullable Um<V> var5, Ui<V> var6) {
      Qh var7 = new Qh<>(var1, var2, var3, var4, (Um<Object>)(var5 != null ? var5 : new PQ(this)), var6);
      this.a(var7);
      return this;
   }

   public <V> PP a(String var1, Qa var2, int var3, int var4, @NotNull V[] var5, Ui<V> var6) {
      return this.a(var2, var3, var4, var5, new PR(this, var1), var6);
   }

   public PP a(Qa var1, int var2, int var3, float var4, float var5, boolean var6, @Nullable Um<Float> var7, Ui<Float> var8) {
      Qi var9 = new Qi(var1, var2, var3, var4, var5, var6, (Um<Float>)(var7 != null ? var7 : new PS(this)), var8);
      this.a(var9);
      return this;
   }

   public PP a(String var1, Qa var2, int var3, int var4, float var5, float var6, boolean var7, Ui<Float> var8) {
      Qi var9 = new Qi(var2, var3, var4, var5, var6, var7, new PT(this, var1), var8);
      this.a(var9);
      return this;
   }

   public <V> PP a(Qa var1, PP.a var2, @NotNull V[] var3, @Nullable Um<V> var4, Ui<V> var5) {
      return this.a(var1, var2.width, var2.height, var3, var4, var5);
   }

   public PP a(Qa var1, PP.a var2, float var3, float var4, boolean var5, @Nullable Um<Float> var6, Ui<Float> var7) {
      return this.a(var1, var2.width, var2.height, var3, var4, var5, var6, var7);
   }

   public <V> PP a(String var1, Qa var2, PP.a var3, @NotNull V[] var4, Ui<V> var5) {
      return this.a(var1, var2, var3.width, var3.height, var4, var5);
   }

   public PP a(String var1, Qa var2, PP.a var3, float var4, float var5, boolean var6, Ui<Float> var7) {
      return this.a(var1, var2, var3.width, var3.height, var4, var5, var6, var7);
   }

   public <V> PP b(Qa var1, int var2, int var3, @Nullable V[] var4, @Nullable Um<V> var5, Ui<V> var6) {
      Qd var7 = new Qd<>(var1, var2, var3, var4, (Um<Object>)(var5 != null ? var5 : new PU(this)), var6);
      this.a(var7);
      return this;
   }

   public <V> PP b(String var1, Qa var2, int var3, int var4, @Nullable V[] var5, Ui<V> var6) {
      return this.b(var2, var3, var4, var5, new PV(this, var5, var1), var6);
   }

   public <V> PP b(Qa var1, PP.a var2, @Nullable V[] var3, @Nullable Um<V> var4, Ui<V> var5) {
      return this.b(var1, var2.width, var2.height, var3, var4, var5);
   }

   public <V> PP b(String var1, Qa var2, PP.a var3, @Nullable V[] var4, Ui<V> var5) {
      return this.b(var1, var2, var3.width, var3.height, var4, var5);
   }

   public PP a(String var1, Qa var2, PP.a var3, Ui<String> var4) {
      return this.b(var2, var3.width, var3.height, new String[]{var1}, null, var4);
   }

   public PP a(String var1, int var2, Qa var3) {
      this.a(new Qf(var1, var2, var3));
      return this;
   }

   public PP a(String var1, Qa var2) {
      this.a(new Qf(var1, var2));
      return this;
   }

   public PP a(net.badlion.clientcommon.util.co<String> var1, int var2, boolean var3, Qa var4) {
      this.a(new Qf(var4, var1, var2, var3));
      return this;
   }

   public PP b(String var1, int var2, Qa var3) {
      this.a(new Qf(var1, var2, var3, true));
      return this;
   }

   public PP b(String var1, Qa var2) {
      this.a(new Qf(var1, var2, true));
      return this;
   }

   public PP a(boolean var1, String... var2) {
      if (var2 != null && var2.length != 0) {
         this.aGB.dc().b(var1, var2);
         return this;
      } else {
         return this;
      }
   }

   public PP a(Up var1) {
      this.aGB.dc().b(var1);
      return this;
   }

   public PP cx(int var1) {
      if (this.aGC != null) {
         throw new IllegalStateException("A container is already being built!");
      } else {
         this.aGC = this.aGB.C(var1);
         return this;
      }
   }

   public <V> PP a(Ui<V> var1) {
      PY var2 = this.aGB.dc();
      if (!(var2 instanceof Qd)) {
         throw new IllegalStateException("Can't apply a right click callback to a non-button element!");
      } else {
         ((Qd)var2).c(var1);
         return this;
      }
   }

   public <V> PP b(Ui<V> var1) {
      PY var2 = this.aGB.dc();
      if (!(var2 instanceof Qg)) {
         throw new IllegalStateException("Can't apply a stop sliding callback to a non-slider element!");
      } else {
         ((Qg)var2).e(var1);
         return this;
      }
   }

   public PP To() {
      this.aGB.dc().setDisabled(true);
      return this;
   }

   public Qk a(Qc var1, int var2, int var3) {
      Qk var4 = new Qk(this.aGB, var1, var2, var3);
      this.a(var4);
      return var4;
   }

   public PP a(gN var1, Qa var2, PP.a var3) {
      this.a(new Qe(var1, var2, var3));
      return this;
   }

   public PP a(Qa var1, PP.a var2, Ui<String> var3, String var4) {
      this.a(new Qj(var1, var2.width, var2.height, var4, var3));
      return this;
   }

   public PY Tp() {
      return this.aGB.dc();
   }

   public PO Tq() {
      return this.aGB;
   }

   private void a(PY var1) {
      this.aGB.a(var1);
      if (this.aGC != null) {
         if (this.aGC.isFull()) {
            this.aGC = null;
         } else {
            this.aGC.a(var1);
         }
      }
   }

   public void d(@Nullable Wr var1) {
      db.minecraft.k(var1);
      Uk var2 = this.aGB.de();
      if (var2 != null) {
         var2.c(this.aGB);
      }
   }

   public static String[] h(String var0, int var1) {
      String[] var2 = new String[var1];

      for (int var3 = 0; var3 < var1; var3++) {
         var2[var3] = aGA.translate(var0 + ".tooltip." + (var3 + 1));
      }

      return var2;
   }

   public static class a {
      public static final PP.a aGG = new PP.a(310, 20);
      public static final PP.a aGH = new PP.a(150, 20);
      public static final PP.a aGI = new PP.a(200, 20);
      public static final PP.a aGJ = new PP.a(98, 20);
      public static final PP.a aGK = new PP.a(125, 20);
      public static final PP.a aGL = new PP.a(72, 20);
      public static final PP.a aGM = new PP.a(70, 20);
      public static final PP.a aGN = new PP.a(20, 20);
      public final int width;
      public final int height;

      public a(int var1, int var2) {
         this.width = var1;
         this.height = var2;
      }
   }
}
