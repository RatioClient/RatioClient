package net.optifine;
import mc.*;

import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Properties;
import java.util.Set;
import net.badlion.a.aEq;
import net.optifine.config.NbtTagValue;
import net.optifine.render.Blender;
import net.optifine.shaders.Shaders;
import net.optifine.shaders.ShadersRender;
import net.optifine.util.PropertiesOrdered;
import net.optifine.util.ResUtils;
import net.optifine.util.StrUtils;

public class CustomItems {
   private static CustomItemProperties[][] itemProperties = (CustomItemProperties[][])null;
   private static CustomItemProperties[][] enchantmentProperties = (CustomItemProperties[][])null;
   private static Map mapPotionIds = null;
   private static bgp itemModelGenerator = new bgp();
   private static boolean useGlint = true;
   private static boolean renderOffHand = false;
   public static final int MASK_POTION_SPLASH = 16384;
   public static final int MASK_POTION_NAME = 63;
   public static final int MASK_POTION_EXTENDED = 64;
   public static final String KEY_TEXTURE_OVERLAY = "texture.potion_overlay";
   public static final String KEY_TEXTURE_SPLASH = "texture.potion_bottle_splash";
   public static final String KEY_TEXTURE_DRINKABLE = "texture.potion_bottle_drinkable";
   public static final String DEFAULT_TEXTURE_OVERLAY = "items/potion_overlay";
   public static final String DEFAULT_TEXTURE_SPLASH = "items/potion_bottle_splash";
   public static final String DEFAULT_TEXTURE_DRINKABLE = "items/potion_bottle_drinkable";
   private static final int[][] EMPTY_INT2_ARRAY = new int[0][];
   private static final String TYPE_POTION_NORMAL = "normal";
   private static final String TYPE_POTION_SPLASH = "splash";
   private static final String TYPE_POTION_LINGER = "linger";
   private static byte id;

   public static void update() {
      itemProperties = (CustomItemProperties[][])null;
      enchantmentProperties = (CustomItemProperties[][])null;
      useGlint = true;
      id++;
      if (Config.isCustomItems()) {
         readCitProperties("mcpatcher/cit.properties");
         bnk[] var0 = Config.getResourcePacks();

         for (int var1 = var0.length - 1; var1 >= 0; var1--) {
            bnk var2 = var0[var1];
            update(var2);
         }

         update(Config.getDefaultResourcePack());
         if (itemProperties.length <= 0) {
            itemProperties = (CustomItemProperties[][])null;
         }

         if (enchantmentProperties.length <= 0) {
            enchantmentProperties = (CustomItemProperties[][])null;
         }
      }
   }

   private static void readCitProperties(String var0) {
      try {
         jy var1 = new jy(var0);
         InputStream var2 = Config.getResourceStream(var1);
         if (var2 == null) {
            return;
         }

         Config.dbg("CustomItems: Loading " + var0);
         PropertiesOrdered var3 = new PropertiesOrdered();
         var3.load(var2);
         var2.close();
         useGlint = Config.parseBoolean(var3.getProperty("useGlint"), true);
      } catch (FileNotFoundException var4) {
         return;
      } catch (IOException var5) {
         var5.printStackTrace();
      }
   }

