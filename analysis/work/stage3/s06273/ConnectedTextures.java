package net.optifine;
import mc.*;

import java.io.FileNotFoundException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.EnumMap;
import java.util.HashSet;
import java.util.IdentityHashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.aaR;
import net.optifine.config.Matches;
import net.optifine.model.BlockModelUtils;
import net.optifine.model.ListQuadsOverlay;
import net.optifine.render.RenderEnv;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.ResUtils;
import net.optifine.util.TileEntityUtils;

public class ConnectedTextures {
   private static Map[] spriteQuadMaps = null;
   private static Map[] spriteQuadFullMaps = null;
   private static Map[][] spriteQuadCompactMaps = (Map[][])null;
   private static ConnectedProperties[][] blockProperties = (ConnectedProperties[][])null;
   private static ConnectedProperties[][] tileProperties = (ConnectedProperties[][])null;
   private static boolean multipass = false;
   protected static final int UNKNOWN = -1;
   protected static final int Y_NEG_DOWN = 0;
   protected static final int Y_POS_UP = 1;
   protected static final int Z_NEG_NORTH = 2;
   protected static final int Z_POS_SOUTH = 3;
   protected static final int X_NEG_WEST = 4;
   protected static final int X_POS_EAST = 5;
   private static final int Y_AXIS = 0;
   private static final int Z_AXIS = 1;
   private static final int X_AXIS = 2;
   public static final alz AIR_DEFAULT_STATE = afi.a.Q();
   private static bmi emptySprite = null;
   private static final BlockDir[] SIDES_Y_NEG_DOWN = new BlockDir[]{BlockDir.WEST, BlockDir.EAST, BlockDir.NORTH, BlockDir.SOUTH};
   private static final BlockDir[] SIDES_Y_POS_UP = new BlockDir[]{BlockDir.WEST, BlockDir.EAST, BlockDir.SOUTH, BlockDir.NORTH};
   private static final BlockDir[] SIDES_Z_NEG_NORTH = new BlockDir[]{BlockDir.EAST, BlockDir.WEST, BlockDir.DOWN, BlockDir.UP};
   private static final BlockDir[] SIDES_Z_POS_SOUTH = new BlockDir[]{BlockDir.WEST, BlockDir.EAST, BlockDir.DOWN, BlockDir.UP};
   private static final BlockDir[] SIDES_X_NEG_WEST = new BlockDir[]{BlockDir.NORTH, BlockDir.SOUTH, BlockDir.DOWN, BlockDir.UP};
   private static final BlockDir[] SIDES_X_POS_EAST = new BlockDir[]{BlockDir.SOUTH, BlockDir.NORTH, BlockDir.DOWN, BlockDir.UP};
   private static final BlockDir[] SIDES_Z_NEG_NORTH_Z_AXIS = new BlockDir[]{BlockDir.WEST, BlockDir.EAST, BlockDir.UP, BlockDir.DOWN};
   private static final BlockDir[] SIDES_X_POS_EAST_X_AXIS = new BlockDir[]{BlockDir.NORTH, BlockDir.SOUTH, BlockDir.UP, BlockDir.DOWN};
   private static final BlockDir[] EDGES_Y_NEG_DOWN = new BlockDir[]{BlockDir.NORTH_EAST, BlockDir.NORTH_WEST, BlockDir.SOUTH_EAST, BlockDir.SOUTH_WEST};
   private static final BlockDir[] EDGES_Y_POS_UP = new BlockDir[]{BlockDir.SOUTH_EAST, BlockDir.SOUTH_WEST, BlockDir.NORTH_EAST, BlockDir.NORTH_WEST};
   private static final BlockDir[] EDGES_Z_NEG_NORTH = new BlockDir[]{BlockDir.DOWN_WEST, BlockDir.DOWN_EAST, BlockDir.UP_WEST, BlockDir.UP_EAST};
   private static final BlockDir[] EDGES_Z_POS_SOUTH = new BlockDir[]{BlockDir.DOWN_EAST, BlockDir.DOWN_WEST, BlockDir.UP_EAST, BlockDir.UP_WEST};
   private static final BlockDir[] EDGES_X_NEG_WEST = new BlockDir[]{BlockDir.DOWN_SOUTH, BlockDir.DOWN_NORTH, BlockDir.UP_SOUTH, BlockDir.UP_NORTH};
   private static final BlockDir[] EDGES_X_POS_EAST = new BlockDir[]{BlockDir.DOWN_NORTH, BlockDir.DOWN_SOUTH, BlockDir.UP_NORTH, BlockDir.UP_SOUTH};
   private static final BlockDir[] EDGES_Z_NEG_NORTH_Z_AXIS = new BlockDir[]{BlockDir.UP_EAST, BlockDir.UP_WEST, BlockDir.DOWN_EAST, BlockDir.DOWN_WEST};
   private static final BlockDir[] EDGES_X_POS_EAST_X_AXIS = new BlockDir[]{BlockDir.UP_SOUTH, BlockDir.UP_NORTH, BlockDir.DOWN_SOUTH, BlockDir.DOWN_NORTH};
   public static final bmi SPRITE_DEFAULT = new bmi("<default>");

   public static bgg[] getConnectedTexture(adq var0, alz var1, cj var2, bgg var3, RenderEnv var4) {
      bmi var5 = var3.getSprite();
      if (var5 == null) {
         return var4.getArrayQuadsCtm(var3);
      } else {
         afh var6 = var1.c();
         if (skipConnectedTexture(var0, var1, var2, var3, var4)) {
            var3 = getQuad(emptySprite, var3);
            return var4.getArrayQuadsCtm(var3);
         } else {
            cq var7 = var3.d();
            return getConnectedTextureMultiPass(var0, var1, var2, var7, var3, var4);
         }
      }
   }

   private static boolean skipConnectedTexture(adq var0, alz var1, cj var2, bgg var3, RenderEnv var4) {
      afh var5 = var1.c();
      if (var5 instanceof akd) {
         bmi var6 = var3.getSprite();
         if (var6.i().startsWith("minecraft:blocks/glass_pane_top")) {
            alz var14 = var0.p(var2.a(var3.d()));
            return var14 == var1;
         }
      }

      if (var5 instanceof akd) {
         cq var13 = var3.d();
         if (var13 != cq.b && var13 != cq.a) {
            return false;
         }

         if (!var3.isFaceQuad()) {
            return false;
         }

         cj var7 = var2.a(var3.d());
         alz var8 = var0.p(var7);
         if (var8.c() != var5) {
            return false;
         }

         if (var5 == afi.cH && var8.b(ajt.a) != var1.b(ajt.a)) {
            return false;
         }

         var8 = var8.c().a(var8, var0, var7);
         double var9 = var3.getMidX();
         if (var9 < 0.4) {
            if ((Boolean)var8.b(akd.P)) {
               return true;
            }
         } else if (var9 > 0.6) {
            if ((Boolean)var8.b(akd.N)) {
               return true;
            }
         } else {
            double var11 = var3.getMidZ();
            if (var11 < 0.4) {
               if ((Boolean)var8.b(akd.b)) {
                  return true;
               }
            } else {
               if (var11 <= 0.6) {
                  return true;
               }

               if ((Boolean)var8.b(akd.O)) {
                  return true;
               }
            }
         }
      }

      return false;
   }

   protected static bgg[] getQuads(bmi var0, bgg var1, RenderEnv var2) {
      if (var0 == null) {
         return null;
      } else if (var0 == SPRITE_DEFAULT) {
         return var2.getArrayQuadsCtm(var1);
      } else {
         bgg var3 = getQuad(var0, var1);
         return var2.getArrayQuadsCtm(var3);
      }
   }

