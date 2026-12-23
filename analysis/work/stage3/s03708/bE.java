package net.badlion.a;
import mc.*;

public class bE extends bfx {
   private static bE fR = null;
   private static double fS = 0.0;
   private double fT = 0.0;

   public bE() {
      this(2097152);
   }

   public bE(int var1) {
      super(var1);
   }

   public static bE dX() {
      if (fR == null) {
         fR = new bE();
      }

      return fR;
   }

   public void o(double var1, double var3, double var5) {
      this.c().c(var1, var3, var5);
   }

   public void dY() {
      this.begin(7);
   }

   public void dZ() {
      this.begin(1);
   }

   public void begin(int var1) {
      this.c().a(var1, bms.f);
   }

   @Override
   public void b() {
      super.b();
   }

   public void c(double var1) {
      this.fT = var1;
   }

   public static void d(double var0) {
      fS = var0;
   }

   public void a(cj var1, int var2, int var3) {
      this.a(var1, var1, var2, var3);
   }

   public void a(cj var1, cj var2, int var3, int var4) {
      a(this.c(), var1, var2, var3, var4, this.fT);
   }

   public static void a(bfd var0, cj var1, int var2, int var3) {
      a(var0, var1, var1, var2, var3);
   }

   public static void a(bfd var0, cj var1, cj var2, int var3, int var4) {
      a(var0, var1, var2, var3, var4, fS);
   }

   private static void a(bfd var0, cj var1, cj var2, int var3, int var4, double var5) {
      if (var0.i() != -1 && var3 != 0) {
         double var7 = var1.n() - var5;
         double var9 = var1.o() - var5;
         double var11 = var1.p() - var5;
         double var13 = var2.n() + 1 + var5;
         double var15 = var2.o() + 1 + var5;
         double var17 = var2.p() + 1 + var5;
         switch (var0.i()) {
            case 1:
               b(var0, var7, var9, var11, var13, var15, var17, var3, var4);
               break;
            case 7:
               a(var0, var7, var9, var11, var13, var15, var17, var3, var4);
               break;
            default:
               throw new IllegalStateException("Unsupported mode!");
         }
      }
   }

   public static void a(bfd var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      int var15 = var14 >>> 24 & 0xFF;
      int var16 = var14 >>> 16 & 0xFF;
      int var17 = var14 >>> 8 & 0xFF;
      int var18 = var14 & 0xFF;
      a(var0, var1, var3, var5, var7, var9, var11, var13, var15, var16, var17, var18);
   }

   public static void a(
      bfd var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14, int var15, int var16, int var17
   ) {
      if ((var13 & 1) != 0) {
         var0.b(var7, var3, var5).b(var15, var16, var17, var14).d();
         var0.b(var7, var3, var11).b(var15, var16, var17, var14).d();
         var0.b(var1, var3, var11).b(var15, var16, var17, var14).d();
         var0.b(var1, var3, var5).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 2) != 0) {
         var0.b(var7, var9, var5).b(var15, var16, var17, var14).d();
         var0.b(var1, var9, var5).b(var15, var16, var17, var14).d();
         var0.b(var1, var9, var11).b(var15, var16, var17, var14).d();
         var0.b(var7, var9, var11).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 4) != 0) {
         var0.b(var7, var3, var5).b(var15, var16, var17, var14).d();
         var0.b(var1, var3, var5).b(var15, var16, var17, var14).d();
         var0.b(var1, var9, var5).b(var15, var16, var17, var14).d();
         var0.b(var7, var9, var5).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 8) != 0) {
         var0.b(var1, var3, var11).b(var15, var16, var17, var14).d();
         var0.b(var7, var3, var11).b(var15, var16, var17, var14).d();
         var0.b(var7, var9, var11).b(var15, var16, var17, var14).d();
         var0.b(var1, var9, var11).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 16) != 0) {
         var0.b(var1, var3, var5).b(var15, var16, var17, var14).d();
         var0.b(var1, var3, var11).b(var15, var16, var17, var14).d();
         var0.b(var1, var9, var11).b(var15, var16, var17, var14).d();
         var0.b(var1, var9, var5).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 32) != 0) {
         var0.b(var7, var3, var11).b(var15, var16, var17, var14).d();
         var0.b(var7, var3, var5).b(var15, var16, var17, var14).d();
         var0.b(var7, var9, var5).b(var15, var16, var17, var14).d();
         var0.b(var7, var9, var11).b(var15, var16, var17, var14).d();
      }
   }

   public static void b(bfd var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14) {
      int var15 = var14 >>> 24 & 0xFF;
      int var16 = var14 >>> 16 & 0xFF;
      int var17 = var14 >>> 8 & 0xFF;
      int var18 = var14 & 0xFF;
      b(var0, var1, var3, var5, var7, var9, var11, var13, var15, var16, var17, var18);
   }

   public static void b(
      bfd var0, double var1, double var3, double var5, double var7, double var9, double var11, int var13, int var14, int var15, int var16, int var17
   ) {
      if ((var13 & 17) != 0) {
         var0.b(var1, var3, var5).b(var15, var16, var17, var14).d();
         var0.b(var1, var3, var11).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 18) != 0) {
         var0.b(var1, var9, var5).b(var15, var16, var17, var14).d();
         var0.b(var1, var9, var11).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 33) != 0) {
         var0.b(var7, var3, var5).b(var15, var16, var17, var14).d();
         var0.b(var7, var3, var11).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 34) != 0) {
         var0.b(var7, var9, var5).b(var15, var16, var17, var14).d();
         var0.b(var7, var9, var11).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 5) != 0) {
         var0.b(var1, var3, var5).b(var15, var16, var17, var14).d();
         var0.b(var7, var3, var5).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 6) != 0) {
         var0.b(var1, var9, var5).b(var15, var16, var17, var14).d();
         var0.b(var7, var9, var5).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 9) != 0) {
         var0.b(var1, var3, var11).b(var15, var16, var17, var14).d();
         var0.b(var7, var3, var11).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 10) != 0) {
         var0.b(var1, var9, var11).b(var15, var16, var17, var14).d();
         var0.b(var7, var9, var11).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 20) != 0) {
         var0.b(var1, var3, var5).b(var15, var16, var17, var14).d();
         var0.b(var1, var9, var5).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 36) != 0) {
         var0.b(var7, var3, var5).b(var15, var16, var17, var14).d();
         var0.b(var7, var9, var5).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 24) != 0) {
         var0.b(var1, var3, var11).b(var15, var16, var17, var14).d();
         var0.b(var1, var9, var11).b(var15, var16, var17, var14).d();
      }

      if ((var13 & 40) != 0) {
         var0.b(var7, var3, var11).b(var15, var16, var17, var14).d();
         var0.b(var7, var9, var11).b(var15, var16, var17, var14).d();
      }
   }
}