   private static void update(bnk var0) {
      String[] var1 = ResUtils.collectFiles(var0, "mcpatcher/cit/", ".properties", (String[])null);
      Map var2 = makeAutoImageProperties(var0);
      if (var2.size() > 0) {
         Set var3 = var2.keySet();
         String[] var4 = var3.toArray(new String[var3.size()]);
         var1 = (String[])Config.addObjectsToArray(var1, var4);
      }

      Arrays.sort((Object[])var1);
      List var13 = makePropertyList(itemProperties);
      List var14 = makePropertyList(enchantmentProperties);

      for (int var5 = 0; var5 < var1.length; var5++) {
         String var6 = var1[var5];
         Config.dbg("CustomItems: " + var6);

         try {
            CustomItemProperties var7 = null;
            if (var2.containsKey(var6)) {
               var7 = (CustomItemProperties)var2.get(var6);
            }

            if (var7 == null) {
               jy var8 = new jy(var6);
               InputStream var9 = var0.a(var8);
               if (var9 == null) {
                  Config.warn("CustomItems file not found: " + var6);
                  continue;
               }

               PropertiesOrdered var10 = new PropertiesOrdered();
               var10.load(var9);
               var7 = new CustomItemProperties(var10, var6);
            }

            if (var7.isValid(var6)) {
               addToItemList(var7, var13);
               addToEnchantmentList(var7, var14);
            }
         } catch (FileNotFoundException var11) {
            Config.warn("CustomItems file not found: " + var6);
         } catch (Exception var12) {
            var12.printStackTrace();
         }
      }

      itemProperties = propertyListToArray(var13);
      enchantmentProperties = propertyListToArray(var14);
      Comparator var15 = getPropertiesComparator();

      for (int var16 = 0; var16 < itemProperties.length; var16++) {
         CustomItemProperties[] var18 = itemProperties[var16];
         if (var18 != null) {
            Arrays.sort(var18, var15);
         }
      }

      for (int var17 = 0; var17 < enchantmentProperties.length; var17++) {
         CustomItemProperties[] var19 = enchantmentProperties[var17];
         if (var19 != null) {
            Arrays.sort(var19, var15);
         }
      }
   }

   private static Comparator getPropertiesComparator() {
      return new CustomItems$1();
   }

   public static void updateIcons(bmh var0) {
      for (CustomItemProperties var3 : getAllProperties()) {
         var3.updateIcons(var0);
      }
   }

   public static void loadModels(bot var0) {
      for (CustomItemProperties var3 : getAllProperties()) {
         var3.loadModels(var0);
      }
   }

   public static void updateModels() {
      for (CustomItemProperties var2 : getAllProperties()) {
         if (var2.type == 1) {
            bmh var3 = ave.A().T();
            var2.updateModelTexture(var3, itemModelGenerator);
            var2.updateModelsFull();
         }
      }
   }

   private static List<CustomItemProperties> getAllProperties() {
      ArrayList var0 = new ArrayList();
      addAll(itemProperties, var0);
      addAll(enchantmentProperties, var0);
      return var0;
   }

