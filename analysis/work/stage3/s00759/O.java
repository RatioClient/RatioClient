package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Locale;
import net.badlion.client.Wrapper;

public class O {
   public static void a(amy var0) {
      if (!(var0 instanceof amx)
         && !a(var0.p(), var0.a + 1, var0.b)
         && !a(var0.p(), var0.a - 1, var0.b)
         && !a(var0.p(), var0.a, var0.b + 1)
         && !a(var0.p(), var0.a, var0.b - 1)
         && !a(var0.p(), var0.a - 1, var0.b + 1)
         && !a(var0.p(), var0.a + 1, var0.b + 1)
         && !a(var0.p(), var0.a + 1, var0.b - 1)
         && !a(var0.p(), var0.a - 1, var0.b - 1)) {
         int var1 = var0.g();
         int[] var2 = new int[2304];
         float[] var3 = new float[256];
         Arrays.fill(var3, 0.0F);
         cj.a var4 = new cj.a();
         avQ var5 = db.getInstance().getWrapper().getActiveModProfile().getNewMiniMap();
         bew var6 = ave.A().h;
         if (var6 != null && var5.t(var6.getBadlionEntity())) {
            var1 = (int)var6.t;
         }

         for (int var7 = 0; var7 < 16; var7++) {
            int var8 = 0;
            int var9 = 2;

            for (int var10 = 0; var10 < 16; var10++) {
               boolean var11 = false;

               for (int var12 = var1 + 16; var12 > 0; var12--) {
                  afh var13 = var0.getBlockState(var7, var12 - 1, var10).c();
                  if (!var11 && var13 != afi.a && var13 != afi.cv && var13 != afi.aa) {
                     var4.c(var7, var12 - 1, var10);
                     alz var14 = var0.g(var4);
                     float var16 = 0.7F;
                     byte var17 = 0;
                     ArrayList var18 = new ArrayList();
                     int var19 = 0;
                     int var20 = 0;
                     arn var21 = var13.g(var14);
                     if (var21.L != 0) {
                        boolean var22 = !var5.bjC().isTrue();
                        if (var22 && var13 instanceof akn) {
                           var4.c(var7, var12 - 2, var10);
                           alz var23 = var0.g(var4);
                           if (var23.c() instanceof ahv) {
                              var20 = var13.g(var14).a(2);
                              var12--;
                              var14 = var23;
                              var13 = var23.c();
                           }
                        }

                        boolean var53 = var13 instanceof akc || var13 instanceof agi || var13 instanceof agw;
                        boolean var24 = var53 || var13 instanceof ahe;
                        boolean var25 = var13 instanceof ahs || var13 instanceof akk;
                        int var15;
                        boolean var26;
                        if (!var22) {
                           if (var8 < var12) {
                              if (var9 < 2) {
                                 var9++;
                              }
                           } else if (var8 > var12) {
                              if (var9 > 0) {
                                 var9--;
                              }
                           } else {
                              var9 = 1;
                           }

                           if (var9 == 2) {
                              var15 = 235;
                           } else if (var9 == 1) {
                              var15 = 220;
                           } else {
                              var15 = 205;
                           }

                           var26 = false;
                        } else {
                           var21 = var53 ? arn.c : var21;
                           var26 = var21 == arn.n;
                           if (!var26) {
                              if (var8 < var12) {
                                 if (var9 < 2) {
                                    var9++;
                                 }
                              } else if (var8 > var12) {
                                 if (var9 > 0) {
                                    var9--;
                                 }
                              } else {
                                 var9 = 1;
                              }

                              if (var9 == 2) {
                                 var15 = 235;
                              } else if (var9 == 1) {
                                 var15 = 220;
                              } else {
                                 var15 = 205;
                              }

                              int var27 = var12 - 1;
                              if (var53) {
                                 while (var27 > 0) {
                                    afh var28 = var0.f(var7, --var27, var10);
                                    if (!(var28 instanceof akc) && !(var28 instanceof agi) && !(var28 instanceof agw)) {
                                       break;
                                    }
                                 }
                              }

                              int var56 = -1;
                              int var29 = -1;
                              int var30 = -1;
                              int var31 = -1;

                              for (int var32 = var27 - 6; var32 < var27 + 6; var32++) {
                                 afh var33 = a(var0, var7, var32, var10 - 1);
                                 afh var34 = a(var0, var7 + 1, var32, var10);
                                 afh var35 = a(var0, var7, var32, var10 + 1);
                                 afh var36 = a(var0, var7 - 1, var32, var10);
                                 if (var33 != afi.a
                                    && var33 != afi.cv
                                    && var33 != afi.aa
                                    && !(var33 instanceof akc)
                                    && !(var33 instanceof agi)
                                    && !(var33 instanceof agw)) {
                                    var56 = var32;
                                 }

                                 if (var34 != afi.a
                                    && var34 != afi.cv
                                    && var34 != afi.aa
                                    && !(var34 instanceof akc)
                                    && !(var34 instanceof agi)
                                    && !(var34 instanceof agw)) {
                                    var29 = var32;
                                 }

                                 if (var35 != afi.a
                                    && var35 != afi.cv
                                    && var35 != afi.aa
                                    && !(var35 instanceof akc)
                                    && !(var35 instanceof agi)
                                    && !(var35 instanceof agw)) {
                                    var30 = var32;
                                 }

                                 if (var36 != afi.a
                                    && var36 != afi.cv
                                    && var36 != afi.aa
                                    && !(var36 instanceof akc)
                                    && !(var36 instanceof agi)
                                    && !(var36 instanceof agw)) {
                                    var31 = var32;
                                 }
                              }

                              if (var56 > var27) {
                                 var19--;
                              }

                              if (var29 > var27) {
                                 var19++;
                              }

                              if (var30 > var27) {
                                 var19++;
                              }

                              if (var31 > var27) {
                                 var19--;
                              }
                           } else {
                              int var54 = 0;
                              var9 = 1;

                              for (int var57 = var12 - 2; var57 >= 0; var57--) {
                                 var4.c(var7, var57, var10);
                                 alz var60 = var0.g(var4);
                                 afh var62 = var60.c();
                                 if (!var62.t().d()) {
                                    int var65 = var62.g(var60).a(2);
                                    var18.add(var65);
                                    break;
                                 }

                                 var54++;
                              }

                              double var58 = Math.min(var5.bjD().intValue(), var54) * 0.1 + 0.2;
                              if (var58 < 0.5) {
                                 var9 = 2;
                              }

                              if (var58 > 0.9) {
                                 var9 = 0;
                              }

                              var15 = Math.max(0, 255 - (int)(70.0 * var58));
                              var16 = var5.getWaterOpacity().floatValue();
                              var17 = 1;
                           }
                        }

                        int var55 = (var21.L >> 16 & 0xFF) * var15 / 255;
                        int var59 = (var21.L >> 8 & 0xFF) * var15 / 255;
                        int var61 = (var21.L & 0xFF) * var15 / 255;
                        int var63 = var55 << 16 | var59 << 8 | var61;
                        if (var22) {
                           if (!(var13 instanceof ahs) && !(var13 instanceof akk)) {
                              var18.add(var63);
                           } else {
                              var18.add(1260059);
                           }

                           if (var24) {
                              var4.c(var0.a * 16 + var7, var12 - 1, var0.b * 16 + var10);
                              int var66 = aea.a(var0.p(), var4);
                              var18.add(var66);
                           } else if (var25) {
                              var4.c(var0.a * 16 + var7, var12 - 1, var0.b * 16 + var10);
                              int var67 = aea.b(var0.p(), var4);
                              var18.add(var67);
                           } else if (var26) {
                              var4.c(var0.a * 16 + var7, var12 - 1, var0.b * 16 + var10);
                              int var68 = aea.c(var0.p(), var4);
                              var18.add(var68);
                           }

                           if (var13 instanceof agw) {
                              agw var69 = (agw)var13;

                              try {
                                 avP var71 = avP.valueOf(((agw.a)var14.b(var69.n())).name().toUpperCase(Locale.ROOT));
                                 var20 = var71.getFlowerColor();
                              } catch (IllegalArgumentException var38) {
                              }
                           }

                           if (var13 instanceof agi) {
                              agi var70 = (agi)var13;

                              try {
                                 var4.c(var0.a * 16 + var7, var12 - 1, var0.b * 16 + var10);
                                 agi.b var72 = var70.e(var0.p(), var4);
                                 avP var73 = avP.valueOf(var72.name().toUpperCase(Locale.ROOT));
                                 var20 = var73.getFlowerColor();
                              } catch (IllegalArgumentException var37) {
                              }
                           }

                           if (var24) {
                              var17 = 1;
                              var16 = 0.55F;
                           } else if (var25) {
                              var17 = 1;
                              var16 = 0.75F;
                           } else if (var26) {
                              var17 = 1;
                              var16 = var5.getWaterOpacity().floatValue();
                           }

                           var63 = avQ.a(var18, var16, var17);
                        }

                        var3[var10 * 16 + var7] = var19;
                        var63 |= -16777216;
                        var2[var10 * 3 * 48 + var7 * 3] = var63;
                        var2[var10 * 3 * 48 + var7 * 3 + 1] = var63;
                        var2[var10 * 3 * 48 + var7 * 3 + 2] = var63;
                        var2[(var10 * 3 + 1) * 48 + var7 * 3] = var63;
                        var2[(var10 * 3 + 1) * 48 + var7 * 3 + 1] = var20 == 0 ? var63 : var20;
                        var2[(var10 * 3 + 1) * 48 + var7 * 3 + 2] = var63;
                        var2[(var10 * 3 + 2) * 48 + var7 * 3] = var63;
                        var2[(var10 * 3 + 2) * 48 + var7 * 3 + 1] = var63;
                        var2[(var10 * 3 + 2) * 48 + var7 * 3 + 2] = var63;
                        var11 = true;
                        var8 = var12 - 1;
                     }
                  }
               }
            }
         }

         for (int var39 = 0; var39 < 16; var39++) {
            for (int var40 = 0; var40 < 16; var40++) {
               float var41 = var3[var40 * 16 + var39];
               if (var41 == 0.0F) {
                  float var42 = 0.0F;
                  float var44 = 0.0F;
                  if (var39 > 0) {
                     float var46 = var3[var40 * 16 + var39 - 1] / 2.0F;
                     var42 = Math.max(var42, var46);
                     var44 = Math.min(var44, var46);
                  }

                  if (var40 > 0) {
                     float var47 = var3[(var40 - 1) * 16 + var39] / 2.0F;
                     var42 = Math.max(var42, var47);
                     var44 = Math.min(var44, var47);
                  }

                  if (var39 < 15) {
                     float var48 = var3[var40 * 16 + var39 + 1] / 2.0F;
                     var42 = Math.max(var42, var48);
                     var44 = Math.min(var44, var48);
                  }

                  if (var40 < 15) {
                     float var49 = var3[(var40 + 1) * 16 + var39] / 2.0F;
                     var42 = Math.max(var42, var49);
                     var44 = Math.min(var44, var49);
                  }

                  if (var44 == 0.0F && var42 != 0.0F || var44 != 0.0F && var42 == 0.0F) {
                     var41 = var44 == 0.0F ? var42 : var44;
                  }
               }

               if (var41 != 0.0F) {
                  for (int var43 = 0; var43 < 3; var43++) {
                     for (int var45 = 0; var45 < 3; var45++) {
                        int var50 = (var40 * 3 + var45) * 48 + var39 * 3 + var43;
                        int var51 = var2[var50];
                        if (var41 > 0.0F) {
                           var51 = avQ.m(var51, 1.0F - 0.05F * var41);
                        } else {
                           var51 = avQ.n(var51, 1.0F - -0.05F * var41);
                        }

                        var2[var50] = var51;
                     }
                  }
               }
            }
         }

         Wrapper.getInstance().getActiveModProfile().getNewMiniMap().e(var2, var0.a, var0.b);
      }
   }

   private static boolean a(adm var0, int var1, int var2) {
      return var0.N().d(var1, var2) instanceof amx;
   }

   private static afh a(amy var0, int var1, int var2, int var3) {
      if (var1 >= 0 && var3 >= 0 && var1 <= 15 && var3 <= 15) {
         return var0.f(var1, var2, var3);
      } else {
         adm var4 = var0.p();
         var1 = var0.a * 16 + var1;
         var3 = var0.b * 16 + var3;
         if (!var4.N().a(var1 >> 16, var3 >> 16)) {
            return afi.a;
         } else {
            alz var5 = var4.getBlockState(var1, var2, var3);
            return var5.c();
         }
      }
   }
}
