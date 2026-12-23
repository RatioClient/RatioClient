package net.badlion.client.mods.render;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aCN;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.mods.render.f;
import net.badlion.clientcommon.util.U;
import org.apache.commons.lang3.mutable.MutableFloat;
import org.lwjgl.opengl.GL11;

@aBP
public class Hitboxes extends net.badlion.clientcommon.mods.render.b {
   public static boolean isHitBoxesEnabledForEntity(pk var0) {
      net.badlion.clientcommon.mods.render.b var1 = Wrapper.getInstance().getActiveModProfile().getHitboxes();
      if (var1.getRequireMaxDistanceForRendering().booleanValue()
         && net.badlion.clientcommon.mods.render.b.getDistanceToEntity(var0.getBadlionEntity()) > var1.getMaxDistanceForRendering().doubleValue()) {
         return false;
      } else if (var0 instanceof wn) {
         return var1.isPlayerHitboxesEnabled();
      } else if (var0 instanceof uo) {
         return var1.isItemFrameHitboxesEnabled();
      } else if (var0 instanceof uz) {
         return var1.isItemDropHitboxesEnabled();
      } else {
         if (!(var0 instanceof wv) && !(var0 instanceof ur)) {
            if (var0 instanceof wt) {
               return var1.isFireworkrocketHitboxesEnabled();
            }

            if (var0 instanceof pp) {
               return var1.isXporbHitboxesEnabled();
            }

            if (var0 instanceof vv || isMonster(var0)) {
               return var1.isMonsterHitboxesEnabled();
            }

            if (var0 instanceof ps) {
               if (!var1.isAnimalHitBoxesEnabled()) {
                  return false;
               }

               if (var0 instanceof tp) {
                  tp var2 = (tp)var0;
                  return var2.l() >= -1000;
               }
            }
         } else {
            if (!var1.isProjectileHitboxesEnabled()) {
               return false;
            }

            if (var0 instanceof wq) {
               if (!var1.isArrowHitboxesEnabled()) {
                  return false;
               }

               if ((Wrapper.getInstance().getActiveModProfile().getBetterframesConfig().getHideGroundArrows().isTrue() || var1.isHideStuckArrows())
                     && ((wq)var0).isStuck()
                  || net.badlion.clientcommon.mods.render.b.arrows.contains(((var0.s * 7.0 + var0.t) * 13.0 + var0.u) * 17.0)) {
                  if (net.badlion.clientcommon.mods.render.b.arrows.size() > 1000) {
                     net.badlion.clientcommon.mods.render.b.arrows.clear();
                  }

                  net.badlion.clientcommon.mods.render.b.arrows.add(((var0.s * 7.0 + var0.t) * 13.0 + var0.u) * 17.0);
                  return false;
               }
            } else if (var0 instanceof ws) {
               if (!(var0 instanceof xd) && !var1.isFireballHitboxesEnabled()) {
                  return false;
               }

               if (var0 instanceof xd) {
                  return var1.isWitherskullHitboxesEnabled();
               }
            } else if (var0 instanceof wx) {
               return var1.isSnowballHitboxesEnabled();
            }
         }

         return true;
      }
   }

   public static U getHitboxColorForEntity(pk var0) {
      net.badlion.clientcommon.mods.render.b var2 = Wrapper.getInstance().getActiveModProfile().getHitboxes();
      aCN var1;
      if (var0 instanceof wn) {
         var1 = var2.getPlayerHitboxColor();
      } else if (var0 instanceof uz) {
         var1 = var2.getItemDropHitboxColor();
      } else if (var0 instanceof uo) {
         var1 = var2.getItemFrameHitboxColor();
      } else if (var0 instanceof wv || var0 instanceof ur) {
         var1 = var2.getProjectileHitboxColor();
         if (var0 instanceof wq) {
            var1 = var2.getArrowHitboxColor();
         } else if (var0 instanceof ws) {
            var1 = var2.getFireballHitboxColor();
            if (var0 instanceof xd) {
               var1 = var2.getWitherskullHitboxColor();
            }
         } else if (var0 instanceof wx) {
            var1 = var2.getSnowballHitboxColor();
         }
      } else if (var0 instanceof wt) {
         var1 = var2.getFireworkrocketHitboxColor();
      } else if (var0 instanceof pp) {
         var1 = var2.getXporbHitboxColor();
      } else if (var0 instanceof vv || isMonster(var0)) {
         var1 = var2.getMonsterHitboxColor();
      } else if (var0 instanceof ps) {
         var1 = var2.getAnimalHitboxColor();
      } else {
         var1 = var2.getMainHitboxColor();
      }

      return var1.Ay();
   }

