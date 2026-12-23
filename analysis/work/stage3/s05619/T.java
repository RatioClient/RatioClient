package net.badlion.clientcommon.util;
import mc.*;

import java.nio.Buffer;
import java.nio.IntBuffer;
import net.badlion.a.UI;
import net.badlion.a.XG;
import net.badlion.a.Xe;
import net.badlion.a.db;
import org.joml.Vector3f;
import org.lwjgl.BufferUtils;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL14;

public class T {
   public static double cDX;
   public static double cDY;
   public static double cDZ;
   private static final IntBuffer cEa = BufferUtils.createIntBuffer(3);
   private static final IntBuffer cEb = BufferUtils.createIntBuffer(3);
   public static final Xe[] cEc = new Xe[]{Xe.NORTH, Xe.SOUTH, Xe.EAST, Xe.UP, Xe.WEST, Xe.DOWN};
   public static final int[] cEd;

   public static void a(int var0, int var1, int var2, int[] var3, UI var4, int var5, IntBuffer var6, IntBuffer var7) {
      boolean var11 = db.getInstance().fr().is1_18AndUp() && db.jA.ei();
      int var8;
      int var9;
      int var10;
      if (var11) {
         Vector3f var12 = db.jA.Sk();
         int var13 = db.minecraft.getGameSettings().agq() * 100 * 16;
         float var14 = var12.x * -1.0F * var13;
         float var15 = var12.y * -1.0F * var13;
         float var16 = var12.z * -1.0F * var13;
         var8 = XG.w(var14 / 16.0);
         var9 = XG.w(var15 / 16.0);
         var10 = XG.w(var16 / 16.0);
      } else {
         float var19 = db.getInstance().getWrapper().getActiveModProfile().getAnimations().Zq();
         var8 = XG.w(var4.lO() / 16.0);
         var9 = XG.w((var4.lP() + var19) / 16.0);
         var10 = XG.w(var4.lQ() / 16.0);
         if (db.minecraft.getGameSettings().ahf() > 0) {
            var8 = XG.w(cDX / 16.0);
            var9 = XG.w(cDY / 16.0);
            var10 = XG.w(cDZ / 16.0);
         }
      }

      byte var20 = 0;
      if (var0 == var8) {
         var20 = (byte)(var20 | 1 << f(Xe.EAST));
         var20 = (byte)(var20 | 1 << f(Xe.WEST));
      } else if (var0 < var8) {
         var20 = (byte)(var20 | 1 << f(Xe.EAST));
      } else {
         var20 = (byte)(var20 | 1 << f(Xe.WEST));
      }

      if (var2 == var10) {
         var20 = (byte)(var20 | 1 << f(Xe.NORTH));
         var20 = (byte)(var20 | 1 << f(Xe.SOUTH));
      } else if (var2 > var10) {
         var20 = (byte)(var20 | 1 << f(Xe.NORTH));
      } else {
         var20 = (byte)(var20 | 1 << f(Xe.SOUTH));
      }

      if (var1 == var9) {
         var20 = (byte)(var20 | 1 << f(Xe.UP));
         var20 = (byte)(var20 | 1 << f(Xe.DOWN));
      } else if (var9 < var1) {
         var20 = (byte)(var20 | 1 << f(Xe.DOWN));
      } else {
         var20 = (byte)(var20 | 1 << f(Xe.UP));
      }

      boolean var27 = false;
      int var28 = 0;
      int var29 = 0;
      int var30 = -1;

      for (int var17 = 0; var17 < 6; var17++) {
         if ((var20 & 1 << var17) != 0) {
            if (!var27) {
               var27 = true;
               var28 = a(cEc[var17], var3);
            }

            var29 += var3[var17];
            if (var17 == 5 && var29 != 0) {
               if (var30 == -1) {
                  var30 = var6.position();
               }

               var6.put(var28 + var5);
               var7.put(var29);
            }
         } else if ((var20 & 1 << var17) == 0 && var27) {
            var27 = false;
            if (var29 != 0) {
               if (var30 == -1) {
                  var30 = var6.position();
               }

               var6.put(var28 + var5);
               var7.put(var29);
            }

            var29 = 0;
         }
      }

      int var31 = var3[var3.length - 1];
      if (var31 != 0) {
         if ((var20 & 1) != 0 && var30 != -1 && var3[0] != 0) {
            int var18 = var7.get(var30);
            var6.put(var30, var5);
            var7.put(var30, var18 + var31);
         } else {
            var6.put(var5);
            var7.put(var31);
         }
      }
   }

   public static void a(int var0, int var1, int var2, int[] var3, int var4, int var5) {
      if (var4 != 0) {
         if (db.minecraft.getGameSettings().ahf() != 0) {
            GL11.glDrawArrays(var5, 0, var4);
         } else {
            IntBuffer var6 = cEa;
            IntBuffer var7 = cEb;
            ((Buffer)var6).clear();
            ((Buffer)var7).clear();
            a(var0, var1, var2, var3, db.minecraft.Vj(), 0, var6, var7);
            ((Buffer)var6).flip();
            ((Buffer)var7).flip();
            GL14.glMultiDrawArrays(var5, var6, var7);
         }
      }
   }

   public static int f(Xe var0) {
      return var0 == null ? cEc.length : cEd[var0.ordinal()];
   }

   public static int a(Xe var0, int[] var1) {
      int var2 = 0;
      int var3 = 0;

      for (int var4 = f(var0); var3 < var4; var3++) {
         var2 += var1[var3];
      }

      return var2 + var1[var1.length - 1];
   }

   static {
      Xe[] var0 = cEc;
      int[] var1 = new int[var0.length];
      int var2 = 0;
      int var3 = var0.length;

      while (var2 < var3) {
         Xe var4 = var0[var2];
         var1[var4.ordinal()] = var2++;
      }

      cEd = var1;
   }
}
