package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.LinkedHashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.function.BiFunction;

public class Mj {
   private final Mj.c ava = new Mj.c(null, 0);
   private final Mj.c avb = new Mj.c(null, 0);
   private final Mj.c avc = new Mj.c(null, 0);
   public final Map<Mj.a, List<Mq>> avd = new HashMap<>();
   public final Set<Mq> ave = new LinkedHashSet<>();
   public Mj avf;

   public void a(Mq var1) {
      Mj.c var2 = this.ava;
      Mj.c var3 = this.avb;
      Map var4 = this.avd;
      var2.a(var1, 0);
      List var5 = (List)var4.get(var2);
      if (var5 != null) {
         var3.a(var1, 2);
         switch (this.a(var2, var5, var1, var3)) {
            case MERGED:
               return;
            case OVERLAY:
               this.b(var1);
               return;
         }
      }

      var2.a(var1, 1);
      var5 = (List)var4.get(var2);
      if (var5 != null) {
         var3.a(var1, 3);
         switch (this.a(var2, var5, var1, var3)) {
            case MERGED:
               return;
            case OVERLAY:
               this.b(var1);
               return;
         }
      }

      var2.a(var1, 2);
      var5 = (List)var4.get(var2);
      if (var5 != null) {
         var3.a(var1, 0);
         switch (this.a(var2, var5, var1, var3)) {
            case MERGED:
               return;
            case OVERLAY:
               this.b(var1);
               return;
         }
      }

      var2.a(var1, 3);
      var5 = (List)var4.get(var2);
      if (var5 != null) {
         var3.a(var1, 1);
         switch (this.a(var2, var5, var1, var3)) {
            case MERGED:
               return;
            case OVERLAY:
               this.b(var1);
               return;
         }
      }

      BiFunction var6 = c(var1);
      var4.compute(var2.a(var1, 0).NG(), var6);
      var4.compute(var2.a(var1, 1).NG(), var6);
      var4.compute(var2.a(var1, 2).NG(), var6);
      var4.compute(var2.a(var1, 3).NG(), var6);
      this.ave.add(var1);
   }

   private Mj.d a(Mj.a var1, List<Mq> var2, Mq var3, Mj.a var4) {
      Mq var5 = null;

      for (Mq var7 : var2) {
         boolean var8 = var7.NR().dot(var3.NR()) > 0.999F;
         boolean var9 = a(var7, var3);
         if (var8 && var9) {
            var5 = var7;
            break;
         }
      }

      if (var5 == null) {
         return Mj.d.FAILED;
      } else {
         int var23 = -1;
         Mj.c var24 = this.avc;

         for (int var25 = 0; var25 < 4; var25++) {
            var24.a(var5, var25);
            if (var24.equals(var1)) {
               var23 = var25;
               break;
            }
         }

         if (var23 == -1) {
            throw new RuntimeException("Failed to get edge index");
         } else {
            float var26 = Math.min(var1.x(), var1.ND());
            float var27 = Math.min(var1.y(), var1.NE());
            float var10 = Math.min(var1.z(), var1.NF());
            float var11 = Math.min(var4.x(), var4.ND()) - var26;
            float var12 = Math.min(var4.y(), var4.NE()) - var27;
            float var13 = Math.min(var4.z(), var4.NF()) - var10;
            float var14 = var11 * var11 + var12 * var12 + var13 * var13;
            Mj.c var15 = var24.a(var5, (var23 + 2) % 4);
            float var16 = Math.min(var15.x(), var15.ND()) - var26;
            float var17 = Math.min(var15.y(), var15.NE()) - var27;
            float var18 = Math.min(var15.z(), var15.NF()) - var10;
            float var19 = var16 * var16 + var17 * var17 + var18 * var18;
            float var20 = var11 * var16 + var12 * var17 + var13 * var18;
            if (var19 >= var14 && var20 > 0.0F) {
               return Mj.d.OVERLAY;
            } else {
               this.ave.remove(var5);

               for (int var21 = 0; var21 < 4; var21++) {
                  this.a(var24.a(var5, var21), var5);
               }

               var15 = var24.a(var5, (var23 + 2) % 4);
               Mq.a var29;
               if (!(var5 instanceof Mq.a)) {
                  var29 = new Mq.a(var5);
               } else {
                  var29 = (Mq.a)var5;
               }

               var29.e(var3);
               float[] var22 = var29.amn;
               switch (var15.avj) {
                  case 0:
                     var22[0] = var15.x();
                     var22[1] = var15.y();
                     var22[2] = var15.z();
                     var22[3] = var15.ND();
                     var22[4] = var15.NE();
                     var22[5] = var15.NF();
                     var22[6] = var4.x();
                     var22[7] = var4.y();
                     var22[8] = var4.z();
                     var22[9] = var4.ND();
                     var22[10] = var4.NE();
                     var22[11] = var4.NF();
                     break;
                  case 1:
                     var22[0] = var4.ND();
                     var22[1] = var4.NE();
                     var22[2] = var4.NF();
                     var22[3] = var15.x();
                     var22[4] = var15.y();
                     var22[5] = var15.z();
                     var22[6] = var15.ND();
                     var22[7] = var15.NE();
                     var22[8] = var15.NF();
                     var22[9] = var4.x();
                     var22[10] = var4.y();
                     var22[11] = var4.z();
                     break;
                  case 2:
                     var22[0] = var4.x();
                     var22[1] = var4.y();
                     var22[2] = var4.z();
                     var22[3] = var4.ND();
                     var22[4] = var4.NE();
                     var22[5] = var4.NF();
                     var22[6] = var15.x();
                     var22[7] = var15.y();
                     var22[8] = var15.z();
                     var22[9] = var15.ND();
                     var22[10] = var15.NE();
                     var22[11] = var15.NF();
                     break;
                  case 3:
                     var22[0] = var15.ND();
                     var22[1] = var15.NE();
                     var22[2] = var15.NF();
                     var22[3] = var4.x();
                     var22[4] = var4.y();
                     var22[5] = var4.z();
                     var22[6] = var4.ND();
                     var22[7] = var4.NE();
                     var22[8] = var4.NF();
                     var22[9] = var15.x();
                     var22[10] = var15.y();
                     var22[11] = var15.z();
               }

               this.a(var29);
               return Mj.d.MERGED;
            }
         }
      }
   }