   private static void addAll(CustomItemProperties[][] var0, List<CustomItemProperties> var1) {
      if (var0 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            CustomItemProperties[] var3 = var0[var2];
            if (var3 != null) {
               for (int var4 = 0; var4 < var3.length; var4++) {
                  CustomItemProperties var5 = var3[var4];
                  if (var5 != null) {
                     var1.add(var5);
                  }
               }
            }
         }
      }
   }

   private static Map makeAutoImageProperties(bnk var0) {
      HashMap var1 = new HashMap();
      var1.putAll(makePotionImageProperties(var0, "normal", zw.b(zy.bz)));
      var1.putAll(makePotionImageProperties(var0, "splash", zw.b(zy.bz)));
      var1.putAll(makePotionImageProperties(var0, "linger", zw.b(zy.bz)));
      return var1;
   }

   private static Map makePotionImageProperties(bnk var0, String var1, int var2) {
      HashMap var3 = new HashMap();
      String var4 = var1 + "/";
      String[] var5 = new String[]{"mcpatcher/cit/potion/" + var4, "mcpatcher/cit/Potion/" + var4};
      String[] var6 = new String[]{".png"};
      String[] var7 = ResUtils.collectFiles(var0, var5, var6);

      for (int var8 = 0; var8 < var7.length; var8++) {
         String var9 = var7[var8];
         String var10 = StrUtils.removePrefixSuffix(var9, var5, var6);
         Properties var11 = makePotionProperties(var10, var1, var2, var9);
         if (var11 != null) {
            String var12 = StrUtils.removeSuffix(var9, var6) + ".properties";
            CustomItemProperties var13 = new CustomItemProperties(var11, var12);
            var3.put(var12, var13);
         }
      }

      return var3;
   }

   private static Properties makePotionProperties(String var0, String var1, int var2, String var3) {
      if (StrUtils.endsWith(var0, new String[]{"_n", "_s"})) {
         return null;
      } else if (var0.equals("empty") && var1.equals("normal")) {
         var2 = zw.b(zy.bA);
         PropertiesOrdered var9 = new PropertiesOrdered();
         var9.put("type", "item");
         var9.put("items", "" + var2);
         return var9;
      } else {
         int[] var4 = (int[])getMapPotionIds().get(var0);
         if (var4 == null) {
            Config.warn("Potion not found for image: " + var3);
            return null;
         } else {
            StringBuffer var5 = new StringBuffer();

            for (int var6 = 0; var6 < var4.length; var6++) {
               int var7 = var4[var6];
               if (var1.equals("splash")) {
                  var7 |= 16384;
               }

               if (var6 > 0) {
                  var5.append(" ");
               }

               var5.append(var7);
            }

            int var10 = 16447;
            if (var0.equals("water") || var0.equals("mundane")) {
               var10 |= 64;
            }

            PropertiesOrdered var11 = new PropertiesOrdered();
            var11.put("type", "item");
            var11.put("items", "" + var2);
            var11.put("damage", "" + var5.toString());
            var11.put("damageMask", "" + var10);
            if (var1.equals("splash")) {
               var11.put("texture.potion_bottle_splash", var0);
            } else {
               var11.put("texture.potion_bottle_drinkable", var0);
            }

            return var11;
         }
      }
   }

   private static Map getMapPotionIds() {
      if (mapPotionIds == null) {
         mapPotionIds = new LinkedHashMap();
         mapPotionIds.put("water", getPotionId(0, 0));
         mapPotionIds.put("awkward", getPotionId(0, 1));
         mapPotionIds.put("thick", getPotionId(0, 2));
         mapPotionIds.put("potent", getPotionId(0, 3));
         mapPotionIds.put("regeneration", getPotionIds(1));
         mapPotionIds.put("movespeed", getPotionIds(2));
         mapPotionIds.put("fireresistance", getPotionIds(3));
         mapPotionIds.put("poison", getPotionIds(4));
         mapPotionIds.put("heal", getPotionIds(5));
         mapPotionIds.put("nightvision", getPotionIds(6));
         mapPotionIds.put("clear", getPotionId(7, 0));
         mapPotionIds.put("bungling", getPotionId(7, 1));
         mapPotionIds.put("charming", getPotionId(7, 2));
         mapPotionIds.put("rank", getPotionId(7, 3));
         mapPotionIds.put("weakness", getPotionIds(8));
         mapPotionIds.put("damageboost", getPotionIds(9));
         mapPotionIds.put("moveslowdown", getPotionIds(10));
         mapPotionIds.put("leaping", getPotionIds(11));
         mapPotionIds.put("harm", getPotionIds(12));
         mapPotionIds.put("waterbreathing", getPotionIds(13));
         mapPotionIds.put("invisibility", getPotionIds(14));
         mapPotionIds.put("thin", getPotionId(15, 0));
         mapPotionIds.put("debonair", getPotionId(15, 1));
         mapPotionIds.put("sparkling", getPotionId(15, 2));
         mapPotionIds.put("stinky", getPotionId(15, 3));
         mapPotionIds.put("mundane", getPotionId(0, 4));
         mapPotionIds.put("speed", mapPotionIds.get("movespeed"));
         mapPotionIds.put("fire_resistance", mapPotionIds.get("fireresistance"));
         mapPotionIds.put("instant_health", mapPotionIds.get("heal"));
         mapPotionIds.put("night_vision", mapPotionIds.get("nightvision"));
         mapPotionIds.put("strength", mapPotionIds.get("damageboost"));
         mapPotionIds.put("slowness", mapPotionIds.get("moveslowdown"));
         mapPotionIds.put("instant_damage", mapPotionIds.get("harm"));
         mapPotionIds.put("water_breathing", mapPotionIds.get("waterbreathing"));
      }

      return mapPotionIds;
   }

   private static int[] getPotionIds(int var0) {
      return new int[]{var0, var0 + 16, var0 + 32, var0 + 48};
   }

   private static int[] getPotionId(int var0, int var1) {
      return new int[]{var0 + var1 * 16};
   }

   private static int getPotionNameDamage(String var0) {
      String var1 = "potion." + var0;
      pe[] var2 = pe.a;

      for (int var3 = 0; var3 < var2.length; var3++) {
         pe var4 = var2[var3];
         if (var4 != null) {
            String var5 = var4.a();
            if (var1.equals(var5)) {
               return var4.d();
            }
         }
      }

      return -1;
   }

   private static List makePropertyList(CustomItemProperties[][] var0) {
      ArrayList var1 = new ArrayList();
      if (var0 != null) {
         for (int var2 = 0; var2 < var0.length; var2++) {
            CustomItemProperties[] var3 = var0[var2];
            ArrayList var4 = null;
            if (var3 != null) {
               var4 = new ArrayList<>(Arrays.asList(var3));
            }

            var1.add(var4);
         }
      }

      return var1;
   }

   private static CustomItemProperties[][] propertyListToArray(List var0) {
      CustomItemProperties[][] var1 = new CustomItemProperties[var0.size()][];

      for (int var2 = 0; var2 < var0.size(); var2++) {
         List var3 = (List)var0.get(var2);
         if (var3 != null) {
            CustomItemProperties[] var4 = var3.toArray(new CustomItemProperties[var3.size()]);
            Arrays.sort(var4, new CustomItemsComparator());
            var1[var2] = var4;
         }
      }

      return var1;
   }

   private static void addToItemList(CustomItemProperties var0, List var1) {
      if (var0.items != null) {
         for (int var2 = 0; var2 < var0.items.length; var2++) {
            int var3 = var0.items[var2];
            if (var3 <= 0) {
               Config.warn("Invalid item ID: " + var3);
            } else {
               addToList(var0, var1, var3);
            }
         }
      }
   }

   private static void addToEnchantmentList(CustomItemProperties var0, List var1) {
      if (var0.type == 2 && var0.enchantmentIds != null) {
         for (int var2 = 0; var2 < 256; var2++) {
            if (var0.enchantmentIds.isInRange(var2)) {
               addToList(var0, var1, var2);
            }
         }
      }
   }

   private static void addToList(CustomItemProperties var0, List var1, int var2) {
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

   public static boq getCustomItemModel(zx var0, boq var1, jy var2, boolean var3) {
      if (aEq.au(var0.getBadlionItemStack())) {
         return var1;
      } else if (!var3 && var1.c()) {
         return var1;
      } else if (itemProperties == null) {
         return var1;
      } else {
         CustomItemProperties var4 = getCustomItemProperties(var0, 1);
         if (var4 == null) {
            return var1;
         } else {
            boq var5 = var4.getBakedModel(var2, var3);
            return var5 != null ? var5 : var1;
         }
      }
   }

   public static boolean bindCustomArmorTexture(zx var0, int var1, String var2) {
      if (itemProperties == null) {
         return false;
      } else {
         jy var3 = getCustomArmorLocation(var0, var1, var2);
         if (var3 == null) {
            return false;
         } else {
            Config.getTextureManager().a(var3);
            return true;
         }
      }
   }

   private static jy getCustomArmorLocation(zx var0, int var1, String var2) {
      CustomItemProperties var3 = getCustomItemProperties(var0, 3);
      if (var3 == null) {
         return null;
      } else if (var3.mapTextureLocations == null) {
         return var3.textureLocation;
      } else {
         zw var4 = var0.b();
         if (!(var4 instanceof yj)) {
            return null;
         } else {
            yj var5 = (yj)var4;
            String var6 = var5.x_().c();
            StringBuffer var7 = new StringBuffer();
            var7.append("texture.");
            var7.append(var6);
            var7.append("_layer_");
            var7.append(var1);
            if (var2 != null) {
               var7.append("_");
               var7.append(var2);
            }

            String var8 = var7.toString();
            jy var9 = (jy)var3.mapTextureLocations.get(var8);
            return var9 == null ? var3.textureLocation : var9;
         }
      }
   }

   public static CustomItemProperties getCustomItemProperties(zx var0, int var1) {
      if (itemProperties == null) {
         return null;
      } else if (var0 == null) {
         return null;
      } else {
         zw var2 = var0.b();
         int var3 = zw.b(var2);
         if (var3 >= 0 && var3 < itemProperties.length) {
            CustomItemProperties[] var4 = itemProperties[var3];
            if (var4 != null) {
               if (var0.customItemsId != id) {
                  var0.resetCache();
                  var0.customItemsId = id;
               }

               int var5 = var1;
               if (renderOffHand) {
                  var5 = var1 + 4;
               }

               int[] var6 = var0.customItems;
               int var7 = var6[var5];
               if (var7 == Integer.MIN_VALUE) {
                  return null;
               }

               if (var7 != -1) {
                  return var4[var7];
               }

               for (int var8 = 0; var8 < var4.length; var8++) {
                  CustomItemProperties var9 = var4[var8];
                  if (var9.type == var1 && matchesProperties(var9, var0, (int[][])null)) {
                     var6[var5] = var8;
                     return var9;
                  }
               }

               var6[var5] = Integer.MIN_VALUE;
            }
         }

         return null;
      }
   }

   private static boolean matchesProperties(CustomItemProperties var0, zx var1, int[][] var2) {
      zw var3 = var1.b();
      if (var0.damage != null) {
         int var4 = var1.h();
         if (var0.damageMask != 0) {
            var4 &= var0.damageMask;
         }

         if (var0.damagePercent) {
            int var5 = var3.l();
            var4 = (int)((double)(var4 * 100) / var5);
         }

         if (!var0.damage.isInRange(var4)) {
            return false;
         }
      }

      if (var0.stackSize != null && !var0.stackSize.isInRange(var1.b)) {
         return false;
      } else {
         int[][] var10 = var2;
         if (var0.enchantmentIds != null) {
            if (var2 == null) {
               var10 = getEnchantmentIdLevels(var1);
            }

            boolean var7 = false;

            for (int var11 = 0; var11 < var10.length; var11++) {
               int var6 = var10[var11][0];
               if (var0.enchantmentIds.isInRange(var6)) {
                  var7 = true;
                  break;
               }
            }

            if (!var7) {
               return false;
            }
         }

         if (var0.enchantmentLevels != null) {
            if (var10 == null) {
               var10 = getEnchantmentIdLevels(var1);
            }

            boolean var15 = false;

            for (int var12 = 0; var12 < var10.length; var12++) {
               int var14 = var10[var12][1];
               if (var0.enchantmentLevels.isInRange(var14)) {
                  var15 = true;
                  break;
               }
            }

            if (!var15) {
               return false;
            }
         }

         if (var0.nbtTagValues != null) {
            dn var8 = var1.o();

            for (int var13 = 0; var13 < var0.nbtTagValues.length; var13++) {
               NbtTagValue var9 = var0.nbtTagValues[var13];
               if (!var9.matches(var8)) {
                  return false;
               }
            }
         }

         if (var0.hand != 0) {
            if (var0.hand == 1 && renderOffHand) {
               return false;
            }

            if (var0.hand == 2 && !renderOffHand) {
               return false;
            }
         }

         return true;
      }
   }

   private static int[][] getEnchantmentIdLevels(zx var0) {
      zw var1 = var0.b();
      du var2 = var1 == zy.cd ? zy.cd.h(var0) : var0.p();
      if (var2 != null && var2.c() > 0) {
         int[][] var3 = new int[var2.c()][2];

         for (int var4 = 0; var4 < var2.c(); var4++) {
            dn var5 = var2.b(var4);
            short var6 = var5.e("id");
            short var7 = var5.e("lvl");
            var3[var4][0] = var6;
            var3[var4][1] = var7;
         }

         return var3;
      } else {
         return EMPTY_INT2_ARRAY;
      }
   }

   public static boolean renderCustomEffect(bjh var0, zx var1, boq var2) {
      if (enchantmentProperties == null) {
         return false;
      } else if (var1 == null) {
         return false;
      } else {
         int[][] var3 = getEnchantmentIdLevels(var1);
         if (var3.length <= 0) {
            return false;
         } else {
            HashSet var4 = null;
            boolean var5 = false;
            bmj var6 = Config.getTextureManager();

            for (int var7 = 0; var7 < var3.length; var7++) {
               int var8 = var3[var7][0];
               if (var8 >= 0 && var8 < enchantmentProperties.length) {
                  CustomItemProperties[] var9 = enchantmentProperties[var8];
                  if (var9 != null) {
                     for (int var10 = 0; var10 < var9.length; var10++) {
                        CustomItemProperties var11 = var9[var10];
                        if (var4 == null) {
                           var4 = new HashSet();
                        }

                        if (var4.add(var8) && matchesProperties(var11, var1, var3) && var11.textureLocation != null) {
                           var6.a(var11.textureLocation);
                           float var12 = var11.getTextureWidth(var6);
                           if (!var5) {
                              var5 = true;
                              bfl.a(false);
                              bfl.c(514);
                              bfl.f();
                              bfl.n(5890);
                           }

                           Blender.setupBlend(var11.blend, 1.0F);
                           bfl.E();
                           bfl.a(var12 / 2.0F, var12 / 2.0F, var12 / 2.0F);
                           float var13 = var11.speed * (float)(ave.J() % 3000L) / 3000.0F / 8.0F;
                           bfl.b(var13, 0.0F, 0.0F);
                           bfl.b(var11.rotation, 0.0F, 0.0F, 1.0F);
                           var0.a(var2, -1);
                           bfl.F();
                        }
                     }
                  }
               }
            }

            if (var5) {
               bfl.d();
               bfl.l();
               bfl.b(770, 771);
               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               bfl.n(5888);
               bfl.e();
               bfl.c(515);
               bfl.a(true);
               var6.a(bmh.g);
            }

            return var5;
         }
      }
   }

   public static boolean renderCustomArmorEffect(pr var0, zx var1, bbo var2, float var3, float var4, float var5, float var6, float var7, float var8, float var9) {
      if (enchantmentProperties == null) {
         return false;
      } else if (Config.isShaders() && Shaders.isShadowPass) {
         return false;
      } else if (var1 == null) {
         return false;
      } else {
         int[][] var10 = getEnchantmentIdLevels(var1);
         if (var10.length <= 0) {
            return false;
         } else {
            HashSet var11 = null;
            boolean var12 = false;
            bmj var13 = Config.getTextureManager();

            for (int var14 = 0; var14 < var10.length; var14++) {
               int var15 = var10[var14][0];
               if (var15 >= 0 && var15 < enchantmentProperties.length) {
                  CustomItemProperties[] var16 = enchantmentProperties[var15];
                  if (var16 != null) {
                     for (int var17 = 0; var17 < var16.length; var17++) {
                        CustomItemProperties var18 = var16[var17];
                        if (var11 == null) {
                           var11 = new HashSet();
                        }

                        if (var11.add(var15) && matchesProperties(var18, var1, var10) && var18.textureLocation != null) {
                           var13.a(var18.textureLocation);
                           float var19 = var18.getTextureWidth(var13);
                           if (!var12) {
                              var12 = true;
                              if (Config.isShaders()) {
                                 ShadersRender.renderEnchantedGlintBegin();
                              }

                              bfl.l();
                              bfl.c(514);
                              bfl.a(false);
                           }

                           Blender.setupBlend(var18.blend, 1.0F);
                           bfl.f();
                           bfl.n(5890);
                           bfl.D();
                           bfl.b(var18.rotation, 0.0F, 0.0F, 1.0F);
                           float var20 = var19 / 8.0F;
                           bfl.a(var20, var20 / 2.0F, var20);
                           float var21 = var18.speed * (float)(ave.J() % 3000L) / 3000.0F / 8.0F;
                           bfl.b(0.0F, var21, 0.0F);
                           bfl.n(5888);
                           var2.a(var0, var3, var4, var6, var7, var8, var9);
                        }
                     }
                  }
               }
            }

            if (var12) {
               bfl.d();
               bfl.l();
               bfl.b(770, 771);
               bfl.c(1.0F, 1.0F, 1.0F, 1.0F);
               bfl.n(5890);
               bfl.D();
               bfl.n(5888);
               bfl.e();
               bfl.a(true);
               bfl.c(515);
               bfl.k();
               if (Config.isShaders()) {
                  ShadersRender.renderEnchantedGlintEnd();
               }
            }

            return var12;
         }
      }
   }

   public static boolean isUseGlint() {
      return useGlint;
   }
}
