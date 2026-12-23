package net.badlion.a;
import mc.*;

import java.util.List;

public class U {
   public static boolean a(blb<?> var0, pk var1) {
      if (!(var1 instanceof pr)) {
         return true;
      } else {
         pr var2 = (pr)var1;
         if (var1 instanceof bet) {
            bet var3 = (bet)var1;
            if (var0 instanceof bkt) {
               return var3.e_().equals("deadmau5") && var3.g() && !var3.ax();
            }

            if (var0 instanceof bkp) {
               return var3.a() && !var2.ax() && var3.a(wo.a);
            }

            if (var0 instanceof aPJ) {
               return abL.g(var3.getBadlionEntity());
            }
         }

         if (var0 instanceof bks) {
            zx var10 = var2.q(3);
            return var10 != null && var10.b() != null;
         } else if (var0 instanceof bky) {
            return var2.bA() != null;
         } else if (var0 instanceof bko) {
            return db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getHideStuckArrows().isFalse() && var2.bv() > 0;
         } else if (var0 instanceof bkn) {
            MC var9 = Mx.Ok().Oh().Ph();
            MC[] var4 = var9.OA();

            for (int var5 = 0; var5 < 4; var5++) {
               zx var6 = var2.q(var5);
               if (var6 != null && var6.b() instanceof yj) {
                  MC var7 = var4[var5];
                  if (var7 == null || !var7.OX()) {
                     return true;
                  }
               }
            }

            return false;
         } else if (var0 instanceof bkw) {
            return false;
         } else if (var0 instanceof blf) {
            return false;
         } else if (var2 instanceof vo && var0 instanceof bkq) {
            alz var8 = ((vo)var2).cm();
            return var8.c().t() != arm.a;
         } else if (var2 instanceof wd && var0 instanceof bli) {
            return var2.bA() != null;
         } else if (var2 instanceof ty && var0 instanceof blh) {
            return ((ty)var2).cm() != 0;
         } else if (var2 instanceof tr && var0 instanceof bkz) {
            return !var2.j_() && !var2.ax();
         } else if (var2 instanceof tt && var0 instanceof bla) {
            return ((tt)var2).cl();
         } else if (var2 instanceof tv && var0 instanceof blc) {
            return !((tv)var2).cm() && !var2.ax();
         } else {
            return var2 instanceof ua && var0 instanceof blk ? ((ua)var2).cl() && !var2.ax() : true;
         }
      }
   }

   public boolean a(UP var1) {
      List var2;
      if (var1.WI().equals(db.minecraft.UP().WI())) {
         var2 = db.getInstance().eY().bsd();
      } else {
         var2 = db.getInstance().eY().H(var1.WI());
      }

      if (var2 == null) {
         return false;
      } else {
         dF var3 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();

         for (aCU var5 : var2) {
            if (!var5.Tw()) {
               switch (var5.brv()) {
                  case CAPE:
                     if (var3.getShowCloaks().getValue() && var5.bru() > 1) {
                        return true;
                     }
                     break;
                  case WINGS:
                     if (var3.getShowWings().getValue()) {
                        return true;
                     }
                     break;
                  case SHIELD:
                     if (var3.getShowShield().getValue()) {
                        return true;
                     }
                  case ARM_BAND:
                  default:
                     break;
                  case BACK:
                  case HAT:
                  case EARS:
                  case NOSE:
                  case MOUTH:
                  case EYES:
                  case NECK:
                  case BANDANA:
                  case TAIL:
                  case MASK:
                  case BELT:
                     if (var3.getShowHats().getValue()) {
                        return true;
                     }
                     break;
                  case PET:
                     if (var3.getShowPets().getValue()) {
                        return true;
                     }
               }
            }
         }

         return false;
      }
   }