   private static synchronized bgg getQuad(bmi var0, bgg var1) {
      if (spriteQuadMaps == null) {
         return var1;
      } else {
         int var2 = var0.getIndexInMap();
         if (var2 >= 0 && var2 < spriteQuadMaps.length) {
            Object var3 = spriteQuadMaps[var2];
            if (var3 == null) {
               var3 = new IdentityHashMap(1);
               spriteQuadMaps[var2] = (Map)var3;
            }

            bgg var4 = (bgg)var3.get(var1);
            if (var4 == null) {
               var4 = makeSpriteQuad(var1, var0);
               var3.put(var1, var4);
            }

            return var4;
         } else {
            return var1;
         }
      }
   }

   private static synchronized bgg getQuadFull(bmi var0, bgg var1, int var2) {
      if (spriteQuadFullMaps == null) {
         return null;
      } else if (var0 == null) {
         return null;
      } else {
         int var3 = var0.getIndexInMap();
         if (var3 >= 0 && var3 < spriteQuadFullMaps.length) {
            Object var4 = spriteQuadFullMaps[var3];
            if (var4 == null) {
               var4 = new EnumMap(cq.class);
               spriteQuadFullMaps[var3] = (Map)var4;
            }

            cq var5 = var1.d();
            bgg var6 = (bgg)var4.get(var5);
            if (var6 == null) {
               var6 = BlockModelUtils.makeBakedQuad(var5, var0, var2);
               var4.put(var5, var6);
            }

            return var6;
         } else {
            return null;
         }
      }
   }

   private static bgg makeSpriteQuad(bgg var0, bmi var1) {
      int[] var2 = (int[])var0.a().clone();
      bmi var3 = var0.getSprite();

      for (int var4 = 0; var4 < 4; var4++) {
         fixVertex(var2, var4, var3, var1);
      }

      return new bgg(var2, var0.c(), var0.d(), var1);
   }

   private static void fixVertex(int[] var0, int var1, bmi var2, bmi var3) {
      int var4 = var0.length / 4;
      int var5 = var4 * var1;
      float var6 = Float.intBitsToFloat(var0[var5 + 4]);
      float var7 = Float.intBitsToFloat(var0[var5 + 4 + 1]);
      double var8 = var2.getSpriteU16(var6);
      double var10 = var2.getSpriteV16(var7);
      var0[var5 + 4] = Float.floatToRawIntBits(var3.a(var8));
      var0[var5 + 4 + 1] = Float.floatToRawIntBits(var3.b(var10));
   }

   private static bgg[] getConnectedTextureMultiPass(adq var0, alz var1, cj var2, cq var3, bgg var4, RenderEnv var5) {
      bgg[] var6 = getConnectedTextureSingle(var0, var1, var2, var3, var4, true, 0, var5);
      if (!multipass) {
         return var6;
      } else if (var6.length == 1 && var6[0] == var4) {
         return var6;
      } else {
         List var7 = var5.getListQuadsCtmMultipass(var6);

         for (int var8 = 0; var8 < var7.size(); var8++) {
            bgg var9 = (bgg)var7.get(var8);
            bgg var10 = var9;

            for (int var11 = 0; var11 < 3; var11++) {
               bgg[] var12 = getConnectedTextureSingle(var0, var1, var2, var3, var10, false, var11 + 1, var5);
               if (var12.length != 1 || var12[0] == var10) {
                  break;
               }

               var10 = var12[0];
            }

            var7.set(var8, var10);
         }

         for (int var13 = 0; var13 < var6.length; var13++) {
            var6[var13] = (bgg)var7.get(var13);
         }

         return var6;
      }
   }

   public static bgg[] getConnectedTextureSingle(adq var0, alz var1, cj var2, cq var3, bgg var4, boolean var5, int var6, RenderEnv var7) {
      afh var8 = var1.c();
      if (!(var1 instanceof aly)) {
         return var7.getArrayQuadsCtm(var4);
      } else {
         aly var9 = (aly)var1;
         bmi var10 = var4.getSprite();
         if (tileProperties != null) {
            int var11 = var10.getIndexInMap();
            if (var11 >= 0 && var11 < tileProperties.length) {
               ConnectedProperties[] var12 = tileProperties[var11];
               if (var12 != null) {
                  int var13 = getSide(var3);

                  for (int var14 = 0; var14 < var12.length; var14++) {
                     ConnectedProperties var15 = var12[var14];
                     if (var15 != null && var15.matchesBlockId(var9.getBlockId())) {
                        bgg[] var16 = getConnectedTexture(var15, var0, var9, var2, var13, var4, var6, var7);
                        if (var16 != null) {
                           return var16;
                        }
                     }
                  }
               }
            }
         }

         if (blockProperties != null && var5) {
            int var17 = var7.getBlockId();
            if (var17 >= 0 && var17 < blockProperties.length) {
               ConnectedProperties[] var18 = blockProperties[var17];
               if (var18 != null) {
                  int var19 = getSide(var3);

                  for (int var20 = 0; var20 < var18.length; var20++) {
                     ConnectedProperties var21 = var18[var20];
                     if (var21 != null && var21.matchesIcon(var10)) {
                        bgg[] var22 = getConnectedTexture(var21, var0, var9, var2, var19, var4, var6, var7);
                        if (var22 != null) {
                           return var22;
                        }
                     }
                  }
               }
            }
         }

         return var7.getArrayQuadsCtm(var4);
      }
   }

   public static int getSide(cq var0) {
      if (var0 == null) {
         return -1;
      } else {
         switch (var0) {
            case a:
               return 0;
            case b:
               return 1;
            case f:
               return 5;
            case e:
               return 4;
            case c:
               return 2;
            case d:
               return 3;
            default:
               return -1;
         }
      }
   }

   private static cq getFacing(int var0) {
      switch (var0) {
         case 0:
            return cq.a;
         case 1:
            return cq.b;
         case 2:
            return cq.c;
         case 3:
            return cq.d;
         case 4:
            return cq.e;
         case 5:
            return cq.f;
         default:
            return cq.b;
      }
   }

