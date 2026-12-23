package net.badlion.a;
import mc.*;

import java.nio.FloatBuffer;
import java.util.Collections;
import java.util.EnumSet;
import java.util.Set;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;

public class aS {
   private static final Set<asw> fl = Collections.unmodifiableSet(
      EnumSet.of(asw.AUCTION_HOUSE, asw.BANK, asw.BAZAAR, asw.COAL_MINE, asw.LIBRARY, asw.JERRYS_WORKSHOP, asw.VILLAGE)
   );
   private static final FloatBuffer fm = BufferUtils.createFloatBuffer(4);

   public static void G(int var0) {
      fm.put(0, (var0 >> 16 & 0xFF) / 255.0F);
      fm.put(1, (var0 >> 8 & 0xFF) / 255.0F);
      fm.put(2, (var0 & 0xFF) / 255.0F);
      fm.put(3, 1.0F);
      GL11.glTexEnv(8960, 8705, fm);
      GL11.glTexEnvi(8960, 8704, 34160);
      GL11.glTexEnvi(8960, 34161, 7681);
      GL11.glTexEnvi(8960, 34176, 34166);
      GL11.glTexEnvi(8960, 34192, 768);
      GL11.glTexEnvi(8960, 34162, 7681);
      GL11.glTexEnvi(8960, 34184, 5890);
      GL11.glTexEnvi(8960, 34200, 770);
   }

   public static void dT() {
      GL11.glTexEnvi(8960, 8704, 8448);
      GL11.glTexEnvi(8960, 34161, 8448);
      GL11.glTexEnvi(8960, 34176, 5890);
      GL11.glTexEnvi(8960, 34192, 768);
      GL11.glTexEnvi(8960, 34162, 8448);
      GL11.glTexEnvi(8960, 34184, 5890);
      GL11.glTexEnvi(8960, 34200, 770);
   }

   public static boolean a(ave var0, pk var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (!var2.isEnabled()) {
         return false;
      } else {
         asw var3 = asw.getCurrentLocation();
         boolean var4 = fl.contains(var3);
         if (!(var1 instanceof uz)) {
            if (var1 instanceof wn) {
               if (asw.isInDungeon() && var1 != var0.h) {
                  if (var2.glowingDungeonTeammates.isTrue()) {
                     aul var7 = (aul)((wn)var1).bO();
                     if (var7 != null) {
                        String var6 = avn.b(var7.e());
                        if (var6.length() >= 2) {
                           G(var0.k.b(var6.charAt(1)));
                           return true;
                        }
                     }
                  }

                  if (var2.realLividTracker.isTrue()) {
                     int var8 = ais.bhD.aIE();
                     if (var8 != -1 && var8 == var1.F()) {
                        G(ais.bhD.aIF());
                        return true;
                     }
                  }

                  return false;
               } else {
                  return false;
               }
            } else {
               return false;
            }
         } else if (var2.aCy() && (!var2.showGlowingItemsOnIsland.isFalse() || var3 != asw.ISLAND)) {
            if (var4 && z(var1)) {
               return false;
            } else {
               asF var5 = asF.fromItem(new aOO(((uz)var1).l()));
               if (var5 != null) {
                  G(var5.getColorCode().getColor());
                  return true;
               } else {
                  return false;
               }
            }
         } else {
            return false;
         }
      }
   }

   private static boolean z(pk var0) {
      for (um var2 : var0.o.a(um.class, var0.aR())) {
         if (var2.ax() && var2.p(4) != null && var2.p(4).b() == zw.a(afi.w)) {
            return true;
         }
      }

      return false;
   }
}
