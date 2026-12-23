package net.badlion.a;
import mc.*;

import java.awt.Color;
import java.util.ArrayList;
import java.util.EnumMap;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.concurrent.Executor;
import java.util.concurrent.Semaphore;
import java.util.concurrent.TimeUnit;
import java.util.function.Function;
import java.util.function.Supplier;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aeq {
   private static final Logger LOGGER = LogManager.getLogger(aeq.class);
   private static final Object lock = new Object();
   private static Color aYB;
   private static final Map<XX, Optional<Color>> aYC = new HashMap<>();
   private static final Map<UA, Map<XX, Optional<Color>>> aYD = new EnumMap<>(UA.class);
   private static final List<Byte> aYE = new ArrayList<>();
   private static final Color aYF = new Color(15224342);
   private static final Color aYG = new Color(720926);
   public static final int aYH = 382;
   public static final int aYI = -68;
   private final Supplier<Boolean> aYJ;

   public aeq(Supplier<Boolean> var1) {
      this.aYJ = var1;
   }

   public List<adZ> a(adW var1, Executor var2, aen var3, int var4, int var5) {
      Yh[] var6;
      try {
         Semaphore var7 = adT.aXq;
         if (!var7.tryAcquire(var5, TimeUnit.SECONDS)) {
            throw new adX();
         }

         try {
            var6 = this.a(var1.auV(), var2, var3);
         } finally {
            var7.release();
         }
      } catch (InterruptedException var35) {
         throw new adX();
      }

      if (var6 != null && !this.aYJ.get()) {
         try {
            Semaphore var36 = adT.aXp;
            if (var36.tryAcquire(var5, TimeUnit.SECONDS)) {
               try {
                  aet var8 = new aet(var6, var1.auV());
                  var8.avc();
                  boolean[] var9 = new boolean[1847296];
                  boolean[] var10 = new boolean[1847296];
                  Xx var11 = db.minecraft.Vr().U(0, 0, 0);

                  for (int var12 = 382; var12 >= -68; var12--) {
                     for (int var13 = 0; var13 < 64; var13++) {
                        for (int var14 = 0; var14 < 64; var14++) {
                           int var15 = var13 & (1 << 4 + adT.aXg) - 1;
                           int var16 = XG.O(var12, -68, 382);
                           int var17 = var14 & (1 << 4 + adT.aXg) - 1;
                           int var18 = var15 >> 4 & 3;
                           int var19 = var17 >> 4 & 3;
                           int var20 = (var16 - -68 << 8 + (adT.aXg << 1)) + (var15 << 4 + adT.aXg) + var17;
                           Yh var21 = var6[var18 * 4 + var19];
                           XX var22 = var21.k(var11.N(var15 & 15, var16, var17 & 15));
                           var9[var20] = this.f(var22);
                           var10[var20] = var22.amE();
                        }
                     }
                  }

                  Function var37 = var1x -> {
                     int var2x = var1x.getX() & (1 << 4 + adT.aXg) - 1;
                     int var3x = var1x.getZ() & (1 << 4 + adT.aXg) - 1;
                     int var4x = var2x >> 4 & 3;
                     int var5x = var3x >> 4 & 3;
                     return var6[var4x * 4 + var5x];
                  };
                  Xx var38 = db.minecraft.Vr().U(0, 0, 0);
                  Function var39 = var2x -> ((Yh)var37.apply(var2x)).k(var38.N(var2x.getX() & 15, var2x.getY(), var2x.getZ() & 15));
                  ArrayList var40 = new ArrayList();

                  for (byte var43 : aYE) {
                     if (this.aYJ.get()) {
                        return null;
                     }

                     if (var43 >= var4) {
                        var40.add(this.a(var43, var39, var37, var9, var10, var8, var1.auV()));
                     }
                  }

                  return var40;
               } finally {
                  var36.release();
               }
            } else {
               throw new adX();
            }
         } catch (InterruptedException var34) {
            throw new adX();
         }
      } else {
         return null;
      }
   }

   private adZ a(byte var1, Function<Xk, XX> var2, Function<Xk, Yh> var3, boolean[] var4, boolean[] var5, aet var6, adV var7) {
      Xx var8 = db.minecraft.Vr().U(0, 0, 0);
      adZ var9 = new adZ(var1, var7);
      aeu var10 = new aeu();
      aeu var11 = new aeu();
      ArrayList var12 = new ArrayList();
      ArrayList var13 = new ArrayList();
      ArrayList var14 = new ArrayList();
      ArrayList var15 = new ArrayList();

      for (short var16 = 382; var16 > -68; var16 -= var1) {
         for (byte var17 = 0; var17 < 64; var17 += var1) {
            for (byte var18 = 0; var18 < 64; var18 += var1) {
               boolean var28 = false;
               boolean var29 = false;
               boolean var30 = false;
               boolean var31 = false;
               boolean var32 = false;
               boolean var33 = false;
               Color var19;
               Color var20;
               Color var21;
               byte var22;
               byte var23;
               byte var24;
               byte var25;
               byte var26;
               byte var27;
               if (var1 == 1) {
                  int var34 = this.u(var17, var16, var18);
                  if (!var4[var34]) {
                     if (var5[var34]) {
                        var8.N(var17, var16, var18);
                        Yh var44 = (Yh)var3.apply(var8);
                        int var46 = this.a(var44, var8);
                        var9.a(
                           var17 + var7.auO(),
                           var16,
                           var18 + var7.auP(),
                           var46,
                           var46,
                           var46,
                           var6.Z(var17, var16 + 1, var18),
                           var6.Z(var17, var16 - 1, var18),
                           var6.Z(var17, var16, var18 - 1),
                           var6.Z(var17, var16, var18 + 1),
                           var6.Z(var17 + 1, var16, var18),
                           var6.Z(var17 - 1, var16, var18),
                           var16 + var1 > 382 || !var5[this.u(var17, var16 + var1, var18)] && !var4[this.u(var17, var16 + var1, var18)],
                           !var5[this.u(var17, var16 - var1, var18)] && !var4[this.u(var17, var16 - var1, var18)],
                           !var5[this.u(var17, var16, var18 - var1)] && !var4[this.u(var17, var16, var18 - var1)],
                           !var5[this.u(var17, var16, var18 + var1)] && !var4[this.u(var17, var16, var18 + var1)],
                           !var5[this.u(var17 + var1, var16, var18)] && !var4[this.u(var17 + var1, var16, var18)],
                           !var5[this.u(var17 - var1, var16, var18)] && !var4[this.u(var17 - var1, var16, var18)],
                           true
                        );
                     }
                     continue;
                  }

                  XX var35 = (XX)var2.apply(var8.N(var17, var16, var18));
                  Yh var36 = (Yh)var3.apply(var8);
                  var19 = this.a(var36, var8, var35, UA.UP);
                  if (var5[var34] && !var5[this.u(var17, var16 + 1, var18)]) {
                     int var37 = this.a(var36, var8);
                     int var38 = net.badlion.clientcommon.util.W.getAlpha(var37);
                     int var39 = 255 - var38;
                     int var40 = net.badlion.clientcommon.util.W.getRed(var37);
                     int var41 = net.badlion.clientcommon.util.W.getGreen(var37);
                     int var42 = net.badlion.clientcommon.util.W.getBlue(var37);
                     var19 = new Color(
                        var40 * var38 / 255 + var19.getRed() * var39 / 255,
                        var41 * var38 / 255 + var19.getGreen() * var39 / 255,
                        var42 * var38 / 255 + var19.getBlue() * var39 / 255
                     );
                  }

                  var20 = this.a(var36, var8, var35, UA.DOWN);
                  var22 = var6.Z(var17, var16 + 1, var18);
                  var23 = var6.Z(var17, var16 - 1, var18);
                  var24 = var6.Z(var17, var16, var18 - 1);
                  var25 = var6.Z(var17, var16, var18 + 1);
                  var26 = var6.Z(var17 + 1, var16, var18);
                  var27 = var6.Z(var17 - 1, var16, var18);
                  var12.clear();
                  if (!var4[this.u(var17, var16, var18 - 1)]) {
                     var12.add(this.a(var36, var8.N(var17, var16, var18), var35, UA.NORTH));
                  }

                  if (!var4[this.u(var17, var16, var18 + 1)]) {
                     var12.add(this.a(var36, var8.N(var17, var16, var18), var35, UA.SOUTH));
                  }

                  if (!var4[this.u(var17 + 1, var16, var18)]) {
                     var12.add(this.a(var36, var8.N(var17, var16, var18), var35, UA.EAST));
                  }

                  if (!var4[this.u(var17 - 1, var16, var18)]) {
                     var12.add(this.a(var36, var8.N(var17, var16, var18), var35, UA.WEST));
                  }

                  var21 = aep.K(var12);
                  var28 = var4[this.u(var17, var16 + 1, var18)];
                  var29 = var4[this.u(var17, var16 - 1, var18)];
                  var30 = var4[this.u(var17, var16, var18 - 1)];
                  var31 = var4[this.u(var17, var16, var18 + 1)];
                  var32 = var4[this.u(var17 + 1, var16, var18)];
                  var33 = var4[this.u(var17 - 1, var16, var18)];
               } else {
                  var10.reset();
                  var11.reset();
                  var12.clear();
                  var13.clear();
                  var14.clear();
                  var15.clear();
                  boolean var43 = false;
                  boolean var45 = false;

                  for (int var47 = 0; var47 < var1; var47++) {
                     for (int var50 = 0; var50 < var1; var50++) {
                        for (int var53 = 0; var53 < var1; var53++) {
                           int var55 = this.u(var17 + var50, var16 - var47, var18 + var53);
                           if (var5[var55]) {
                              var43 = true;
                              var11.e(var6.Z(var17 + var50, var16 - var47, var18 + var53));
                              Yh var57 = (Yh)var3.apply(var8.N(var17 + var50, var16 - var47, var18 + var53));
                              var15.add(new Color(this.a(var57, var8), true));
                           }

                           if (var5[this.u(var17 + var50, var16 - var47 + var1, var18 + var53)]) {
                              var45 = true;
                           }

                           var28 |= var4[this.u(var17 + var50, var16 - var47 + var1, var18 + var53)];
                           var29 |= var4[this.u(var17 + var50, var16 - var47 - var1, var18 + var53)];
                           var30 |= var4[this.u(var17 + var50, var16 - var47, var18 + var53 - var1)];
                           var31 |= var4[this.u(var17 + var50, var16 - var47, var18 + var53 + var1)];
                           var32 |= var4[this.u(var17 + var50 + var1, var16 - var47, var18 + var53)];
                           var33 |= var4[this.u(var17 + var50 - var1, var16 - var47, var18 + var53)];
                           if (var4[var55]) {
                              XX var58 = (XX)var2.apply(var8.N(var17 + var50, var16 - var47, var18 + var53));
                              Yh var60 = (Yh)var3.apply(var8.N(var17 + var50, var16 - var47, var18 + var53));
                              if (var16 - var47 >= 382 || !var4[this.u(var17 + var50, var16 - var47 + 1, var18 + var53)]) {
                                 var12.add(this.a(var60, var8.N(var17 + var50, var16 - var47, var18 + var53), var58, UA.UP));
                                 var10.e(var6.Z(var17 + var50, var16 - var47 + 1, var18 + var53));
                              }

                              if (!var4[this.u(var17 + var50, var16 - var47 - 1, var18 + var53)]) {
                                 var13.add(this.a(var60, var8.N(var17 + var50, var16 - var47, var18 + var53), var58, UA.DOWN));
                                 var10.f(var6.Z(var17 + var50, var16 - var47 - 1, var18 + var53));
                              }

                              if (!var4[this.u(var17 + var50, var16 - var47, var18 + var53 - 1)]) {
                                 var14.add(this.a(var60, var8.N(var17 + var50, var16 - var47, var18 + var53), var58, UA.NORTH));
                                 var10.g(var6.Z(var17 + var50, var16 - var47, var18 + var53 - 1));
                              }

                              if (!var4[this.u(var17 + var50, var16 - var47, var18 + var53 + 1)]) {
                                 var14.add(this.a(var60, var8.N(var17 + var50, var16 - var47, var18 + var53), var58, UA.SOUTH));
                                 var10.h(var6.Z(var17 + var50, var16 - var47, var18 + var53 + 1));
                              }

                              if (!var4[this.u(var17 + var50 + 1, var16 - var47, var18 + var53)]) {
                                 var14.add(this.a(var60, var8.N(var17 + var50, var16 - var47, var18 + var53), var58, UA.EAST));
                                 var10.i(var6.Z(var17 + var50 + 1, var16 - var47, var18 + var53));
                              }

                              if (!var4[this.u(var17 + var50 - 1, var16 - var47, var18 + var53)]) {
                                 var14.add(this.a(var60, var8.N(var17 + var50, var16 - var47, var18 + var53), var58, UA.WEST));
                                 var10.j(var6.Z(var17 + var50 - 1, var16 - var47, var18 + var53));
                              }
                           }
                        }
                     }
                  }

                  var22 = var10.avf();
                  var23 = var10.avg();
                  var24 = var10.avh();
                  var25 = var10.avi();
                  var26 = var10.avj();
                  var27 = var10.avk();
                  if (var12.isEmpty() && var14.isEmpty() && var13.isEmpty()) {
                     if (var43) {
                        var8.N(var17 + (var1 >> 1), var16 - (var1 >> 1), var18 + (var1 >> 1));
                        Color var49 = aep.K(var15);
                        int var52 = net.badlion.clientcommon.util.W.S(var49.getAlpha(), var49.getRed(), var49.getGreen(), var49.getBlue());
                        var9.a(
                           var17 + var7.auO(),
                           var16 - var1 + 1,
                           var18 + var7.auP(),
                           var52,
                           var52,
                           var52,
                           var11.avf(),
                           var11.avf(),
                           var11.avf(),
                           var11.avf(),
                           var11.avf(),
                           var11.avf(),
                           var16 + var1 > 382 || !var5[this.u(var17, var16 + var1, var18)] && !var28,
                           !var5[this.u(var17, var16 - var1, var18)] && !var29,
                           !var5[this.u(var17, var16, var18 - var1)] && !var30,
                           !var5[this.u(var17, var16, var18 + var1)] && !var31,
                           !var5[this.u(var17 + var1, var16, var18)] && !var32,
                           !var5[this.u(var17 - var1, var16, var18)] && !var33,
                           true
                        );
                     }
                     continue;
                  }

                  var19 = aep.K(var12);
                  if (var43 && !var45) {
                     Color var48 = aep.K(var15);
                     int var51 = var48.getAlpha();
                     int var54 = 255 - var51;
                     int var56 = var48.getRed();
                     int var59 = var48.getGreen();
                     int var61 = var48.getBlue();
                     var19 = new Color(
                        var56 * var51 / 255 + var19.getRed() * var54 / 255,
                        var59 * var51 / 255 + var19.getGreen() * var54 / 255,
                        var61 * var51 / 255 + var19.getBlue() * var54 / 255
                     );
                  }

                  var21 = aep.K(var14);
                  var20 = aep.K(var13);
               }

               var9.a(
                  var17 + var7.auO(),
                  var16 - var1 + 1,
                  var18 + var7.auP(),
                  net.badlion.clientcommon.util.W.S(var19.getAlpha(), var19.getRed(), var19.getGreen(), var19.getBlue()),
                  net.badlion.clientcommon.util.W.S(var20.getAlpha(), var20.getRed(), var20.getGreen(), var20.getBlue()),
                  net.badlion.clientcommon.util.W.S(var21.getAlpha(), var21.getRed(), var21.getGreen(), var21.getBlue()),
                  var22,
                  var23,
                  var24,
                  var25,
                  var26,
                  var27,
                  var16 + var1 > 382 || !var28,
                  !var29,
                  !var30,
                  !var31,
                  !var32,
                  !var33,
                  false
               );
            }
         }
      }

      return var9;
   }

   private int u(int var1, int var2, int var3) {
      int var4 = var1 & (1 << 4 + adT.aXg) - 1;
      int var5 = XG.O(var2, -68, 382);
      int var6 = var3 & (1 << 4 + adT.aXg) - 1;
      return (var5 - -68 << 8 + (adT.aXg << 1)) + (var4 << 4 + adT.aXg) + var6;
   }

   public static int ava() {
      Color var0 = aYB;
      if (var0 == null) {
         var0 = db.minecraft.UM().acN();
         aYB = var0;
      }

      return var0.getAlpha();
   }

   private int a(Yh var1, Xk var2) {
      Color var3 = aYB;
      if (var3 == null) {
         var3 = db.minecraft.UM().acN();
         aYB = var3;
      }

      int var4 = var1.p(var2);
      return net.badlion.clientcommon.util.W.S(
         var3.getAlpha(),
         var3.getRed() * net.badlion.clientcommon.util.W.getRed(var4) / 255,
         var3.getGreen() * net.badlion.clientcommon.util.W.getGreen(var4) / 255,
         var3.getBlue() * net.badlion.clientcommon.util.W.getBlue(var4) / 255
      );
   }

   private Yh[] a(adV var1, Executor var2, aen var3) {
      if (this.aYJ.get()) {
         return null;
      } else {
         Yh[] var4 = new Yh[16];
         Xx var5 = db.minecraft.Vr().U(var1.auO(), 0, var1.auP());

         try {
            for (int var6 = 0; var6 < 4; var6++) {
               var5.dO(var1.auO() + (var6 << 4));

               for (int var7 = 0; var7 < 4; var7++) {
                  if (this.aYJ.get()) {
                     return null;
                  }

                  var5.dQ(var1.auP() + (var7 << 4));
                  Yg var8 = var3.kA().m(var5);
                  aen.a var9 = var3.bj(var1.auM() + var6, var1.auN() + var7);
                  var8.a(var9, var2);
                  var4[var6 * 4 + var7] = var9.auZ();
                  if (var4[var6 * 4 + var7] == null) {
                     return null;
                  }
               }
            }

            return var4;
         } catch (Exception var10) {
            if (!this.aYJ.get()) {
               LOGGER.throwing(var10);
            }

            return null;
         }
      }
   }

   private boolean f(XX var1) {
      return !var1.akK() && !var1.alW().akr() && this.a(var1, null) != null;
   }

   private Color a(Yh var1, Xk var2, XX var3, UA var4) {
      int var5 = var1.a(var3, var2);
      Color var6 = this.a(var3, var4);
      if (var6 == null) {
         return Color.BLACK;
      } else {
         return var5 != -1
            ? new Color(
               net.badlion.clientcommon.util.W.getRed(var5) * var6.getRed() / 255,
               net.badlion.clientcommon.util.W.getGreen(var5) * var6.getGreen() / 255,
               net.badlion.clientcommon.util.W.getBlue(var5) * var6.getBlue() / 255,
               255
            )
            : var6;
      }
   }

   private Color a(XX var1, UA var2) {
      if (var1.alW().aks()) {
         return aYF;
      } else if (var1.alW().akM()) {
         return aYG;
      } else {
         Map var3 = var2 == null ? aYC : aYD.get(var2);
         Optional var4 = (Optional)var3.get(var1);
         if (var4 == null) {
            synchronized (lock) {
               var4 = (Optional)var3.get(var1);
               if (var4 == null) {
                  var4 = Optional.ofNullable(var1.a(var2));
                  var3.put(var1, var4);
               }
            }
         }

         return !var4.isPresent() && var2 != null ? this.a(var1, null) : (Color)var4.orElse(null);
      }
   }

   static {
      aYD.put(UA.UP, new HashMap<>());
      aYD.put(UA.DOWN, new HashMap<>());
      aYD.put(UA.NORTH, new HashMap<>());
      aYD.put(UA.SOUTH, new HashMap<>());
      aYD.put(UA.EAST, new HashMap<>());
      aYD.put(UA.WEST, new HashMap<>());
      aYE.add((byte)64);
      aYE.add((byte)32);
      aYE.add((byte)16);
      aYE.add((byte)8);
      aYE.add((byte)4);
      aYE.add((byte)2);
      aYE.add((byte)1);
   }
}
