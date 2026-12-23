package net.badlion.a;
import mc.*;

import java.util.List;
import net.badlion.client.Wrapper;
import org.joml.Matrix4f;

public class N {
   public static boolean dC = false;
   public static boolean dD = false;
   private static final Matrix4f dv = new Matrix4f();

   public static boolean h(zx var0) {
      if (dD) {
         return false;
      } else if (var0 != null && var0.b() != null) {
         boolean var1 = LE.Mm();
         aCX var2 = db.getInstance().eY();
         if (aEq.uuid != null
            && var0.b() != null
            && (var0.b() instanceof aay || var0.b() instanceof yt)
            && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getShowItemCosmetics().getValue()) {
            aDo var3;
            if (aEq.uuid.equals(db.minecraft.lT().getPlayerUUID())) {
               net.badlion.clientcommon.type.cosmetics.response.a var4 = var2.bsc();
               var3 = var4 == null ? null : var4.bwP();
            } else {
               var3 = (aDo)var2.bsa().getIfPresent(aEq.uuid);
            }

            if (var3 != null) {
               for (aCU var5 : var3.buE()) {
                  aNM var6 = var2.a(var5.brK());
                  if (var6 != null && var6.bHQ()) {
                     return false;
                  }
               }

               List var9;
               if (var0.b() instanceof aay) {
                  var9 = var3.f(aNH.SWORD);
               } else {
                  var9 = var3.f(aNH.BOW);
               }

               return var1 && (var9 == null || var9.isEmpty());
            }
         }

         if (var0 != null) {
            zw var7 = var0.b();
            if (var7 instanceof aax) {
               return false;
            }

            if ((var7 == zy.aD || var7 == zy.bu || var7 == zy.bH || var7 == zy.aP || var7 == zy.bz || var7 == zy.bK || var7 == zy.cb) && var0.t()) {
               return false;
            }
         }

         return var1;
      } else {
         return false;
      }
   }

   public static boolean a(zx var0, boq var1, int var2) {
      if (!Mx.Ok().Og() || !LE.Mm()) {
         return true;
      } else if (!net.badlion.clientcommon.util.aF.cFR && var0 != null) {
         Matrix4f var3 = Mx.Ok().Oh().a(dv.identity());
         if (var3 == null) {
            return true;
         } else {
            int var4 = net.badlion.clientcommon.util.aF.cGd.y >> 4 << 8 | net.badlion.clientcommon.util.aF.cGd.x >> 4;
            boolean var5 = true;
            bjh var6 = ave.A().ag();
            zw var7 = var0.b();
            afh var8 = afh.a(var7);
            if (var6.a(var0) && var8 != null && var8.m() == adf.d) {
               var5 = false;
            }

            boolean var9 = false;
            if (var0.t()) {
               var9 = true;
               dC = true;
            }

            a(var2, var4, var9, var5, var1, var0, var3);
            return false;
         }
      } else {
         return false;
      }
   }

   public static void a(int var0, int var1, boolean var2, boolean var3, boq var4, zx var5, Matrix4f var6) {
      LE var7 = db.kH;
      LE.c var8 = var7.m(var4);
      if (var8 == null) {
         net.badlion.clientcommon.util.aJ var9 = var7.Mk();
         boolean var10 = false;

         for (cq var14 : cq.n) {
            for (bgg var16 : var4.a(var14)) {
               a(var9, var16);
               var10 |= var16.b();
            }
         }

         for (bgg var23 : var4.a()) {
            a(var9, var23);
            var10 |= var23.b();
         }

         var8 = var7.b(var4, var10);
      }

      int var17 = -1;
      if (var8.Mn()) {
         net.badlion.clientcommon.util.aJ var18 = var7.Ml();
         var17 = var18.getByteBuffer().position() / 4;

         for (cq var27 : cq.n) {
            for (bgg var29 : var4.a(var27)) {
               if (var29.b()) {
                  a(var18, var5.b().a(var5, var29.c()));
               } else {
                  a(var18, var0);
               }
            }
         }

         for (bgg var25 : var4.a()) {
            if (var25.b()) {
               a(var18, var5.b().a(var5, var25.c()));
            } else {
               a(var18, var0);
            }
         }
      }

      aCN var19 = Wrapper.getInstance().getActiveModProfile().getEnchantGlint().getGlintColor(var5.b());
      var7.a(var0, var1, var2, var19, var3, var8, new Matrix4f(var6), var17);
   }

   private static void a(net.badlion.clientcommon.util.aJ var0, int var1) {
      int var2 = var1 >> 16 & 0xFF;
      int var3 = var1 >> 8 & 0xFF;
      int var4 = var1 & 0xFF;
      if (aJv.cJG) {
         var0.putInt(0xFF000000 | var4 << 16 | var3 << 8 | var2);
      } else {
         var0.putInt(var2 << 24 | var3 << 16 | var4 << 8 | 0xFF);
      }
   }

   private static void a(net.badlion.clientcommon.util.aJ var0, bgg var1) {
      int[] var2 = var1.a();

      for (int var3 = 0; var3 < 4; var3++) {
         int var4 = var3 * 7;
         int var5 = var2[var4];
         int var6 = var2[var4 + 1];
         int var7 = var2[var4 + 2];
         int var8 = var2[var4 + 4];
         int var9 = var2[var4 + 5];
         df var10 = var1.d().m();
         int var11 = (byte)(var10.n() * 127.0F) & 255;
         int var12 = (byte)(var10.o() * 127.0F) & 255;
         int var13 = (byte)(var10.p() * 127.0F) & 255;
         int var14 = var13 << 16 | var12 << 8 | var11;
         var0.ec(Float.intBitsToFloat(var5));
         var0.ec(Float.intBitsToFloat(var6));
         var0.ec(Float.intBitsToFloat(var7));
         var0.ec(Float.intBitsToFloat(var8));
         var0.ec(Float.intBitsToFloat(var9));
         var0.ec(Float.intBitsToFloat(var14));
      }
   }
}
