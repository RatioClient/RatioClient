package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.Lists;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.net.URL;
import java.net.URLConnection;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NavigableMap;
import java.util.Optional;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.CountDownLatch;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.badlion.a.Ly;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.Xu;
import net.badlion.a.aBN;
import net.badlion.a.aKz;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.aix;
import net.badlion.a.aiy;
import net.badlion.a.aoF;
import net.badlion.a.aoH;
import net.badlion.a.aoJ;
import net.badlion.a.aoS;
import net.badlion.a.aoT;
import net.badlion.a.aqa;
import net.badlion.a.asF;
import net.badlion.a.asp;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fq;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.bO;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class C extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(C.class);
   public static final List<Character> bnk = new ArrayList<>();
   private static final int bnl = 30;
   private static final NavigableMap<Double, String> bnm = new TreeMap<>();
   private static final String bnn = "blc/skyblock/ExtraItemData.json";
   private static final String bmu = "blc/skyblock/items.json";
   private static final String bno = "blc/skyblock/petnums.json";
   private static final String bnp = "BLClient-Skyblock/favorite-items.json";
   private static final Pattern bnq = Pattern.compile("(?<fullVariable>\\{(?<variableName>[A-Z0-9_]*)})");
   private static volatile boolean bnr = false;
   private final Map<String, aoS> bns = new HashMap<>();
   private final Map<String, aoH> bmw = new HashMap<>();
   private final HashMap<String, String> bnt = new HashMap<>();
   private final TreeMap<String, aoH> bnu = new TreeMap<>();
   private Map<String, String> bnv = new HashMap<>();
   private Map<String, Map<asF, JsonObject>> bnw = new HashMap<>();
   private volatile boolean bnx = false;
   private volatile boolean bmz = false;
   private Map<String, C.a> bny = new HashMap<>();
   private Set<String> bnz = new HashSet<>();
   private File bnA;
   private final transient Cache<String, aoH> bnB = Caffeine.newBuilder().expireAfterWrite(1L, TimeUnit.MINUTES).build();
   private long bnC;
   private int bnD = 0;

   public void aFY() {
      this.f(null);
   }

   @aiG
   private void f(fq var1) {
      if (!this.bnx && !this.bmz) {
         this.bnx = true;
         db.jp.l(() -> {
            this.aFZ();
            this.bmz = true;
            this.bnx = false;
         });
      }
   }

   private void aFZ() {
      this.aGc();
      this.aGa();
      LOGGER.info("Loading skyblock pet numbers file!");
      InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/petnums.json");
      if (var1 != null) {
         try (BufferedReader var2 = net.badlion.clientcommon.util.x.j(var1)) {
            this.bnw = (Map<String, Map<asF, JsonObject>>)db.iR
               .fromJson(var2, bO.a(HashMap.class, String.class, bO.a(HashMap.class, asF.class, JsonObject.class)));
         } catch (Exception var41) {
            LOGGER.error("An error occurred while trying to load the skyblock pet numbers file!", var41);
         }
      } else {
         LOGGER.error("Unable to load the skyblock pet numbers file!");
      }

      ConcurrentHashMap var43 = new ConcurrentHashMap(1024, 0.75F, Ly.arN);
      LOGGER.info("Loading skyblock items file!");
      var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/items.json");
      ExecutorService var44 = Executors.newSingleThreadExecutor();
      if (var1 != null) {
         long var4 = System.currentTimeMillis();

         try (BufferedReader var7 = net.badlion.clientcommon.util.x.j(var1)) {
            Map var6 = ((aoT)db.iR.fromJson(var7, aoT.class)).aHD();
            ArrayList var9 = new ArrayList(Lists.partition(new ArrayList(var6.values()), var6.size() / Ly.arN));
            CountDownLatch var10 = new CountDownLatch(var9.size());

            for (Collection var12 : var9) {
               var44.execute(
                  () -> {
                     try {
                        for (aoF var5 : var12) {
                           String var6x = var5.aRX();
                           if (var6x == null || !var6x.endsWith("_NPC")) {
                              Vg var7x = aKz.k(var5.aRV(), var5.aRW(), 1);
                              if (var7x.isEmpty()) {
                                 LOGGER.error("Failed to load item with internal name " + var6x + ", 1.8 item ID " + var5.aRV() + ", and damage " + var5.aRW());
                              } else if (var5.aRY() != null) {
                                 int var8 = 1 << aoJ.ALL.ordinal();
                                 asF var9x = asF.COMMON;

                                 try {
                                    String var10x = var5.aRY();
                                    VN var11 = null;
                                    if (var10x != null) {
                                       if (var5.aKl() != null && !var5.aKl().isEmpty()) {
                                          int var12x = var10x.indexOf("display:{}");
                                          if (var12x != -1) {
                                             StringBuilder var13 = new StringBuilder("Lore:[");
                                             int var14 = 0;

                                             for (String var16 : var5.aKl()) {
                                                if (var14 > 0) {
                                                   var13.append(',');
                                                }

                                                var13.append(var14).append(":\"").append(var16.replace("\"", "\\\"")).append("\"");
                                                var14++;
                                             }

                                             var13.append(']');
                                             var10x = var10x.substring(0, var12x + 9) + var13 + var10x.substring(var12x + 9);
                                          }
                                       }

                                       var10x = aKz.mO(var10x);
                                       String var34 = null;
                                       if (var7x.aaM() && var7x.aaN().ej("Potion")) {
                                          var34 = var7x.aaN().getString("Potion");
                                       }

                                       var11 = db.jd.dX(var10x);
                                       if (var11 != null) {
                                          if (var34 != null) {
                                             var11.setString("Potion", var34);
                                          }

                                          var7x.e(var11);
                                          if (db.getInstance().fr().is1_14AndUp() && "minecraft:skull".equals(var5.aRV())) {
                                             aKz.ay(var7x);
                                          }
                                       } else {
                                          LOGGER.error("Failed to load item NBT tag for item " + var5.aRX());
                                       }
                                    }

                                    JsonObject var35 = null;
                                    JsonObject var36 = null;
                                    JsonObject var37 = null;
                                    if (var5.aKl() != null) {
                                       var8 = aoJ.fromLore(var5.aKl());
                                       var9x = asF.fromLore(var5.aKl());
                                       if (var9x == null) {
                                          var9x = asF.COMMON;
                                       }

                                       if (aoJ.has(var8, aoJ.PET)) {
                                          var9x = asF.getRarityColorFromString(var5.aSb());
                                          JsonObject var38 = this.a(var6x, var9x);
                                          if (var38 != null) {
                                             var35 = var38.has("1") ? var38.get("1").getAsJsonObject() : null;
                                             var36 = var38.has("100") ? var38.get("100").getAsJsonObject() : null;
                                             var37 = var38.has("200") ? var38.get("200").getAsJsonObject() : null;
                                             if (var36 == null && var37 != null) {
                                                var36 = var37;
                                             }
                                          }

                                          if (var35 != null && var36 != null) {
                                             for (int var41x = 0; var41x < var5.aKl().size(); var41x++) {
                                                String var17 = var5.aKl().get(var41x);
                                                Matcher var18 = bnq.matcher(var17);

                                                while (var18.find()) {
                                                   String var19 = var18.group("fullVariable");
                                                   String var20 = var18.group("variableName");
                                                   int var21 = -1;

                                                   try {
                                                      var21 = Integer.parseInt(var20);
                                                   } catch (NumberFormatException var28) {
                                                   }

                                                   String var22 = null;
                                                   if (var21 != -1) {
                                                      if (var35.has("otherNums") && var35.get("otherNums").getAsJsonArray().size() > var21) {
                                                         var22 = j(var35.get("otherNums").getAsJsonArray().get(var21))
                                                            + " ➡ "
                                                            + j(var36.get("otherNums").getAsJsonArray().get(var21));
                                                      }
                                                   } else if (var35.has("statNums") && var35.get("statNums").getAsJsonObject().has(var20)) {
                                                      var22 = j(var35.get("statNums").getAsJsonObject().get(var20))
                                                         + " ➡ "
                                                         + j(var36.get("statNums").getAsJsonObject().get(var20));
                                                   }

                                                   if (var22 != null) {
                                                      var5.aKl().set(var41x, var17.replace(var19, var22));
                                                   }
                                                }
                                             }
                                          }
                                       }
                                    }

                                    if (var5.aSb() != null && aoJ.has(var8, aoJ.PET) && var35 != null && var36 != null) {
                                       var5.iu(var5.aSb().replace("{LVL}", var37 == null ? "1 ➡ 100" : "101 ➡ 200"));
                                    }

                                    if (var11 == null) {
                                       var11 = db.jd.abO();
                                       var7x.e(var11);
                                    }

                                    if (var5.aSb() != null) {
                                       var7x.dR(var5.aSb());
                                    }

                                    if (!var11.ej("display")) {
                                       VN var39x = db.jd.abO();
                                       var11.a("display", var39x);
                                    }

                                    if (var5.aKl() != null) {
                                       VO var40 = db.minecraft.Vp().adx();

                                       for (int var42x = 0; var42x < var5.aKl().size(); var42x++) {
                                          String var43x = var5.aKl().get(var42x);
                                          if (db.getInstance().fr().is1_14AndUp()) {
                                             Xl var44x = ab.mr(var43x);
                                             Xu var45x = var44x.ajw();
                                             if (!var45x.isItalic()) {
                                                var44x.c(var45x.es(false));
                                             }

                                             String var46 = var44x.ajA();
                                             var40.f(var42x, var46);
                                          } else {
                                             var40.f(var42x, var43x);
                                          }
                                       }

                                       var11.en("display").a("Lore", var40);
                                    }
                                 } catch (Exception var29) {
                                    LOGGER.info(
                                       "ERROR: Unable to replace in lore and name for item "
                                          + var6x
                                          + "! "
                                          + var29.getClass().getSimpleName()
                                          + " "
                                          + var29.getMessage()
                                    );
                                 }

                                 aoH var33 = new aoH(var7x, var9x, var8, var6x, var5.aRU(), var5.aSc());
                                 var43.put(var6x, new C.d(var33));
                                 if ("WIKI_URL".equals(var5.aRZ()) && !var5.aSa().isEmpty()) {
                                    var33.iw(var5.aSa().get(0));
                                 }
                              }
                           }
                        }
                     } catch (Exception var30) {
                        LOGGER.error("An error occurred while trying to parse the skyblock items file!", var30);
                     } finally {
                        var10.countDown();
                     }
                  }
               );
            }

            if (!var10.await(2L, TimeUnit.MINUTES)) {
               LOGGER.error("Could not load skyblock items within 2 minutes");
            }
         } catch (Exception var39) {
            LOGGER.error("An error occurred while trying to load the skyblock items file! " + var39.getMessage());
            LOGGER.catching(var39);
         }

         LOGGER.error("Loading sb items took: " + (System.currentTimeMillis() - var4) + " ms");
      } else {
         LOGGER.error("Unable to load the skyblock items file!");
      }

      var44.shutdown();
      Entry[] var45 = var43.entrySet().toArray(new Entry[0]);
      Arrays.sort(var45, (var0, var1x) -> {
         C.d var2x = (C.d)var0.getValue();
         C.d var3 = (C.d)var1x.getValue();
         String var4x = var2x.getName((String)var0.getKey());
         String var5 = var3.getName((String)var1x.getKey());
         int var6x = var4x.compareTo(var5);
         return var6x == 0 ? var2x.Hw.getItemRarity().compareTo(var3.Hw.getItemRarity()) : var6x;
      });
      this.bmw.clear();

      for (Entry var51 : var45) {
         this.bmw.put((String)var51.getKey(), ((C.d)var51.getValue()).Hw);
      }

      this.bnt.clear();

      for (aoH var48 : this.bmw.values()) {
         String var50 = var48.getInternalName();
         if ((
               var50 == null
                  || !var50.endsWith("_MINIBOSS")
                     && !var50.endsWith("_SC")
                     && !var50.endsWith("_MONSTER")
                     && !var50.endsWith("_BOSS")
                     && !var50.endsWith("_ANIMAL")
            )
            && !var48.BB().isEmpty()
            && var48.BB().aaG()) {
            String var52 = WY.getTextWithoutFormattingCodes(var48.BB().getDisplayName());
            if (var52.equals("Enchanted Book")) {
               String var53 = var48.BB().dB(false).get(1);
               if (var53 != null) {
                  var53 = WY.getTextWithoutFormattingCodes(var53);
                  this.bnt.put("Enchanted Book;" + var53, var50);
               }
            } else {
               this.bnt.put(var52, var50);
            }
         }
      }
   }

   private void aGa() {
      try {
         URL var37 = new URL("https://api.hypixel.net/resources/skyblock/items");
         URLConnection var38 = var37.openConnection();

         try (InputStream var3 = var38.getInputStream()) {
            LOGGER.info("Loading dungeonize items from hypixel api!");
            this.h(var3);
         }
      } catch (Throwable var36) {
         var36.printStackTrace();
         LOGGER.info("Loading dungeonize items file!");

         try (InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/skyblock/ExtraItemData.json")) {
            this.h(var1);
         } catch (Throwable var34) {
            var34.printStackTrace();
         }
      }
   }

   public Map<String, String> aGb() {
      this.aFY();
      return this.bnv;
   }

   private void h(InputStream var1) {
      JsonObject var2 = new JsonParser().parse(new InputStreamReader(var1)).getAsJsonObject();
      if (var2.has("success") && var2.get("success").getAsBoolean()) {
         JsonArray var3 = var2.get("items").getAsJsonArray();
         ais.bgX.c(var3);
         ais.bgY.c(var3);
         ais.bgZ.c(var3);
         HashMap var4 = new HashMap();

         for (JsonElement var6 : var3) {
            JsonObject var7 = var6.getAsJsonObject();
            aoS var8 = aoS.m(var7);
            this.bns.put(var8.getId(), var8);
            if (!var8.aSn()) {
               var4.put(var8.getName(), var8.getId());
            }
         }

         aqa.addSackNames(var4);
         this.bnv = var4;
      }
   }

   private void aGc() {
      this.bnA = new File(db.minecraft.UE(), "BLClient-Skyblock/favorite-items.json");
      db.jp.l(this::aGd);
   }

   private void aGd() {
      if (this.bnA.isFile()) {
         try (BufferedReader var1 = net.badlion.clientcommon.util.x.w(this.bnA)) {
            Set var3 = (Set)db.iR.fromJson(var1, bO.a(Set.class, String.class));
            if (var3 != null) {
               this.bnz = var3;
            }
         } catch (IOException var14) {
            LOGGER.warn("Failed to load the favorite items file!", var14);
         }
      } else {
         this.aGe();
      }
   }

   public void aGe() {
      File var1 = this.bnA.getParentFile();
      if (!var1.isDirectory() && !var1.mkdirs()) {
         LOGGER.warn("Couldn't create the favorite items file at " + this.bnA.getAbsolutePath());
      } else {
         try (BufferedWriter var2 = net.badlion.clientcommon.util.x.v(this.bnA)) {
            db.iR.toJson(this.bnz, var2);
         } catch (Exception var15) {
            LOGGER.error("Failed to write favorite items file: " + var15.getMessage(), var15);
         }
      }
   }

   public void J(Vg var1) {
      String var2 = this.K(var1);
      if (var2 != null) {
         this.ha(var2);
      }
   }

   public void ha(String var1) {
      if (this.bmw.containsKey(var1)) {
         String var2 = ais.bhA.getProfileName();
         if (var2 != null) {
            ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (!var3.profileUnlockedItems.containsKey(var2)) {
               var3.profileUnlockedItems.put(var2, new HashSet<>());
            }

            var3.profileUnlockedItems.get(var2).add(var1);
         }
      }
   }

   public JsonObject a(String var1, asF var2) {
      String var3 = var1;
      int var4 = var1.indexOf(59);
      if (var4 != -1) {
         var3 = var1.substring(0, var4);
      }

      Map var5 = this.bnw.get(var3);
      return var5 != null ? (JsonObject)var5.get(var2) : null;
   }

   public String K(Vg var1) {
      String var2 = asp.ad(var1);
      Optional var3 = var1.aaO();
      if (var3.isPresent()) {
         VN var4 = (VN)var3.get();
         if ("PET".equals(var2)) {
            if (var4.ej("petInfo")) {
               String var5 = var4.getString("petInfo");
               JsonObject var6 = (JsonObject)db.iQ.fromJson(var5, JsonObject.class);
               if (var6 != null && var6.has("type") && var6.get("type").isJsonPrimitive() && var6.getAsJsonPrimitive("type").isString()) {
                  String var7 = var6.get("type").getAsString();
                  asF var8 = asF.fromItem(var1);
                  if (var8 != null) {
                     return var7 + ";" + var8.ordinal();
                  }
               }
            }
         } else if ("ENCHANTED_BOOK".equals(var2) && var4.ej("enchantments")) {
            VN var9 = var4.en("enchantments");
            Set var10 = var9.ady();
            if (!var10.isEmpty()) {
               String var11 = (String)var10.iterator().next();
               return var11.toUpperCase(Locale.ROOT) + ";" + var9.ek(var11);
            }
         }
      }

      return var2;
   }

   public String hb(String var1) {
      return this.bnt.get(var1);
   }

   public aoH hc(String var1) {
      var1 = WY.getTextWithoutFormattingCodes(var1);
      aoH var2 = (aoH)this.bnB.getIfPresent(var1);
      if (var2 != null) {
         return var2;
      } else {
         for (aoH var4 : this.aFK().values()) {
            String var5 = var4.getInternalName();
            if (var5 == null
               || !var5.endsWith("_MINIBOSS") && !var5.endsWith("_SC") && !var5.endsWith("_MONSTER") && !var5.endsWith("_BOSS") && !var5.endsWith("_ANIMAL")) {
               Vg var6 = var4.BB();
               if (!var6.isEmpty() && var6.aaG() && WY.getTextWithoutFormattingCodes(var6.getDisplayName()).equalsIgnoreCase(var1)) {
                  this.bnB.put(var1, var4);
                  return var4;
               }
            }
         }

         return null;
      }
   }

   public Map<String, aoH> aFK() {
      return !this.bmz ? Collections.emptyMap() : this.bmw;
   }

   public List<aoH> m(String var1, boolean var2) {
      ArrayList var3 = new ArrayList();
      HashSet var4 = new HashSet();
      int var5 = 0;

      for (aoH var7 : this.aFK().values()) {
         String var8 = var7.getInternalName();
         if ((
               var8 == null
                  || !var8.endsWith("_ARROW")
                     && !var8.startsWith("STARRED_")
                     && !var8.endsWith("_MINIBOSS")
                     && !var8.endsWith("_SC")
                     && !var8.endsWith("_MONSTER")
                     && !var8.endsWith("_BOSS")
                     && !var8.endsWith("_ANIMAL")
            )
            && !var7.BB().isEmpty()
            && var7.BB().aaG()) {
            C.a var9 = this.aGk().get(var7.getInternalName());
            if (var9 != null && (!var2 || !var9.bazaar) && (var2 || var9.bazaar)) {
               boolean var10 = var9.average <= 0.0;
               if (var9.bazaar) {
                  var10 &= var9.lowestBin <= 0.0;
               }

               if (!var10) {
                  List var11 = var7.BB().dB(false);
                  String var12 = var11.size() >= 2 ? (String)var11.get(1) : var7.getInternalName();
                  String var13 = WY.getTextWithoutFormattingCodes(var7.ix(var12));
                  if (var4.add(var13) && var13.toLowerCase(Locale.ROOT).contains(var1.toLowerCase(Locale.ROOT))) {
                     var3.add(var7);
                     if (++var5 == 10) {
                        break;
                     }
                  }
               }
            }
         }
      }

      return var3;
   }

   public TreeMap<String, aoH> aGf() {
      if (this.bnu.isEmpty()) {
         this.bnu.putAll(this.bmw);
      }

      return this.bnu;
   }

   public Map<String, Map<asF, JsonObject>> aGg() {
      return this.bnw;
   }

   public boolean aGh() {
      return this.bmz;
   }

   public boolean aGi() {
      return bnr;
   }

   public Map<String, aoS> aGj() {
      return this.bns;
   }

   public Map<String, C.a> aGk() {
      return this.bny;
   }

   @aiG
   private void f(fT var1) {
      long var2 = System.currentTimeMillis();
      if (var2 - this.bnC > 120000L) {
         this.bnC = var2;
         if (this.bnD <= 0) {
            this.aGm();
            this.bnD = 15;
         } else {
            this.aGl();
            this.bnD--;
         }
      }
   }

   public boolean f(aoH var1) {
      return this.bnz.contains(var1.getInternalName());
   }

   public void g(aoH var1) {
      this.bnz.add(var1.getInternalName());
      this.aGe();
   }

   public void h(aoH var1) {
      this.bnz.remove(var1.getInternalName());
      this.aGe();
   }

   private static String j(JsonElement var0) {
      String var1 = var0.getAsString();
      int var2 = var1.indexOf(46);
      if (var2 != -1) {
         String var3 = var1.substring(0, Math.min(var2 + 2, var1.length()));
         var2 = var3.indexOf(".0");
         if (var2 != -1) {
            var3 = var3.substring(0, var2);
         }

         return var3;
      } else {
         return var1;
      }
   }

   public static double e(double var0, int var2) {
      double var3 = Math.pow(10.0, var2);
      int var5 = (int)(var0 * var3);
      return var5 / var3;
   }

   private static String f(double var0, int var2) {
      if (Double.isNaN(var0)) {
         return "0";
      } else {
         StringBuilder var3 = new StringBuilder();
         var3.append(e(var0, var2));
         int var4 = var3.indexOf(".");
         if (var4 == -1) {
            var4 = var3.indexOf(",");
         }

         if (var4 == -1) {
            return var3.toString();
         } else {
            int var5 = var3.length() - 1 - var4;

            for (int var6 = 0; var6 < var2 - var5; var6++) {
               var3.append('0');
            }

            return var3.toString();
         }
      }
   }

   public static String format(double var0) {
      return g(var0, 2);
   }

   public static String g(double var0, int var2) {
      if (var0 == Double.MIN_VALUE) {
         return g(-9.223372E18F, var2);
      } else if (var0 < 0.0) {
         return "-" + g(-var0, var2);
      } else if (var0 < 1000.0) {
         return f(var0, var2);
      } else {
         Entry var3 = bnm.floorEntry(var0);
         Double var4 = (Double)var3.getKey();
         String var5 = (String)var3.getValue();
         double var6 = var0 / (var4 / 10.0);
         boolean var8 = var6 < 100.0 && var6 / 10.0 != var6 / 10.0;
         if (var8) {
            var6 /= 10.0;
         } else {
            var6 /= 10.0;
         }

         String var9 = f(var6, var2);
         return var9 + var5;
      }
   }

   private void aGl() {
      db.jp.l(() -> {
         try {
            String var1 = db.iR.toJson(new aix());
            LOGGER.debug("Sending skyblock bins request: {}", var1);
            String var2 = db.getInstance().getWrapper().getHypixelData(var1);
            LOGGER.debug("Got skyblock bins response: {}", var2);
            aiy var3 = (aiy)db.iR.fromJson(var2, aiy.class);
            if (var3.success) {
               for (Entry var5 : var3.data.entrySet()) {
                  C.a var6 = this.bny.get(var5.getKey());
                  if (var6 != null) {
                     var6.currentLowestBin = (Double)var5.getValue();
                  }
               }
            }
         } catch (Throwable var7) {
            LOGGER.error("An error occurred during a skyblock api request", var7);
         }
      });
   }

   private void aGm() {
      db.jp
         .l(
            () -> {
               try {
                  String var1 = db.iR.toJson(new C.c(null));
                  LOGGER.debug("Checking Item Prices request: '{}'", var1);
                  C.b var2 = null;
                  if (var2 == null) {
                     String var3 = db.getInstance().getWrapper().getHypixelData(var1);
                     LOGGER.debug("Checking Item Prices response: '{}'", var3);
                     var2 = (C.b)db.iR.fromJson(var3, C.b.class);
                  }

                  if (!var2.success) {
                     LOGGER.warn("Error checking skyblock item prices");
                  } else {
                     Map var5 = var2.data
                        .entrySet()
                        .stream()
                        .collect(Collectors.toMap(var0 -> ((String)var0.getKey()).toUpperCase(Locale.ROOT), Entry::getValue, (var0, var1x) -> var0));
                     var2.data.clear();
                     var2.data.putAll(var5);
                     this.bny = var2.data;
                  }

                  bnr = true;
               } catch (Throwable var4) {
                  LOGGER.error("An error occurred during a skyblock api request", var4);
               }
            }
         );
   }

   static {
      bnm.put(1000.0, "k");
      bnm.put(1000000.0, "M");
      bnm.put(1.0E9, "B");
      bnm.put(1.0E12, "T");
      bnm.put(1.0E15, "P");
      bnm.put(1.0E18, "E");
      bnk.add('k');
      bnk.add('M');
      bnk.add('B');
      bnk.add('T');
      bnk.add('P');
      bnk.add('E');
   }

   @aBN
   public static class a {
      public double average;
      public double lowestBin;
      public double currentLowestBin;
      public double lowestBinAverage;
      public int salesPerDay;
      public double cleanAverage;
      public double cleanLowestBin;
      public int cleanSalesPerDay;
      public boolean bazaar;
      public double estimatedPrice;

      public a(double var1, double var3, double var5, double var7, int var9, double var10, double var12, int var14, boolean var15, double var16) {
         this.average = var1;
         this.lowestBin = var3;
         this.currentLowestBin = var5;
         this.lowestBinAverage = var7;
         this.salesPerDay = var9;
         this.cleanAverage = var10;
         this.cleanLowestBin = var12;
         this.cleanSalesPerDay = var14;
         this.bazaar = var15;
         this.estimatedPrice = var16;
      }
   }

   @aBN
   public static class b {
      private final boolean success;
      private final Map<String, C.a> data;

      public b(boolean var1, Map<String, C.a> var2) {
         this.success = var1;
         this.data = var2;
      }
   }

   @aBN
   public static class c {
      private final String type = "AUCTIONS_AVERAGE";

      private c() {
      }
   }

   private static final class d {
      final aoH Hw;
      String name;

      d(aoH var1) {
         this.Hw = var1;
      }

      String getName(String var1) {
         String var2 = this.name;
         return var2 == null ? (this.name = WY.getTextWithoutFormattingCodes(this.Hw.ix(var1).toLowerCase(Locale.US).trim())) : var2;
      }
   }
}
