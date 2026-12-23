package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.BitSet;
import java.util.Collection;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import org.joml.Vector2i;
import org.joml.Vector3f;
import org.joml.Vector4f;
import org.joml.Vector4i;

public class aBr {
   public static final String[] crB = new String[]{"layer0", "layer1", "layer2", "layer3", "layer4"};

   public static void a(aBr.a var0, int var1, int var2, BitSet var3) {
      for (int var4 = 0; var4 < var1; var4++) {
         for (int var5 = 0; var5 < var2; var5++) {
            if (!var0.isTransparent(var4, var5)) {
               var3.set(ao(var1, var4, var5));
            }
         }
      }
   }

   public static BitSet a(BitSet[] var0, int var1, int var2) {
      BitSet var3 = new BitSet(var1 * var2);

      for (int var4 = 0; var4 < var1; var4++) {
         for (int var5 = 0; var5 < var2; var5++) {
            int var6 = 0;
            int var7 = ao(var1, var4, var5);

            for (BitSet var11 : var0) {
               if (var11 != null && var11.get(var7)) {
                  var6++;
               }
            }

            if (var6 > 1) {
               var3.set(var7);
            }
         }
      }

      return var3;
   }

   public static List<Vector4i> a(BitSet var0, int var1, int var2, BitSet var3) {
      BitSet var4 = new BitSet(var2 * var1);
      var4.or(var3);
      ArrayList var5 = new ArrayList();

      for (int var6 = 0; var6 < var1; var6++) {
         for (int var7 = 0; var7 < var2; var7++) {
            int var8 = ao(var1, var6, var7);
            if (var0.get(var8)) {
               if (var3.get(var8)) {
                  var5.add(new Vector4i(var6, var7, 1, 1));
               } else if (!var4.get(var8)) {
                  int var9 = 1;

                  int var10;
                  for (var10 = 1; var6 + var9 < var1; var9++) {
                     int var11 = ao(var1, var6 + var9, var7);
                     if (var4.get(var11) || !var0.get(ao(var1, var6 + var9, var7))) {
                        break;
                     }

                     var4.set(var11);
                  }

                  label67:
                  while (var7 + var10 < var2) {
                     for (int var13 = 0; var13 < var9; var13++) {
                        int var12 = ao(var1, var13 + var6, var7 + var10);
                        if (var4.get(var12) || !var0.get(ao(var1, var13 + var6, var7 + var10))) {
                           break label67;
                        }
                     }

                     for (int var14 = 0; var14 < var9; var14++) {
                        var4.set(ao(var1, var14 + var6, var7 + var10));
                     }

                     var10++;
                  }

                  var5.add(new Vector4i(var6, var7, var9, var10));
               }
            }
         }
      }

      return var5;
   }

   public static List<aBm> a(BitSet[][] var0, int var1, int var2) {
      BitSet[] var3 = new BitSet[var0.length];
      int var4 = 0;
      int var5 = 0;

      for (int var6 = var0.length; var5 < var6; var5++) {
         if (var0[var5] != null) {
            var4++;
            var3[var5] = new BitSet(var1 * var2);

            for (BitSet var10 : var0[var5]) {
               if (var3[var5] == null) {
                  var3[var5] = var10;
               } else {
                  var3[var5].or(var10);
               }
            }
         }
      }

      BitSet var27;
      if (var4 > 1) {
         var27 = a(var3, var1, var2);
      } else {
         var27 = new BitSet(var1 * var2);
      }

      ArrayList var28 = new ArrayList();
      float var29 = 16.0F / var1;
      float var30 = 16.0F / var2;
      int var31 = 0;

      for (int var32 = crB.length; var31 < var32; var31++) {
         if (var0[var31] != null) {
            List var11 = a(var3[var31], var1, var2, var27);

            for (Vector4f var14 : a(var11, var1, var2)) {
               Vector4f var15 = e(var14);
               var14.y = 16.0F - var14.y;
               var14.w = 16.0F - var14.w;
               ArrayList var16 = new ArrayList();
               aBm var17 = new aBm(new Vector3f(var14.z, var14.y, 7.5F), new Vector3f(var14.x, var14.w, 8.5F), var16);
               var16.add(new aBm.a(UA.NORTH, var31, new float[]{var15.x, var15.w, var15.z, var15.y}));
               var16.add(new aBm.a(UA.SOUTH, var31, new float[]{var15.z, var15.w, var15.x, var15.y}));
               var28.add(var17);
            }

            EnumMap var33 = new EnumMap<>(UA.class);

            for (BitSet var40 : var0[var31]) {
               Map var18 = a(var40, var1, var2);
               var18.forEach((var1x, var2x) -> var33.computeIfAbsent(var1x, var0xx -> new HashSet()).addAll(var2x));
            }

            for (Entry var37 : var33.entrySet()) {
               UA var39 = (UA)var37.getKey();

               for (Vector2i var19 : (Set)var37.getValue()) {
                  float var20;
                  float var21;
                  float var22;
                  float var23;
                  switch (var39) {
                     case EAST:
                        var20 = var19.x;
                        var22 = var20;
                        var21 = var19.y;
                        var23 = var21 + 1.0F;
                        break;
                     case WEST:
                        var20 = var19.x + 1;
                        var22 = var20;
                        var21 = var19.y;
                        var23 = var21 + 1.0F;
                        break;
                     case UP:
                        var20 = var19.x;
                        var22 = var19.x + 1;
                        var21 = var19.y;
                        var23 = var21;
                        break;
                     case DOWN:
                        var20 = var19.x;
                        var22 = var19.x + 1;
                        var21 = var19.y + 1;
                        var23 = var21;
                        break;
                     default:
                        throw new RuntimeException("Invalid direction " + var39);
                  }

                  var20 *= var29;
                  var22 *= var29;
                  var21 *= var30;
                  var23 *= var30;
                  var21 = 16.0F - var21;
                  var23 = 16.0F - var23;
                  Vector4f var24 = R(var19.x, var19.y, var1, var2);
                  var24 = e(var24);
                  ArrayList var25 = new ArrayList();
                  aBm var26 = new aBm(new Vector3f(var20, var21, 7.5F), new Vector3f(var22, var23, 8.5F), var25);
                  var25.add(new aBm.a(var39, var31, new float[]{var24.x, var24.y, var24.z, var24.w}));
                  var28.add(var26);
               }
            }
         }
      }

      return var28;
   }