   public static boolean a(blb<?> var0, pr var1) {
      if (net.badlion.clientcommon.util.aF.cFR) {
         if (!(var0 instanceof bkn) && !(var0 instanceof bkp)) {
            zx var13 = null;
            boolean var14 = var0 instanceof bky;
            if (var14) {
               var13 = var1.bA();
            }

            boolean var15 = var0 instanceof bks;
            if (var15) {
               var13 = var1.q(3);
            }

            boolean var22 = true;
            boolean var25 = false;
            zw var17;
            if (var13 != null && (var17 = var13.b()) != null && var17 == zy.bX) {
               var22 = false;
               var25 = true;
            } else if (N.h(var13)) {
               var22 = false;
            }

            if (!var22) {
               MD var28 = Mx.Ok().Oh();
               if (var15) {
                  var28.di(true);
               } else {
                  var28.dh(true);
               }

               if (var25) {
                  Mx.Ok().Oh().dj(true);
               }

               return false;
            } else {
               return true;
            }
         } else {
            return false;
         }
      } else {
         if (K.ds) {
            if (var0 instanceof blf || var0 instanceof bkw) {
               return true;
            }

            zx var2 = null;
            boolean var3 = var0 instanceof bky;
            if (var3) {
               var2 = var1.bA();
            }

            boolean var4 = var0 instanceof bks;
            if (var4) {
               var2 = var1.q(3);
            }

            if (K.dr) {
               if (!(var0 instanceof bkn)) {
                  MD var21 = Mx.Ok().Oh();
                  zw var16;
                  if (var2 != null && (var16 = var2.b()) != null && var16 == zy.bX) {
                     Mx.Ok().Oh().dj(true);
                  }

                  if (var4) {
                     var21.di(true);
                  } else if (var3) {
                     var21.dh(true);
                  }

                  return false;
               }

               boolean var20 = true;
               MC var24 = Mx.Ok().Oh().Ph();
               MC[] var27 = var24.OA();

               for (int var29 = 0; var29 < 4; var29++) {
                  zx var31 = var1.q(var29);
                  if (var31 != null && var31.b() instanceof yj) {
                     MC var33 = var27[var29];
                     if (var33 == null || !var33.OX()) {
                        var20 = false;
                        break;
                     }
                  }
               }

               if (var20) {
                  for (int var30 = 0; var30 < 4; var30++) {
                     zx var32 = var1.q(var30);
                     if (var32 != null && var32.b() instanceof yj) {
                        MC var34 = var27[var30];
                        if (var34 != null) {
                           String var12 = var34.getTexture();
                           Mx.Ok().a(var34.Oz().Oo(), null, var12, null, false, 0.0F, Mv.values[var30]);
                        }
                     }
                  }
               }

               return var20;
            }

            if (var0 instanceof bkn) {
               MC var19 = Mx.Ok().Oh().Ph();
               MC[] var23 = var19.OA();
               boolean var26 = true;

               for (int var9 = 0; var9 < 4; var9++) {
                  zx var10 = var1.q(var9);
                  if (var10 != null && var10.b() instanceof yj) {
                     MC var11 = var23[var9];
                     if (var11 == null || !var11.OX()) {
                        var26 = false;
                        break;
                     }
                  }
               }

               return var26;
            }

            zw var5;
            if (var2 != null && (var5 = var2.b()) != null && var5 == zy.bX) {
               MD var18 = Mx.Ok().Oh();
               MC var7 = var18.Ph();
               MC var8 = var3 ? var7.OE() : var7.OF();
               return var8 != null && var8.OC();
            }

            if (N.h(var2)) {
               MD var6 = Mx.Ok().Oh();
               if (var4) {
                  var6.di(true);
               } else {
                  var6.dh(true);
               }

               return false;
            }
         }

         return false;
      }
   }

   public static void a(pr var0, MC var1) {
      if (!(var0 instanceof wn) || !((wn)var0).v()) {
         MC[] var2 = var1.OA();

         for (int var3 = 0; var3 < 4; var3++) {
            zx var4 = var0.q(var3);
            if (var4 != null && var4.b() instanceof yj) {
               MC var5 = var2[var3];
               if (var5 != null) {
                  String var6 = var5.getTexture();
                  Mx.Ok().a(var5.Oz().Oo(), null, var6, null, false, 0.0F, Mv.values[var3]);
               }
            }
         }
      }
   }

   public static void cW() {
      MD var0 = Mx.Ok().Oh();
      if (var0 != null) {
         var0.di(false);
         var0.dh(false);
         var0.dj(false);
      }
   }
}
