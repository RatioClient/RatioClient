package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.function.Supplier;

public class KG implements Ky {
   public static KG.a START = KG.a.START;
   public static KG.a CENTER = KG.a.CENTER;
   public static KG.a END = KG.a.END;
   public static KG.c apD = new KG.c();
   private final List<Ky> components = new ArrayList<>();
   private final KA<Float> apE = new KA<>(0.0F, false, true);
   private final KA<Float> apF = new KA<>(0.0F, false, true);
   private volatile boolean apG = false;
   private KG.a apH = KG.a.START;
   private Float apI = null;
   private Float apJ = null;

   public KG() {
   }

   public KG(boolean var1) {
      this.apG = var1;
   }

   public KG(KG.a var1) {
      if (var1 == null) {
         throw new NullPointerException("Alignment cant be null!");
      } else {
         this.apH = var1;
      }
   }

   public KG(boolean var1, KG.a var2) {
      this.apG = var1;
      if (var2 == null) {
         throw new NullPointerException("Alignment cant be null!");
      } else {
         this.apH = var2;
      }
   }

   public KG bv(float var1) {
      this.apE.l(var1);
      return this;
   }

   public KG l(Supplier<Float> var1) {
      this.apE.a(var1);
      return this;
   }

   public KG bw(float var1) {
      this.apF.l(var1);
      return this;
   }

   public KG a(int var1, Ky var2) {
      if (var2 == null) {
         throw new NullPointerException("Component cant be null!");
      } else {
         synchronized (this) {
            this.ensureSize(var1 + 1);
            this.components.set(var1, var2);
            return this;
         }
      }
   }

   public KG b(Ky var1) {
      if (var1 == null) {
         throw new NullPointerException("Component cant be null!");
      } else {
         synchronized (this) {
            this.components.add(var1);
            return this;
         }
      }
   }

   public KG Lh() {
      synchronized (this) {
         this.components.clear();
         return this;
      }
   }

   private void ensureSize(int var1) {
      while (this.components.size() < var1) {
         this.components.add(new KC());
      }
   }

   @Override
   public void clearCache() {
      this.apI = null;
      this.apJ = null;
      synchronized (this) {
         for (Ky var3 : this.components) {
            var3.clearCache();
         }
      }

      this.apF.clearCache();
      this.apE.clearCache();
   }

   @Override
   public float getWidth() {
      if (this.apI != null) {
         return this.apI;
      } else if (!this.apG) {
         float var10 = 0.0F;
         boolean var2 = true;
         synchronized (this) {
            for (Ky var12 : this.components) {
               var10 += var12.getWidth();
               if (!this.c(var12)) {
                  if (!var2) {
                     var10 += this.apF.get();
                  }

                  var2 = false;
               }
            }
         }

         this.apI = Math.max(var10, this.apE.get());
         return this.apI;
      } else {
         float var1 = 0.0F;
         synchronized (this) {
            for (Ky var4 : this.components) {
               float var5 = var4.getWidth();
               if (var5 > var1) {
                  var1 = var5;
               }
            }
         }

         this.apI = var1;
         return var1;
      }
   }

   @Override
   public float getHeight() {
      if (this.apJ != null) {
         return this.apJ;
      } else if (this.apG) {
         float var10 = 0.0F;
         boolean var2 = true;
         synchronized (this) {
            for (Ky var12 : this.components) {
               var10 += var12.getHeight();
               if (!this.c(var12)) {
                  if (!var2) {
                     var10 += this.apF.get();
                  }

                  var2 = false;
               }
            }
         }

         this.apJ = Math.max(var10, this.apE.get());
         return this.apJ;
      } else {
         float var1 = 0.0F;
         synchronized (this) {
            for (Ky var4 : this.components) {
               float var5 = var4.getHeight();
               if (var5 > var1) {
                  var1 = var5;
               }
            }
         }

         this.apJ = var1;
         return var1;
      }
   }

   @Override
   public void r(float var1, float var2, float var3, float var4) {
      if (this.apG) {
         this.t(var1, var2, var3, var4);
      } else {
         this.s(var1, var2, var3, var4);
      }
   }

   private void s(float var1, float var2, float var3, float var4) {
      synchronized (this) {
         float var6 = this.getHeight();
         float var7 = 0.0F;
         int var8 = 0;

         for (Ky var10 : this.components) {
            var7 += var10.getWidth();
            if (var10 instanceof KG.c) {
               var8++;
            }
         }

         float var15 = Math.max(0.0F, this.apE.get() - var7);
         boolean var16 = true;

         for (Ky var12 : this.components) {
            if (!this.c(var12)) {
               if (!var16) {
                  var1 += this.apF.get();
               }

               var16 = false;
            }

            switch (this.apH) {
               case START:
                  var12.r(var1, var2, var3, var4);
                  break;
               case CENTER:
                  var12.r(var1, var2 + (var6 - var12.getHeight()) / 2.0F, var3, var4);
                  break;
               case END:
                  var12.r(var1, var2 + var6 - var12.getHeight(), var3, var4);
            }

            var1 += var12.getWidth();
            if (var12 instanceof KG.c) {
               var1 += var15 / var8;
            }
         }
      }
   }

   private void t(float var1, float var2, float var3, float var4) {
      synchronized (this) {
         float var6 = this.getWidth();
         float var7 = 0.0F;
         int var8 = 0;

         for (Ky var10 : this.components) {
            var7 += var10.getHeight();
            if (var10 instanceof KG.c) {
               var8++;
            }
         }

         float var16 = Math.max(0.0F, this.apE.get() - var7);
         boolean var17 = true;

         for (Ky var12 : this.components) {
            if (!(var12 instanceof KG.c)) {
               if (!var17) {
                  var2 += this.apF.get();
               }

               var17 = false;
            }

            KG.a var13 = this.apH;
            if (var12 instanceof KG.b) {
               var13 = ((KG.b)var12).Li();
            }

            switch (var13) {
               case START:
                  var12.r(var1, var2, var3, var4);
                  break;
               case CENTER:
                  var12.r(var1 + (var6 - var12.getWidth()) / 2.0F, var2, var3, var4);
                  break;
               case END:
                  var12.r(var1 + var6 - var12.getWidth(), var2, var3, var4);
            }

            var2 += var12.getHeight();
            if (var12 instanceof KG.c) {
               var2 += var16 / var8;
            }
         }
      }
   }

   private boolean c(Ky var1) {
      return var1 instanceof KG.c || var1 instanceof KK && ((KK)var1).isHidden();
   }

   public static enum a {
      START,
      CENTER,
      END;
   }

   public static class b extends Kx<KG.b> {
      private KG.a apH = KG.a.START;

      public b(KG.a var1, Ky var2) {
         super(var2);
         this.apH = var1;
      }

      public KG.b a(KG.a var1) {
         this.apH = var1;
         return this;
      }

      public KG.a Li() {
         return this.apH;
      }
   }

   public static class c implements Ky {
      @Override
      public void clearCache() {
      }

      @Override
      public float getWidth() {
         return 0.0F;
      }

      @Override
      public float getHeight() {
         return 0.0F;
      }

      @Override
      public void r(float var1, float var2, float var3, float var4) {
      }
   }
}