   public int NB() {
      return this.ave.size() + (this.avf != null ? this.avf.NB() : 0);
   }

   public int NC() {
      return this.ave.stream().mapToInt(var0 -> var0 instanceof Mq.a ? ((Mq.a)var0).awn.size() : 1).sum() + (this.avf != null ? this.avf.NC() : 0);
   }

   private void b(Mq var1) {
      if (this.avf == null) {
         this.avf = new Mj();
      }

      this.avf.a(var1);
   }

   private void a(Mj.a var1, Mq var2) {
      List var3 = this.avd.get(var1);
      var3.remove(var2);
      if (var3.isEmpty()) {
         this.avd.remove(var1);
      }
   }

   private static BiFunction<? super Mj.a, ? super List<Mq>, ? extends List<Mq>> c(Mq var0) {
      return (var1, var2) -> {
         if (var2 == null) {
            LinkedList var3 = new LinkedList();
            var3.add(var0);
            return var3;
         } else {
            var2.add(var0);
            return var2;
         }
      };
   }

   private static boolean a(Mq var0, Mq var1) {
      if (var0 instanceof Mq.a) {
         var0 = ((Mq.a)var0).awn.get(0);
      }

      if (var1 instanceof Mq.a) {
         var1 = ((Mq.a)var1).awn.get(0);
      }

      float[] var2 = var0.amn;
      float var3 = Math.min(Math.min(var2[0], var2[3]), Math.min(var2[6], var2[9]));
      float var4 = Math.min(Math.min(var2[1], var2[4]), Math.min(var2[7], var2[10]));
      float var5 = Math.min(Math.min(var2[2], var2[5]), Math.min(var2[8], var2[11]));
      float var6 = Math.max(Math.max(var2[0], var2[3]), Math.max(var2[6], var2[9]));
      float var7 = Math.max(Math.max(var2[1], var2[4]), Math.max(var2[7], var2[10]));
      float var8 = Math.max(Math.max(var2[2], var2[5]), Math.max(var2[8], var2[11]));
      float var9 = var6 - var3;
      float var10 = var7 - var4;
      float var11 = var8 - var5;
      float[] var12 = var1.amn;
      float var13 = Math.min(Math.min(var12[0], var12[3]), Math.min(var12[6], var12[9]));
      float var14 = Math.min(Math.min(var12[1], var12[4]), Math.min(var12[7], var12[10]));
      float var15 = Math.min(Math.min(var12[2], var12[5]), Math.min(var12[8], var12[11]));
      float var16 = Math.max(Math.max(var12[0], var12[3]), Math.max(var12[6], var12[9]));
      float var17 = Math.max(Math.max(var12[1], var12[4]), Math.max(var12[7], var12[10]));
      float var18 = Math.max(Math.max(var12[2], var12[5]), Math.max(var12[8], var12[11]));
      float var19 = var16 - var13;
      float var20 = var17 - var14;
      float var21 = var18 - var15;
      return var9 == var19 && var10 == var20 && var11 == var21;
   }