   public static float getHitboxSize(pk var0) {
      net.badlion.clientcommon.mods.render.b var2 = Wrapper.getInstance().getActiveModProfile().getHitboxes();
      MutableFloat var1;
      if (var0 instanceof wn) {
         var1 = var2.getPlayerHitboxSize();
      } else if (var0 instanceof uz) {
         var1 = var2.getItemDropHitboxSize();
      } else if (var0 instanceof uo) {
         var1 = var2.getItemFrameHitboxSize();
      } else if (var0 instanceof wv || var0 instanceof ur) {
         var1 = var2.getProjectileHitboxSize();
         if (var0 instanceof wq) {
            var1 = var2.getArrowHitboxSize();
         } else if (var0 instanceof ws) {
            var1 = var2.getFireballHitboxSize();
            if (var0 instanceof xd) {
               var1 = var2.getWitherSkullHitboxSize();
            }
         } else if (var0 instanceof wx) {
            var1 = var2.getSnowballHitboxSize();
         }
      } else if (var0 instanceof wt) {
         var1 = var2.getFireworkHitboxSize();
      } else if (var0 instanceof pp) {
         var1 = var2.getXpOrbHitboxSize();
      } else if (var0 instanceof vv || isMonster(var0)) {
         var1 = var2.getMonsterHitboxSize();
      } else if (var0 instanceof ps) {
         var1 = var2.getAnimalHitboxSize();
      } else {
         var1 = var2.getMainHitboxSize();
      }

      return var1.floatValue();
   }

   @aBP
   public static void renderHitbox(pk var0, double var1, double var3, double var5, float var7, float var8) {
      if (isHitBoxesEnabledForEntity(var0)) {
         U var9 = getHitboxColorForEntity(var0);
         db.iW.dM(false);
         db.iW.aen();
         db.iW.adW();
         db.iW.aej();
         db.iW.aea();
         GL11.glLineWidth(getHitboxSize(var0));
         aug var10 = var0.aR();
         if (var0 instanceof wr) {
            double var11 = var10.d - var10.a;
            double var13 = var10.e - var10.b;
            double var15 = var10.f - var10.c;
            aug var17 = new aug(var11 / -2.0 + var1, var13 / -2.0 + var3, var15 / -2.0 + var5, var11 / 2.0 + var1, var13 / 2.0 + var3, var15 / 2.0 + var5);
            bfr.a(var17, var9.getRed(), var9.getGreen(), var9.getBlue(), var9.getAlpha());
         } else {
            aug var18 = new aug(
               var10.a - var0.s + var1,
               var10.b - var0.t + var3,
               var10.c - var0.u + var5,
               var10.d - var0.s + var1,
               var10.e - var0.t + var3,
               var10.f - var0.u + var5
            );
            bfr.a(var18, var9.getRed(), var9.getGreen(), var9.getBlue(), var9.getAlpha());
         }

         GL11.glLineWidth(1.0F);
         f var19 = Wrapper.getInstance().getActiveModProfile().getAnimations();
         if (!var19.isEnabled() || var19.bcO().isFalse()) {
            if (var0 instanceof pr) {
               float var12 = var0.J / 2.0F;
               bfr.a(new aug(var1 - var12, var3 + var0.aS() - 0.01F, var5 - var12, var1 + var12, var3 + var0.aS() + 0.01F, var5 + var12), 255, 0, 0, 255);
            }

            bfx var20 = bfx.a();
            bfd var21 = var20.c();
            aui var14 = var0.d(var8);
            var21.a(3, bms.f);
            var21.b(var1, var3 + var0.aS(), var5).b(0, 0, 255, 255).d();
            var21.b(var1 + var14.a * 2.0, var3 + var0.aS() + var14.b * 2.0, var5 + var14.c * 2.0).b(0, 0, 255, 255).d();
            var20.b();
         }

         db.iW.aem();
         db.iW.adV();
         db.iW.aei();
         db.iW.aea();
         db.iW.dM(true);
      }
   }

   private static boolean isMonster(pk var0) {
      return var0 instanceof wb || var0 instanceof vr || var0 instanceof ug;
   }
}