   private static bgg[] getConnectedTexture(ConnectedProperties var0, adq var1, aly var2, cj var3, int var4, bgg var5, int var6, RenderEnv var7) {
      int var8 = 0;
      int var9 = var2.getMetadata();
      int var10 = var9;
      afh var11 = var2.c();
      if (var11 instanceof ajg) {
         var8 = getWoodAxis(var4, var9);
         if (var0.getMetadataMax() <= 3) {
            var10 = var9 & 3;
         }
      }

      if (var11 instanceof aiw) {
         var8 = getQuartzAxis(var4, var9);
         if (var0.getMetadataMax() <= 2 && var10 > 2) {
            var10 = 2;
         }
      }

      if (!var0.matchesBlock(var2.getBlockId(), var10)) {
         return null;
      } else {
         if (var4 >= 0 && var0.faces != 63) {
            int var12 = var4;
            if (var8 != 0) {
               var12 = fixSideByAxis(var4, var8);
            }

            if ((1 << var12 & var0.faces) == 0) {
               return null;
            }
         }

         int var14 = var3.o();
         if (var0.heights != null && !var0.heights.isInRange(var14)) {
            return null;
         } else {
            if (var0.biomes != null) {
               ady var13 = var1.b(var3);
               if (!var0.matchesBiome(var13)) {
                  return null;
               }
            }

            if (var0.nbtName != null) {
               String var15 = TileEntityUtils.getTileEntityName(var1, var3);
               if (!var0.nbtName.matchesValue(var15)) {
                  return null;
               }
            }

            bmi var16 = var5.getSprite();
            switch (var0.method) {
               case 1:
                  return getQuads(getConnectedTextureCtm(var0, var1, var2, var3, var8, var4, var16, var9, var7), var5, var7);
               case 2:
                  return getQuads(getConnectedTextureHorizontal(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
               case 3:
                  return getQuads(getConnectedTextureTop(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
               case 4:
                  return getQuads(getConnectedTextureRandom(var0, var1, var2, var3, var4), var5, var7);
               case 5:
                  return getQuads(getConnectedTextureRepeat(var0, var3, var4), var5, var7);
               case 6:
                  return getQuads(getConnectedTextureVertical(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
               case 7:
                  return getQuads(getConnectedTextureFixed(var0), var5, var7);
               case 8:
                  return getQuads(getConnectedTextureHorizontalVertical(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
               case 9:
                  return getQuads(getConnectedTextureVerticalHorizontal(var0, var1, var2, var3, var8, var4, var16, var9), var5, var7);
               case 10:
                  if (var6 == 0) {
                     return getConnectedTextureCtmCompact(var0, var1, var2, var3, var8, var4, var5, var9, var7);
                  }
               default:
                  return null;
               case 11:
                  return getConnectedTextureOverlay(var0, var1, var2, var3, var8, var4, var5, var9, var7);
               case 12:
                  return getConnectedTextureOverlayFixed(var0, var5, var7);
               case 13:
                  return getConnectedTextureOverlayRandom(var0, var1, var2, var3, var4, var5, var7);
               case 14:
                  return getConnectedTextureOverlayRepeat(var0, var3, var4, var5, var7);
               case 15:
                  return getConnectedTextureOverlayCtm(var0, var1, var2, var3, var8, var4, var5, var9, var7);
            }
         }
      }
   }

   private static int fixSideByAxis(int var0, int var1) {
      switch (var1) {
         case 0:
            return var0;
         case 1:
            switch (var0) {
               case 0:
                  return 2;
               case 1:
                  return 3;
               case 2:
                  return 1;
               case 3:
                  return 0;
               default:
                  return var0;
            }
         case 2:
            switch (var0) {
               case 0:
                  return 4;
               case 1:
                  return 5;
               case 2:
               case 3:
               default:
                  return var0;
               case 4:
                  return 1;
               case 5:
                  return 0;
            }
         default:
            return var0;
      }
   }

   private static int getWoodAxis(int var0, int var1) {
      int var2 = (var1 & 12) >> 2;
      switch (var2) {
         case 1:
            return 2;
         case 2:
            return 1;
         default:
            return 0;
      }
   }

   private static int getQuartzAxis(int var0, int var1) {
      switch (var1) {
         case 3:
            return 2;
         case 4:
            return 1;
         default:
            return 0;
      }
   }

   private static bmi getConnectedTextureRandom(ConnectedProperties var0, adq var1, aly var2, cj var3, int var4) {
      if (var0.tileIcons.length == 1) {
         return var0.tileIcons[0];
      } else {
         int var5 = var4 / var0.symmetry * var0.symmetry;
         if (var0.linked) {
            cj var6 = var3.b();

            for (alz var7 = var1.p(var6); var7.c() == var2.c(); var7 = var1.p(var6)) {
               var3 = var6;
               var6 = var6.b();
               if (var6.o() < 0) {
                  break;
               }
            }
         }

         int var11 = Config.getRandom(var3, var5) & 2147483647;

         for (int var12 = 0; var12 < var0.randomLoops; var12++) {
            var11 = Config.intHash(var11);
         }

         int var13 = 0;
         if (var0.weights == null) {
            var13 = var11 % var0.tileIcons.length;
         } else {
            int var8 = var11 % var0.sumAllWeights;
            int[] var9 = var0.sumWeights;

            for (int var10 = 0; var10 < var9.length; var10++) {
               if (var8 < var9[var10]) {
                  var13 = var10;
                  break;
               }
            }
         }

         return var0.tileIcons[var13];
      }
   }

   private static bmi getConnectedTextureFixed(ConnectedProperties var0) {
      return var0.tileIcons[0];
   }

   private static bmi getConnectedTextureRepeat(ConnectedProperties var0, cj var1, int var2) {
      if (var0.tileIcons.length == 1) {
         return var0.tileIcons[0];
      } else {
         int var3 = var1.n();
         int var4 = var1.o();
         int var5 = var1.p();
         int var6 = 0;
         int var7 = 0;
         switch (var2) {
            case 0:
               var6 = var3;
               var7 = -var5 - 1;
               break;
            case 1:
               var6 = var3;
               var7 = var5;
               break;
            case 2:
               var6 = -var3 - 1;
               var7 = -var4;
               break;
            case 3:
               var6 = var3;
               var7 = -var4;
               break;
            case 4:
               var6 = var5;
               var7 = -var4;
               break;
            case 5:
               var6 = -var5 - 1;
               var7 = -var4;
         }

         var6 %= var0.width;
         var7 %= var0.height;
         if (var6 < 0) {
            var6 += var0.width;
         }

         if (var7 < 0) {
            var7 += var0.height;
         }

         int var8 = var7 * var0.width + var6;
         return var0.tileIcons[var8];
      }
   }

   private static bmi getConnectedTextureCtm(ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, int var5, bmi var6, int var7, RenderEnv var8) {
      int var9 = getConnectedTextureCtmIndex(var0, var1, var2, var3, var4, var5, var6, var7, var8);
      return var0.tileIcons[var9];
   }

   private static synchronized bgg[] getConnectedTextureCtmCompact(
      ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, int var5, bgg var6, int var7, RenderEnv var8
   ) {
      bmi var9 = var6.getSprite();
      int var10 = getConnectedTextureCtmIndex(var0, var1, var2, var3, var4, var5, var9, var7, var8);
      return ConnectedTexturesCompact.getConnectedTextureCtmCompact(var10, var0, var5, var6, var8);
   }

   private static bgg[] getConnectedTextureOverlay(
      ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, int var5, bgg var6, int var7, RenderEnv var8
   ) {
      if (!var6.isFullQuad()) {
         return null;
      } else {
         bmi var9 = var6.getSprite();
         BlockDir[] var10 = getSideDirections(var5, var4);
         boolean[] var11 = var8.getBorderFlags();

         for (int var12 = 0; var12 < 4; var12++) {
            var11[var12] = isNeighbourOverlay(var0, var1, var2, var10[var12].offset(var3), var5, var9, var7);
         }

         ListQuadsOverlay var22 = var8.getListQuadsOverlay(var0.layer);

         Object var13;
         try {
            if (!var11[0] || !var11[1] || !var11[2] || !var11[3]) {
               if (var11[0] && var11[1] && var11[2]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[5], var6, var0.tintIndex), var0.tintBlockState);
                  var13 = null;
                  return (bgg[])var13;
               }

               if (var11[0] && var11[2] && var11[3]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[6], var6, var0.tintIndex), var0.tintBlockState);
                  var13 = null;
                  return (bgg[])var13;
               }

               if (var11[1] && var11[2] && var11[3]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[12], var6, var0.tintIndex), var0.tintBlockState);
                  var13 = null;
                  return (bgg[])var13;
               }

               if (var11[0] && var11[1] && var11[3]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[13], var6, var0.tintIndex), var0.tintBlockState);
                  var13 = null;
                  return (bgg[])var13;
               }

               BlockDir[] var14 = getEdgeDirections(var5, var4);
               boolean[] var15 = var8.getBorderFlags2();

               for (int var16 = 0; var16 < 4; var16++) {
                  var15[var16] = isNeighbourOverlay(var0, var1, var2, var14[var16].offset(var3), var5, var9, var7);
               }

               if (var11[1] && var11[2]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[3], var6, var0.tintIndex), var0.tintBlockState);
                  if (var15[3]) {
                     var22.addQuad(getQuadFull(var0.tileIcons[16], var6, var0.tintIndex), var0.tintBlockState);
                  }

                  Object var35 = null;
                  return (bgg[])var35;
               }

               if (var11[0] && var11[2]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[4], var6, var0.tintIndex), var0.tintBlockState);
                  if (var15[2]) {
                     var22.addQuad(getQuadFull(var0.tileIcons[14], var6, var0.tintIndex), var0.tintBlockState);
                  }

                  Object var34 = null;
                  return (bgg[])var34;
               }