   public static int ao(int var0, int var1, int var2) {
      return var2 * var0 + var1;
   }

   public static Map<UA, List<Vector2i>> a(BitSet var0, int var1, int var2) {
      ArrayList var3 = new ArrayList();
      ArrayList var4 = new ArrayList();
      ArrayList var5 = new ArrayList();
      ArrayList var6 = new ArrayList();
      int var7 = var1 - 1;
      int var8 = var2 - 1;

      for (int var9 = 0; var9 < var1; var9++) {
         for (int var10 = 0; var10 < var2; var10++) {
            if (var0.get(ao(var1, var9, var10))) {
               boolean var11 = var9 == 0 || !var0.get(ao(var1, var9 - 1, var10));
               boolean var12 = var9 == var7 || !var0.get(ao(var1, var9 + 1, var10));
               boolean var13 = var10 == 0 || !var0.get(ao(var1, var9, var10 - 1));
               boolean var14 = var10 == var8 || !var0.get(ao(var1, var9, var10 + 1));
               if (var11 || var12 || var13 || var14) {
                  Vector2i var15 = new Vector2i(var9, var10);
                  if (var11) {
                     var3.add(var15);
                  }

                  if (var12) {
                     var4.add(var15);
                  }

                  if (var13) {
                     var5.add(var15);
                  }

                  if (var14) {
                     var6.add(var15);
                  }
               }
            }
         }
      }

      EnumMap var16 = new EnumMap<>(UA.class);
      var16.put(UA.EAST, var3);
      var16.put(UA.WEST, var4);
      var16.put(UA.UP, var5);
      var16.put(UA.DOWN, var6);
      return var16;
   }

   public static List<Vector4f> a(Collection<Vector4i> var0, int var1, int var2) {
      ArrayList var3 = new ArrayList(var0.size());
      float var4 = 16.0F / var1;
      float var5 = 16.0F / var2;

      for (Vector4i var7 : var0) {
         var3.add(new Vector4f(var7.x * var4, var7.y * var5, (var7.x + var7.z) * var4, (var7.y + var7.w) * var5));
      }

      return var3;
   }

   public static Vector4f R(int var0, int var1, int var2, int var3) {
      float var4 = 16.0F / var2;
      float var5 = 16.0F / var3;
      return new Vector4f(var0 * var4, var1 * var5, (var0 + 1) * var4, (var1 + 1) * var5);
   }

   public static Vector4f e(Vector4f var0) {
      float var1 = 0.01F;
      float var2 = var0.z - var0.x;
      var2 *= var1 / var2;
      float var3 = var2 + var0.x;
      float var4 = -var2 + var0.z;
      float var5 = var0.w - var0.y;
      var5 *= var1 / var5;
      float var6 = var5 + var0.y;
      float var7 = -var5 + var0.w;
      return new Vector4f(var3, var6, var4, var7);
   }

   public interface a {
      boolean isTransparent(int var1, int var2);
   }
}