   public abstract static class a {
      public abstract float x();

      public abstract float y();

      public abstract float z();

      public abstract float ND();

      public abstract float NE();

      public abstract float NF();

      @Override
      public final boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Mj.a)) {
            return false;
         } else {
            Mj.a var2 = (Mj.a)var1;
            return Float.compare(this.x(), var2.x()) == 0
                  && Float.compare(this.y(), var2.y()) == 0
                  && Float.compare(this.z(), var2.z()) == 0
                  && Float.compare(this.ND(), var2.ND()) == 0
                  && Float.compare(this.NE(), var2.NE()) == 0
                  && Float.compare(this.NF(), var2.NF()) == 0
               || Float.compare(this.x(), var2.ND()) == 0
                  && Float.compare(this.y(), var2.NE()) == 0
                  && Float.compare(this.z(), var2.NF()) == 0
                  && Float.compare(this.ND(), var2.x()) == 0
                  && Float.compare(this.NE(), var2.y()) == 0
                  && Float.compare(this.NF(), var2.z()) == 0;
         }
      }

      @Override
      public int hashCode() {
         int var1 = Float.hashCode(Math.min(this.x(), this.ND()));
         var1 = 31 * var1 + Float.hashCode(Math.min(this.y(), this.NE()));
         var1 = 31 * var1 + Float.hashCode(Math.min(this.z(), this.NF()));
         var1 = 31 * var1 + Float.hashCode(Math.max(this.ND(), this.x()));
         var1 = 31 * var1 + Float.hashCode(Math.max(this.NE(), this.y()));
         return 31 * var1 + Float.hashCode(Math.max(this.NF(), this.z()));
      }

      @Override
      public String toString() {
         return String.format("x=%.2f, y=%.2f, z=%.2f, x1=%.2f, y1=%.2f, z1=%.2f", this.x(), this.y(), this.z(), this.ND(), this.NE(), this.NF());
      }
   }

   public static class b extends Mj.a {
      public float x;
      public float y;
      public float z;
      public float x1;
      public float y1;
      public float avh;

      public b(float var1, float var2, float var3, float var4, float var5, float var6) {
         this.x = var1;
         this.y = var2;
         this.z = var3;
         this.x1 = var4;
         this.y1 = var5;
         this.avh = var6;
      }

      @Override
      public final float x() {
         return this.x;
      }

      @Override
      public final float y() {
         return this.y;
      }

      @Override
      public final float z() {
         return this.z;
      }

      @Override
      public final float ND() {
         return this.x1;
      }

      @Override
      public final float NE() {
         return this.y1;
      }

      @Override
      public final float NF() {
         return this.avh;
      }
   }

   public static class c extends Mj.a {
      private Mq avi;
      private int avj;

      public c(Mq var1, int var2) {
         this.avi = var1;
         this.avj = var2;
      }

      public Mj.c a(Mq var1, int var2) {
         this.avi = var1;
         this.avj = var2;
         return this;
      }

      @Override
      public final float x() {
         return this.avi.amn[this.avj * 3];
      }

      @Override
      public final float y() {
         return this.avi.amn[this.avj * 3 + 1];
      }

      @Override
      public final float z() {
         return this.avi.amn[this.avj * 3 + 2];
      }

      @Override
      public final float ND() {
         return this.avi.amn[(this.avj + 1) % 4 * 3];
      }

      @Override
      public final float NE() {
         return this.avi.amn[(this.avj + 1) % 4 * 3 + 1];
      }

      @Override
      public final float NF() {
         return this.avi.amn[(this.avj + 1) % 4 * 3 + 2];
      }

      public Mj.b NG() {
         return new Mj.b(this.x(), this.y(), this.z(), this.ND(), this.NE(), this.NF());
      }
   }

   public static enum d {
      FAILED,
      MERGED,
      OVERLAY;
   }
}