               if (var11[1] && var11[3]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[10], var6, var0.tintIndex), var0.tintBlockState);
                  if (var15[1]) {
                     var22.addQuad(getQuadFull(var0.tileIcons[2], var6, var0.tintIndex), var0.tintBlockState);
                  }

                  Object var33 = null;
                  return (bgg[])var33;
               }

               if (var11[0] && var11[3]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[11], var6, var0.tintIndex), var0.tintBlockState);
                  if (var15[0]) {
                     var22.addQuad(getQuadFull(var0.tileIcons[0], var6, var0.tintIndex), var0.tintBlockState);
                  }

                  Object var32 = null;
                  return (bgg[])var32;
               }

               boolean[] var31 = var8.getBorderFlags3();

               for (int var17 = 0; var17 < 4; var17++) {
                  var31[var17] = isNeighbourMatching(var0, var1, var2, var10[var17].offset(var3), var5, var9, var7);
               }

               if (var11[0]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[9], var6, var0.tintIndex), var0.tintBlockState);
               }

               if (var11[1]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[7], var6, var0.tintIndex), var0.tintBlockState);
               }

               if (var11[2]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[1], var6, var0.tintIndex), var0.tintBlockState);
               }

               if (var11[3]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[15], var6, var0.tintIndex), var0.tintBlockState);
               }

               if (var15[0] && (var31[1] || var31[2]) && !var11[1] && !var11[2]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[0], var6, var0.tintIndex), var0.tintBlockState);
               }

               if (var15[1] && (var31[0] || var31[2]) && !var11[0] && !var11[2]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[2], var6, var0.tintIndex), var0.tintBlockState);
               }

               if (var15[2] && (var31[1] || var31[3]) && !var11[1] && !var11[3]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[14], var6, var0.tintIndex), var0.tintBlockState);
               }

               if (var15[3] && (var31[0] || var31[3]) && !var11[0] && !var11[3]) {
                  var22.addQuad(getQuadFull(var0.tileIcons[16], var6, var0.tintIndex), var0.tintBlockState);
               }

               Object var36 = null;
               return (bgg[])var36;
            }

            var22.addQuad(getQuadFull(var0.tileIcons[8], var6, var0.tintIndex), var0.tintBlockState);
            var13 = null;
         } finally {
            if (var22.size() > 0) {
               var8.setOverlaysRendered(true);
            }
         }

         return (bgg[])var13;
      }
   }

   private static bgg[] getConnectedTextureOverlayFixed(ConnectedProperties var0, bgg var1, RenderEnv var2) {
      if (!var1.isFullQuad()) {
         return null;
      } else {
         ListQuadsOverlay var3 = var2.getListQuadsOverlay(var0.layer);

         Object var4;
         try {
            bmi var5 = getConnectedTextureFixed(var0);
            if (var5 != null) {
               var3.addQuad(getQuadFull(var5, var1, var0.tintIndex), var0.tintBlockState);
            }

            var4 = null;
         } finally {
            if (var3.size() > 0) {
               var2.setOverlaysRendered(true);
            }
         }

         return (bgg[])var4;
      }
   }

   private static bgg[] getConnectedTextureOverlayRandom(ConnectedProperties var0, adq var1, aly var2, cj var3, int var4, bgg var5, RenderEnv var6) {
      if (!var5.isFullQuad()) {
         return null;
      } else {
         ListQuadsOverlay var7 = var6.getListQuadsOverlay(var0.layer);

         Object var8;
         try {
            bmi var9 = getConnectedTextureRandom(var0, var1, var2, var3, var4);
            if (var9 != null) {
               var7.addQuad(getQuadFull(var9, var5, var0.tintIndex), var0.tintBlockState);
            }

            var8 = null;
         } finally {
            if (var7.size() > 0) {
               var6.setOverlaysRendered(true);
            }
         }

         return (bgg[])var8;
      }
   }

   private static bgg[] getConnectedTextureOverlayRepeat(ConnectedProperties var0, cj var1, int var2, bgg var3, RenderEnv var4) {
      if (!var3.isFullQuad()) {
         return null;
      } else {
         ListQuadsOverlay var5 = var4.getListQuadsOverlay(var0.layer);

         Object var6;
         try {
            bmi var7 = getConnectedTextureRepeat(var0, var1, var2);
            if (var7 != null) {
               var5.addQuad(getQuadFull(var7, var3, var0.tintIndex), var0.tintBlockState);
            }

            var6 = null;
         } finally {
            if (var5.size() > 0) {
               var4.setOverlaysRendered(true);
            }
         }

         return (bgg[])var6;
      }
   }

   private static bgg[] getConnectedTextureOverlayCtm(
      ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, int var5, bgg var6, int var7, RenderEnv var8
   ) {
      if (!var6.isFullQuad()) {
         return null;
      } else {
         ListQuadsOverlay var9 = var8.getListQuadsOverlay(var0.layer);

         Object var10;
         try {
            bmi var11 = getConnectedTextureCtm(var0, var1, var2, var3, var4, var5, var6.getSprite(), var7, var8);
            if (var11 != null) {
               var9.addQuad(getQuadFull(var11, var6, var0.tintIndex), var0.tintBlockState);
            }

            var10 = null;
         } finally {
            if (var9.size() > 0) {
               var8.setOverlaysRendered(true);
            }
         }

         return (bgg[])var10;
      }
   }

   private static BlockDir[] getSideDirections(int var0, int var1) {
      switch (var0) {
         case 0:
            return SIDES_Y_NEG_DOWN;
         case 1:
            return SIDES_Y_POS_UP;
         case 2:
            if (var1 == 1) {
               return SIDES_Z_NEG_NORTH_Z_AXIS;
            }

            return SIDES_Z_NEG_NORTH;
         case 3:
            return SIDES_Z_POS_SOUTH;
         case 4:
            return SIDES_X_NEG_WEST;
         case 5:
            if (var1 == 2) {
               return SIDES_X_POS_EAST_X_AXIS;
            }

            return SIDES_X_POS_EAST;
         default:
            throw new IllegalArgumentException("Unknown side: " + var0);
      }
   }

   private static BlockDir[] getEdgeDirections(int var0, int var1) {
      switch (var0) {
         case 0:
            return EDGES_Y_NEG_DOWN;
         case 1:
            return EDGES_Y_POS_UP;
         case 2:
            if (var1 == 1) {
               return EDGES_Z_NEG_NORTH_Z_AXIS;
            }

            return EDGES_Z_NEG_NORTH;
         case 3:
            return EDGES_Z_POS_SOUTH;
         case 4:
            return EDGES_X_NEG_WEST;
         case 5:
            if (var1 == 2) {
               return EDGES_X_POS_EAST_X_AXIS;
            }

            return EDGES_X_POS_EAST;
         default:
            throw new IllegalArgumentException("Unknown side: " + var0);
      }
   }

   protected static Map[][] getSpriteQuadCompactMaps() {
      return spriteQuadCompactMaps;
   }

   private static int getConnectedTextureCtmIndex(ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, int var5, bmi var6, int var7, RenderEnv var8) {
      boolean[] var9 = var8.getBorderFlags();
      switch (var5) {
         case 0:
            var9[0] = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
            var9[1] = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
            var9[2] = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
            var9[3] = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
            if (var0.innerSeams) {
               cj var16 = var3.b();
               var9[0] = var9[0] && !isNeighbour(var0, var1, var2, var16.e(), var5, var6, var7);
               var9[1] = var9[1] && !isNeighbour(var0, var1, var2, var16.f(), var5, var6, var7);
               var9[2] = var9[2] && !isNeighbour(var0, var1, var2, var16.c(), var5, var6, var7);
               var9[3] = var9[3] && !isNeighbour(var0, var1, var2, var16.d(), var5, var6, var7);
            }
            break;
         case 1:
            var9[0] = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
            var9[1] = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
            var9[2] = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
            var9[3] = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
            if (var0.innerSeams) {
               cj var15 = var3.a();
               var9[0] = var9[0] && !isNeighbour(var0, var1, var2, var15.e(), var5, var6, var7);
               var9[1] = var9[1] && !isNeighbour(var0, var1, var2, var15.f(), var5, var6, var7);
               var9[2] = var9[2] && !isNeighbour(var0, var1, var2, var15.d(), var5, var6, var7);
               var9[3] = var9[3] && !isNeighbour(var0, var1, var2, var15.c(), var5, var6, var7);
            }
            break;
         case 2:
            var9[0] = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
            var9[1] = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
            var9[2] = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
            var9[3] = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
            if (var0.innerSeams) {
               cj var14 = var3.c();
               var9[0] = var9[0] && !isNeighbour(var0, var1, var2, var14.f(), var5, var6, var7);
               var9[1] = var9[1] && !isNeighbour(var0, var1, var2, var14.e(), var5, var6, var7);
               var9[2] = var9[2] && !isNeighbour(var0, var1, var2, var14.b(), var5, var6, var7);
               var9[3] = var9[3] && !isNeighbour(var0, var1, var2, var14.a(), var5, var6, var7);
            }

            if (var4 == 1) {
               switchValues(0, 1, var9);
               switchValues(2, 3, var9);
            }
            break;
         case 3:
            var9[0] = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
            var9[1] = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
            var9[2] = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
            var9[3] = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
            if (var0.innerSeams) {
               cj var13 = var3.d();
               var9[0] = var9[0] && !isNeighbour(var0, var1, var2, var13.e(), var5, var6, var7);
               var9[1] = var9[1] && !isNeighbour(var0, var1, var2, var13.f(), var5, var6, var7);
               var9[2] = var9[2] && !isNeighbour(var0, var1, var2, var13.b(), var5, var6, var7);
               var9[3] = var9[3] && !isNeighbour(var0, var1, var2, var13.a(), var5, var6, var7);
            }
            break;
         case 4:
            var9[0] = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
            var9[1] = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
            var9[2] = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
            var9[3] = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
            if (var0.innerSeams) {
               cj var12 = var3.e();
               var9[0] = var9[0] && !isNeighbour(var0, var1, var2, var12.c(), var5, var6, var7);
               var9[1] = var9[1] && !isNeighbour(var0, var1, var2, var12.d(), var5, var6, var7);
               var9[2] = var9[2] && !isNeighbour(var0, var1, var2, var12.b(), var5, var6, var7);
               var9[3] = var9[3] && !isNeighbour(var0, var1, var2, var12.a(), var5, var6, var7);
            }
            break;
         case 5:
            var9[0] = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
            var9[1] = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
            var9[2] = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
            var9[3] = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
            if (var0.innerSeams) {
               cj var10 = var3.f();
               var9[0] = var9[0] && !isNeighbour(var0, var1, var2, var10.d(), var5, var6, var7);
               var9[1] = var9[1] && !isNeighbour(var0, var1, var2, var10.c(), var5, var6, var7);
               var9[2] = var9[2] && !isNeighbour(var0, var1, var2, var10.b(), var5, var6, var7);
               var9[3] = var9[3] && !isNeighbour(var0, var1, var2, var10.a(), var5, var6, var7);
            }

            if (var4 == 2) {
               switchValues(0, 1, var9);
               switchValues(2, 3, var9);
            }
      }

      byte var17 = 0;
      if (var9[0] & !var9[1] & !var9[2] & !var9[3]) {
         var17 = 3;
      } else if (!var9[0] & var9[1] & !var9[2] & !var9[3]) {
         var17 = 1;
      } else if (!var9[0] & !var9[1] & var9[2] & !var9[3]) {
         var17 = 12;
      } else if (!var9[0] & !var9[1] & !var9[2] & var9[3]) {
         var17 = 36;
      } else if (var9[0] & var9[1] & !var9[2] & !var9[3]) {
         var17 = 2;
      } else if (!var9[0] & !var9[1] & var9[2] & var9[3]) {
         var17 = 24;
      } else if (var9[0] & !var9[1] & var9[2] & !var9[3]) {
         var17 = 15;
      } else if (var9[0] & !var9[1] & !var9[2] & var9[3]) {
         var17 = 39;
      } else if (!var9[0] & var9[1] & var9[2] & !var9[3]) {
         var17 = 13;
      } else if (!var9[0] & var9[1] & !var9[2] & var9[3]) {
         var17 = 37;
      } else if (!var9[0] & var9[1] & var9[2] & var9[3]) {
         var17 = 25;
      } else if (var9[0] & !var9[1] & var9[2] & var9[3]) {
         var17 = 27;
      } else if (var9[0] & var9[1] & !var9[2] & var9[3]) {
         var17 = 38;
      } else if (var9[0] & var9[1] & var9[2] & !var9[3]) {
         var17 = 14;
      } else if (var9[0] & var9[1] & var9[2] & var9[3]) {
         var17 = 26;
      }

      if (var17 == 0) {
         return var17;
      } else if (!Config.isConnectedTexturesFancy()) {
         return var17;
      } else {
         switch (var5) {
            case 0:
               var9[0] = !isNeighbour(var0, var1, var2, var3.f().c(), var5, var6, var7);
               var9[1] = !isNeighbour(var0, var1, var2, var3.e().c(), var5, var6, var7);
               var9[2] = !isNeighbour(var0, var1, var2, var3.f().d(), var5, var6, var7);
               var9[3] = !isNeighbour(var0, var1, var2, var3.e().d(), var5, var6, var7);
               if (var0.innerSeams) {
                  cj var22 = var3.b();
                  var9[0] = var9[0] || isNeighbour(var0, var1, var2, var22.f().c(), var5, var6, var7);
                  var9[1] = var9[1] || isNeighbour(var0, var1, var2, var22.e().c(), var5, var6, var7);
                  var9[2] = var9[2] || isNeighbour(var0, var1, var2, var22.f().d(), var5, var6, var7);
                  var9[3] = var9[3] || isNeighbour(var0, var1, var2, var22.e().d(), var5, var6, var7);
               }
               break;
            case 1:
               var9[0] = !isNeighbour(var0, var1, var2, var3.f().d(), var5, var6, var7);
               var9[1] = !isNeighbour(var0, var1, var2, var3.e().d(), var5, var6, var7);
               var9[2] = !isNeighbour(var0, var1, var2, var3.f().c(), var5, var6, var7);
               var9[3] = !isNeighbour(var0, var1, var2, var3.e().c(), var5, var6, var7);
               if (var0.innerSeams) {
                  cj var21 = var3.a();
                  var9[0] = var9[0] || isNeighbour(var0, var1, var2, var21.f().d(), var5, var6, var7);
                  var9[1] = var9[1] || isNeighbour(var0, var1, var2, var21.e().d(), var5, var6, var7);
                  var9[2] = var9[2] || isNeighbour(var0, var1, var2, var21.f().c(), var5, var6, var7);
                  var9[3] = var9[3] || isNeighbour(var0, var1, var2, var21.e().c(), var5, var6, var7);
               }
               break;
            case 2:
               var9[0] = !isNeighbour(var0, var1, var2, var3.e().b(), var5, var6, var7);
               var9[1] = !isNeighbour(var0, var1, var2, var3.f().b(), var5, var6, var7);
               var9[2] = !isNeighbour(var0, var1, var2, var3.e().a(), var5, var6, var7);
               var9[3] = !isNeighbour(var0, var1, var2, var3.f().a(), var5, var6, var7);
               if (var0.innerSeams) {
                  cj var20 = var3.c();
                  var9[0] = var9[0] || isNeighbour(var0, var1, var2, var20.e().b(), var5, var6, var7);
                  var9[1] = var9[1] || isNeighbour(var0, var1, var2, var20.f().b(), var5, var6, var7);
                  var9[2] = var9[2] || isNeighbour(var0, var1, var2, var20.e().a(), var5, var6, var7);
                  var9[3] = var9[3] || isNeighbour(var0, var1, var2, var20.f().a(), var5, var6, var7);
               }

               if (var4 == 1) {
                  switchValues(0, 3, var9);
                  switchValues(1, 2, var9);
               }
               break;
            case 3:
               var9[0] = !isNeighbour(var0, var1, var2, var3.f().b(), var5, var6, var7);
               var9[1] = !isNeighbour(var0, var1, var2, var3.e().b(), var5, var6, var7);
               var9[2] = !isNeighbour(var0, var1, var2, var3.f().a(), var5, var6, var7);
               var9[3] = !isNeighbour(var0, var1, var2, var3.e().a(), var5, var6, var7);
               if (var0.innerSeams) {
                  cj var19 = var3.d();
                  var9[0] = var9[0] || isNeighbour(var0, var1, var2, var19.f().b(), var5, var6, var7);
                  var9[1] = var9[1] || isNeighbour(var0, var1, var2, var19.e().b(), var5, var6, var7);
                  var9[2] = var9[2] || isNeighbour(var0, var1, var2, var19.f().a(), var5, var6, var7);
                  var9[3] = var9[3] || isNeighbour(var0, var1, var2, var19.e().a(), var5, var6, var7);
               }
               break;
            case 4:
               var9[0] = !isNeighbour(var0, var1, var2, var3.b().d(), var5, var6, var7);
               var9[1] = !isNeighbour(var0, var1, var2, var3.b().c(), var5, var6, var7);
               var9[2] = !isNeighbour(var0, var1, var2, var3.a().d(), var5, var6, var7);
               var9[3] = !isNeighbour(var0, var1, var2, var3.a().c(), var5, var6, var7);
               if (var0.innerSeams) {
                  cj var18 = var3.e();
                  var9[0] = var9[0] || isNeighbour(var0, var1, var2, var18.b().d(), var5, var6, var7);
                  var9[1] = var9[1] || isNeighbour(var0, var1, var2, var18.b().c(), var5, var6, var7);
                  var9[2] = var9[2] || isNeighbour(var0, var1, var2, var18.a().d(), var5, var6, var7);
                  var9[3] = var9[3] || isNeighbour(var0, var1, var2, var18.a().c(), var5, var6, var7);
               }
               break;
            case 5:
               var9[0] = !isNeighbour(var0, var1, var2, var3.b().c(), var5, var6, var7);
               var9[1] = !isNeighbour(var0, var1, var2, var3.b().d(), var5, var6, var7);
               var9[2] = !isNeighbour(var0, var1, var2, var3.a().c(), var5, var6, var7);
               var9[3] = !isNeighbour(var0, var1, var2, var3.a().d(), var5, var6, var7);
               if (var0.innerSeams) {
                  cj var11 = var3.f();
                  var9[0] = var9[0] || isNeighbour(var0, var1, var2, var11.b().c(), var5, var6, var7);
                  var9[1] = var9[1] || isNeighbour(var0, var1, var2, var11.b().d(), var5, var6, var7);
                  var9[2] = var9[2] || isNeighbour(var0, var1, var2, var11.a().c(), var5, var6, var7);
                  var9[3] = var9[3] || isNeighbour(var0, var1, var2, var11.a().d(), var5, var6, var7);
               }

               if (var4 == 2) {
                  switchValues(0, 3, var9);
                  switchValues(1, 2, var9);
               }
         }

         if (var17 == 13 && var9[0]) {
            var17 = 4;
         } else if (var17 == 15 && var9[1]) {
            var17 = 5;
         } else if (var17 == 37 && var9[2]) {
            var17 = 16;
         } else if (var17 == 39 && var9[3]) {
            var17 = 17;
         } else if (var17 == 14 && var9[0] && var9[1]) {
            var17 = 7;
         } else if (var17 == 25 && var9[0] && var9[2]) {
            var17 = 6;
         } else if (var17 == 27 && var9[3] && var9[1]) {
            var17 = 19;
         } else if (var17 == 38 && var9[3] && var9[2]) {
            var17 = 18;
         } else if (var17 == 14 && !var9[0] && var9[1]) {
            var17 = 31;
         } else if (var17 == 25 && var9[0] && !var9[2]) {
            var17 = 30;
         } else if (var17 == 27 && !var9[3] && var9[1]) {
            var17 = 41;
         } else if (var17 == 38 && var9[3] && !var9[2]) {
            var17 = 40;
         } else if (var17 == 14 && var9[0] && !var9[1]) {
            var17 = 29;
         } else if (var17 == 25 && !var9[0] && var9[2]) {
            var17 = 28;
         } else if (var17 == 27 && var9[3] && !var9[1]) {
            var17 = 43;
         } else if (var17 == 38 && !var9[3] && var9[2]) {
            var17 = 42;
         } else if (var17 == 26 && var9[0] && var9[1] && var9[2] && var9[3]) {
            var17 = 46;
         } else if (var17 == 26 && !var9[0] && var9[1] && var9[2] && var9[3]) {
            var17 = 9;
         } else if (var17 == 26 && var9[0] && !var9[1] && var9[2] && var9[3]) {
            var17 = 21;
         } else if (var17 == 26 && var9[0] && var9[1] && !var9[2] && var9[3]) {
            var17 = 8;
         } else if (var17 == 26 && var9[0] && var9[1] && var9[2] && !var9[3]) {
            var17 = 20;
         } else if (var17 == 26 && var9[0] && var9[1] && !var9[2] && !var9[3]) {
            var17 = 11;
         } else if (var17 == 26 && !var9[0] && !var9[1] && var9[2] && var9[3]) {
            var17 = 22;
         } else if (var17 == 26 && !var9[0] && var9[1] && !var9[2] && var9[3]) {
            var17 = 23;
         } else if (var17 == 26 && var9[0] && !var9[1] && var9[2] && !var9[3]) {
            var17 = 10;
         } else if (var17 == 26 && var9[0] && !var9[1] && !var9[2] && var9[3]) {
            var17 = 34;
         } else if (var17 == 26 && !var9[0] && var9[1] && var9[2] && !var9[3]) {
            var17 = 35;
         } else if (var17 == 26 && var9[0] && !var9[1] && !var9[2] && !var9[3]) {
            var17 = 32;
         } else if (var17 == 26 && !var9[0] && var9[1] && !var9[2] && !var9[3]) {
            var17 = 33;
         } else if (var17 == 26 && !var9[0] && !var9[1] && var9[2] && !var9[3]) {
            var17 = 44;
         } else if (var17 == 26 && !var9[0] && !var9[1] && !var9[2] && var9[3]) {
            var17 = 45;
         }

         return var17;
      }
   }

   private static void switchValues(int var0, int var1, boolean[] var2) {
      boolean var3 = var2[var0];
      var2[var0] = var2[var1];
      var2[var1] = var3;
   }

   private static boolean isNeighbourOverlay(ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, bmi var5, int var6) {
      alz var7 = var1.p(var3);
      if (!isFullCubeModel(var7)) {
         return false;
      } else {
         if (var0.connectBlocks != null) {
            aly var8 = (aly)var7;
            if (!Matches.block(var8.getBlockId(), var8.getMetadata(), var0.connectBlocks)) {
               return false;
            }
         }

         if (var0.connectTileIcons != null) {
            bmi var9 = getNeighbourIcon(var1, var2, var3, var7, var4);
            if (!Config.isSameOne(var9, var0.connectTileIcons)) {
               return false;
            }
         }

         alz var10 = var1.p(var3.a(getFacing(var4)));
         if (var10.c().c()) {
            return false;
         } else {
            return var4 == 1 && var10.c() == afi.aH ? false : !isNeighbour(var0, var1, var2, var3, var7, var4, var5, var6);
         }
      }
   }

   private static boolean isFullCubeModel(alz var0) {
      if (var0.c().d()) {
         return true;
      } else {
         afh var1 = var0.c();
         return var1 instanceof ahc ? true : var1 instanceof ajs;
      }
   }

   private static boolean isNeighbourMatching(ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, bmi var5, int var6) {
      alz var7 = var1.p(var3);
      if (var7 == AIR_DEFAULT_STATE) {
         return false;
      } else {
         if (var0.matchBlocks != null && var7 instanceof aly) {
            aly var8 = (aly)var7;
            if (!var0.matchesBlock(var8.getBlockId(), var8.getMetadata())) {
               return false;
            }
         }

         if (var0.matchTileIcons != null) {
            bmi var9 = getNeighbourIcon(var1, var2, var3, var7, var4);
            if (var9 != var5) {
               return false;
            }
         }

         alz var10 = var1.p(var3.a(getFacing(var4)));
         return var10.c().c() ? false : var4 != 1 || var10.c() != afi.aH;
      }
   }

   private static boolean isNeighbour(ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, bmi var5, int var6) {
      alz var7 = var1.p(var3);
      return isNeighbour(var0, var1, var2, var3, var7, var4, var5, var6);
   }

   private static boolean isNeighbour(ConnectedProperties var0, adq var1, alz var2, cj var3, alz var4, int var5, bmi var6, int var7) {
      if (var2 == var4) {
         return true;
      } else if (var0.connect == 2) {
         if (var4 == null) {
            return false;
         } else if (var4 == AIR_DEFAULT_STATE) {
            return false;
         } else {
            bmi var11 = getNeighbourIcon(var1, var2, var3, var4, var5);
            return var11 == var6;
         }
      } else if (var0.connect == 3) {
         if (var4 == null) {
            return false;
         } else {
            return var4 == AIR_DEFAULT_STATE ? false : var4.c().t() == var2.c().t();
         }
      } else if (!(var4 instanceof aly)) {
         return false;
      } else {
         aly var8 = (aly)var4;
         afh var9 = var8.c();
         int var10 = var8.getMetadata();
         return var9 == var2.c() && var10 == var7;
      }
   }

   private static bmi getNeighbourIcon(adq var0, alz var1, cj var2, alz var3, int var4) {
      var3 = var3.c().a(var3, var0, var2);
      boq var5 = ave.A().ae().a().b(var3);
      if (var5 == null) {
         return null;
      } else {
         cq var6 = getFacing(var4);
         List var7 = var5.a(var6);
         if (var7 == null) {
            return null;
         } else {
            if (Config.isBetterGrass()) {
               var7 = BetterGrass.getFaceQuads(var0, var3, var2, var6, var7);
            }

            if (var7.size() > 0) {
               bgg var12 = (bgg)var7.get(0);
               return var12.getSprite();
            } else {
               List var8 = var5.a();
               if (var8 == null) {
                  return null;
               } else {
                  for (int var9 = 0; var9 < var8.size(); var9++) {
                     bgg var10 = (bgg)var8.get(var9);
                     if (var10.d() == var6) {
                        return var10.getSprite();
                     }
                  }

                  return null;
               }
            }
         }
      }
   }

   private static bmi getConnectedTextureHorizontal(ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, int var5, bmi var6, int var7) {
      boolean var8;
      boolean var9;
      var8 = false;
      var9 = false;
      label46:
      switch (var4) {
         case 0:
            switch (var5) {
               case 0:
                  var8 = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
                  break label46;
               case 1:
                  var8 = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
                  break label46;
               case 2:
                  var8 = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
                  break label46;
               case 3:
                  var8 = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
                  break label46;
               case 4:
                  var8 = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
                  break label46;
               case 5:
                  var8 = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
               default:
                  break label46;
            }
         case 1:
            switch (var5) {
               case 0:
                  var8 = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
                  break label46;
               case 1:
                  var8 = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
                  break label46;
               case 2:
                  var8 = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
                  break label46;
               case 3:
                  var8 = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
                  break label46;
               case 4:
                  var8 = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
                  break label46;
               case 5:
                  var8 = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
               default:
                  break label46;
            }
         case 2:
            switch (var5) {
               case 0:
                  var8 = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
                  break;
               case 1:
                  var8 = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
                  break;
               case 2:
                  var8 = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
                  break;
               case 3:
                  var8 = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
                  break;
               case 4:
                  var8 = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
                  break;
               case 5:
                  var8 = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
                  var9 = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
            }
      }

      byte var10 = 3;
      if (var8) {
         if (var9) {
            var10 = 1;
         } else {
            var10 = 2;
         }
      } else if (var9) {
         var10 = 0;
      } else {
         var10 = 3;
      }

      return var0.tileIcons[var10];
   }

   private static bmi getConnectedTextureVertical(ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, int var5, bmi var6, int var7) {
      boolean var8 = false;
      boolean var9 = false;
      switch (var4) {
         case 0:
            if (var5 == 1) {
               var8 = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
               var9 = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
            } else if (var5 == 0) {
               var8 = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
               var9 = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
            } else {
               var8 = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
               var9 = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
            }
            break;
         case 1:
            if (var5 == 3) {
               var8 = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
               var9 = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
            } else if (var5 == 2) {
               var8 = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
               var9 = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
            } else {
               var8 = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
               var9 = isNeighbour(var0, var1, var2, var3.c(), var5, var6, var7);
            }
            break;
         case 2:
            if (var5 == 5) {
               var8 = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
               var9 = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
            } else if (var5 == 4) {
               var8 = isNeighbour(var0, var1, var2, var3.b(), var5, var6, var7);
               var9 = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
            } else {
               var8 = isNeighbour(var0, var1, var2, var3.e(), var5, var6, var7);
               var9 = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
            }
      }

      byte var10 = 3;
      if (var8) {
         if (var9) {
            var10 = 1;
         } else {
            var10 = 2;
         }
      } else if (var9) {
         var10 = 0;
      } else {
         var10 = 3;
      }

      return var0.tileIcons[var10];
   }

   private static bmi getConnectedTextureHorizontalVertical(ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, int var5, bmi var6, int var7) {
      bmi[] var8 = var0.tileIcons;
      bmi var9 = getConnectedTextureHorizontal(var0, var1, var2, var3, var4, var5, var6, var7);
      if (var9 != null && var9 != var6 && var9 != var8[3]) {
         return var9;
      } else {
         bmi var10 = getConnectedTextureVertical(var0, var1, var2, var3, var4, var5, var6, var7);
         if (var10 == var8[0]) {
            return var8[4];
         } else if (var10 == var8[1]) {
            return var8[5];
         } else {
            return var10 == var8[2] ? var8[6] : var10;
         }
      }
   }

   private static bmi getConnectedTextureVerticalHorizontal(ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, int var5, bmi var6, int var7) {
      bmi[] var8 = var0.tileIcons;
      bmi var9 = getConnectedTextureVertical(var0, var1, var2, var3, var4, var5, var6, var7);
      if (var9 != null && var9 != var6 && var9 != var8[3]) {
         return var9;
      } else {
         bmi var10 = getConnectedTextureHorizontal(var0, var1, var2, var3, var4, var5, var6, var7);
         if (var10 == var8[0]) {
            return var8[4];
         } else if (var10 == var8[1]) {
            return var8[5];
         } else {
            return var10 == var8[2] ? var8[6] : var10;
         }
      }
   }

   private static bmi getConnectedTextureTop(ConnectedProperties var0, adq var1, alz var2, cj var3, int var4, int var5, bmi var6, int var7) {
      boolean var8 = false;
      switch (var4) {
         case 0:
            if (var5 == 1 || var5 == 0) {
               return null;
            }

            var8 = isNeighbour(var0, var1, var2, var3.a(), var5, var6, var7);
            break;
         case 1:
            if (var5 == 3 || var5 == 2) {
               return null;
            }

            var8 = isNeighbour(var0, var1, var2, var3.d(), var5, var6, var7);
            break;
         case 2:
            if (var5 == 5 || var5 == 4) {
               return null;
            }

            var8 = isNeighbour(var0, var1, var2, var3.f(), var5, var6, var7);
      }

      return var8 ? var0.tileIcons[0] : null;
   }

   public static void updateIcons(bmh var0) {
      blockProperties = (ConnectedProperties[][])null;
      tileProperties = (ConnectedProperties[][])null;
      spriteQuadMaps = null;
      spriteQuadCompactMaps = (Map[][])null;
      if (Config.isConnectedTextures()) {
         bnk[] var1 = Config.getResourcePacks();

         for (int var2 = var1.length - 1; var2 >= 0; var2--) {
            bnk var3 = var1[var2];
            updateIcons(var0, var3);
         }

         updateIcons(var0, Config.getDefaultResourcePack());
         jy var4 = new jy("mcpatcher/ctm/default/empty");
         emptySprite = var0.a(var4);
         spriteQuadMaps = new Map[var0.getCountRegisteredSprites() + 1];
         spriteQuadFullMaps = new Map[var0.getCountRegisteredSprites() + 1];
         spriteQuadCompactMaps = new Map[var0.getCountRegisteredSprites() + 1][];
         if (blockProperties.length <= 0) {
            blockProperties = (ConnectedProperties[][])null;
         }

         if (tileProperties.length <= 0) {
            tileProperties = (ConnectedProperties[][])null;
         }
      }
   }

   private static void updateIconEmpty(bmh var0) {
   }

   public static void updateIcons(bmh var0, bnk var1) {
      String[] var2 = ResUtils.collectFiles(var1, "mcpatcher/ctm/", ".properties", getDefaultCtmPaths());
      var2 = aaR.filterFileNames(var2);
      Arrays.sort(var2);
      List var3 = makePropertyList(tileProperties);
      List var4 = makePropertyList(blockProperties);

      for (int var5 = 0; var5 < var2.length; var5++) {
         String var6 = var2[var5];
         Config.dbg("ConnectedTextures: " + var6);

         try {
            jy var7 = new jy(var6);
            InputStream var8 = var1.a(var7);
            if (var8 == null) {
               Config.warn("ConnectedTextures file not found: " + var6);
            } else {
               PropertiesOrdered var9 = new PropertiesOrdered();
               var9.load(var8);
               var8.close();
               ConnectedProperties var10 = new ConnectedProperties(var9, var6);
               if (var10.isValid(var6)) {
                  var10.updateIcons(var0);
                  addToTileList(var10, var3);
                  addToBlockList(var10, var4);
               }
            }
         } catch (FileNotFoundException var11) {
            Config.warn("ConnectedTextures file not found: " + var6);
         } catch (Exception var12) {
            var12.printStackTrace();
         }
      }

      blockProperties = propertyListToArray(var4);
      tileProperties = propertyListToArray(var3);
      multipass = detectMultipass();
      Config.dbg("Multipass connected textures: " + multipass);
   }

   private static List makePropertyList(ConnectedProperties[][] var0) {
      ArrayList var1 = new ArrayList();
      if (var0 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            ConnectedProperties[] var3 = var0[var2];
            ArrayList var4 = null;
            if (var3 != null) {
               var4 = new ArrayList<>(Arrays.asList(var3));
            }

            var1.add(var4);
         }
      }

      return var1;
   }

   private static boolean detectMultipass() {
      ArrayList var0 = new ArrayList();

      for (int var1 = 0; var1 < tileProperties.length; var1++) {
         ConnectedProperties[] var2 = tileProperties[var1];
         if (var2 != null) {
            var0.addAll(Arrays.asList(var2));
         }
      }

      for (int var6 = 0; var6 < blockProperties.length; var6++) {
         ConnectedProperties[] var8 = blockProperties[var6];
         if (var8 != null) {
            var0.addAll(Arrays.asList(var8));
         }
      }

      ConnectedProperties[] var7 = var0.toArray(new ConnectedProperties[var0.size()]);
      HashSet var9 = new HashSet();
      HashSet var3 = new HashSet();

      for (int var4 = 0; var4 < var7.length; var4++) {
         ConnectedProperties var5 = var7[var4];
         if (var5.matchTileIcons != null) {
            var9.addAll(Arrays.asList(var5.matchTileIcons));
         }

         if (var5.tileIcons != null) {
            var3.addAll(Arrays.asList(var5.tileIcons));
         }
      }

      var9.retainAll(var3);
      return !var9.isEmpty();
   }

   private static ConnectedProperties[][] propertyListToArray(List var0) {
      ConnectedProperties[][] var1 = new ConnectedProperties[var0.size()][];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         List var3 = (List)var0.get(var2);
         if (var3 != null) {
            ConnectedProperties[] var4 = var3.toArray(new ConnectedProperties[var3.size()]);
            var1[var2] = var4;
         }
      }

      return var1;
   }

   private static void addToTileList(ConnectedProperties var0, List var1) {
      if (var0.matchTileIcons != null) {
         for (int var2 = 0; var2 < var0.matchTileIcons.length; var2++) {
            bmi var3 = var0.matchTileIcons[var2];
            if (!(var3 instanceof bmi)) {
               Config.warn("TextureAtlasSprite is not TextureAtlasSprite: " + var3 + ", name: " + var3.i());
            } else {
               int var4 = var3.getIndexInMap();
               if (var4 < 0) {
                  Config.warn("Invalid tile ID: " + var4 + ", icon: " + var3.i());
               } else {
                  addToList(var0, var1, var4);
               }
            }
         }
      }
   }

   private static void addToBlockList(ConnectedProperties var0, List var1) {
      if (var0.matchBlocks != null) {
         for (int var2 = 0; var2 < var0.matchBlocks.length; var2++) {
            int var3 = var0.matchBlocks[var2].getBlockId();
            if (var3 < 0) {
               Config.warn("Invalid block ID: " + var3);
            } else {
               addToList(var0, var1, var3);
            }
         }
      }
   }

   private static void addToList(ConnectedProperties var0, List var1, int var2) {
      while (var2 >= var1.size()) {
         var1.add(null);
      }

      Object var3 = (List)var1.get(var2);
      if (var3 == null) {
         var3 = new ArrayList();
         var1.set(var2, var3);
      }

      var3.add(var0);
   }

   private static String[] getDefaultCtmPaths() {
      ArrayList var0 = new ArrayList();
      String var1 = "mcpatcher/ctm/default/";
      if (Config.isFromDefaultResourcePack(new jy("textures/blocks/glass.png"))) {
         var0.add(var1 + "glass.properties");
         var0.add(var1 + "glasspane.properties");
      }

      if (Config.isFromDefaultResourcePack(new jy("textures/blocks/bookshelf.png"))) {
         var0.add(var1 + "bookshelf.properties");
      }

      if (Config.isFromDefaultResourcePack(new jy("textures/blocks/sandstone_normal.png"))) {
         var0.add(var1 + "sandstone.properties");
      }

      String[] var2 = new String[]{
         "white", "orange", "magenta", "light_blue", "yellow", "lime", "pink", "gray", "silver", "cyan", "purple", "blue", "brown", "green", "red", "black"
      };

      for (int var3 = 0; var3 < var2.length; var3++) {
         String var4 = var2[var3];
         if (Config.isFromDefaultResourcePack(new jy("textures/blocks/glass_" + var4 + ".png"))) {
            var0.add(var1 + var3 + "_glass_" + var4 + "/glass_" + var4 + ".properties");
            var0.add(var1 + var3 + "_glass_" + var4 + "/glass_pane_" + var4 + ".properties");
         }
      }

      return var0.toArray(new String[var0.size()]);
   }
}
