package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.io.BufferedReader;
import java.io.InputStream;
import java.util.Arrays;
import java.util.Comparator;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.UZ;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.aoG;
import net.badlion.a.apL;
import net.badlion.a.apM;
import net.badlion.a.apN;
import net.badlion.a.apO;
import net.badlion.a.db;
import net.badlion.a.fq;
import net.badlion.clientcommon.util.bv;
import org.apache.http.Header;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.client.utils.DateUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class w extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(w.class);
   private static final Pattern bms = Pattern.compile("\\[Bazaar] (Sell Offer|Buy Order) Setup! (?<amount>([0-9.,]*))x (?<item>(.+)) for ([0-9.,]*) coins.");
   public static boolean bmt = false;
   private static final String bmu = "blc/notenoughupdates/bazaaritems.json";
   private static final int bmv = 5;
   private final Map<String, String> bmw = new HashMap<>();
   private final Map<String, String> bmx = new HashMap<>();
   private apL.a bmy;
   private boolean bmz = false;
   private int bmA = 1;
   private Map<String, apM> bmB = new HashMap<>();
   private apO bmC = null;
   private long bmD;
   @aiG
   private final ajZ.a bmE = new ajZ.a()
      .ab(Arrays.asList("[Bazaar] Buy Order Setup!", "[Bazaar] Sell Offer Setup!"))
      .a(ake.STARTS_WITH)
      .a(() -> aiP.getSkyblockAddons().enableBazaarHelper.getValue() && ais.bhE.aFJ() != null)
      .a((var0, var1) -> {
         String var2 = var0.bqz;
         Matcher var3 = bms.matcher(var2);
         apL.a var4 = ais.bhE.aFJ();
         if (var3.matches()) {
            String var5 = var3.group("item");
            if (var5.equals(var4.getProduct()) && var3.group("amount").equals(String.valueOf(var4.aVk()))) {
               aiP.getSkyblockAddons().aCz().aVi().add(var4);
               ais.bhE.a(null);
            }
         }
      });
   @aiG
   private final ajZ.a bmF = new ajZ.a()
      .aHW()
      .b(Pattern.compile("\\[Bazaar] Your (Buy Order|Sell Offer) for (?<amount>([0-9.,]*))x (?<item>(.+)) was filled!"))
      .a((var0, var1) -> {
         String var2 = var0.bqz;
         ais var3 = aiP.getSkyblockAddons();
         if (var2.startsWith("[Bazaar] Your") && var2.endsWith(" was filled!")) {
            String var4 = var1.group("item");
            int var5 = bv.mB(var1.group("amount")).orElse(0);
            if (var5 == 0) {
               return;
            }

            int var6 = 0;
            boolean var7 = false;
            if (var2.startsWith("[Bazaar] Your Buy Order")) {
               double var12 = Double.MIN_VALUE;

               for (int var13 = 0; var13 < var3.aCz().aVi().size(); var13++) {
                  apL.a var14 = var3.aCz().aVi().get(var13);
                  if (var14.getProduct().equalsIgnoreCase(var4) && var14.aVk() == var5 && var14.aVo() && var14.aVl() > var12) {
                     var12 = var14.aVl();
                     var6 = var13;
                     var7 = true;
                  }
               }
            } else if (var2.startsWith("[Bazaar] Your Sell Offer")) {
               double var8 = Double.MAX_VALUE;

               for (int var10 = 0; var10 < var3.aCz().aVi().size(); var10++) {
                  apL.a var11 = var3.aCz().aVi().get(var10);
                  if (var11.getProduct().equalsIgnoreCase(var4) && var11.aVk() == var5 && !var11.aVo() && var11.aVl() < var8) {
                     var8 = var11.aVl();
                     var6 = var10;
                     var7 = true;
                  }
               }
            }

            if (var7) {
               var3.aCz().aVi().remove(var6);
            }
         }
      });
   @aiG
   private final ajZ.a bmG = new ajZ.a().aHW().a(ake.STARTS_WITH, "[Bazaar] Claimed ").a((var0, var1) -> {
      if (db.minecraft.UP().Zb() instanceof UZ) {
         aiP.getSkyblockAddons().aCz().b((UZ)db.minecraft.UP().Zb());
      }
   });

   public void aFF() {
      this.bmz = true;
      LOGGER.info("Loading skyblock bazaar items file!");
      InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/notenoughupdates/bazaaritems.json");
      if (var1 != null) {
         try (BufferedReader var2 = net.badlion.clientcommon.util.x.j(var1)) {
            for (Entry var5 : ((aoG)db.iR.fromJson(var2, aoG.class)).aHD().entrySet()) {
               this.bmx.put((String)var5.getKey(), (String)var5.getValue());
               this.bmw.put((String)var5.getValue(), (String)var5.getKey());
            }
         } catch (Exception var16) {
            LOGGER.error("An error occured while trying to load the skyblock items file! " + var16.getMessage());
            LOGGER.catching(var16);
         }
      } else {
         LOGGER.error("Unable to load the skyblock items file!");
      }
   }

   @aiG
   private void a(fq var1) {
      ais var2 = aiP.getSkyblockAddons();
      if ((var2.enableBazaarHelper.getValue() || var2.enableBazaarSuggestions.getValue()) && ++this.bmA / 20 > 5) {
         this.b(var2);
         this.bmA = 1;
      }
   }

   private void b(ais var1) {
      db.jp.l(() -> {
         LOGGER.debug("[BazaarData] Getting Bazaar data from server...");
         HttpGet var2 = new HttpGet("https://api.hypixel.net/skyblock/bazaar");
         var2.setHeader("User-Agent", "BadlionClient " + db.getInstance().getWrapper().getBlcVersion());

         try {
            CloseableHttpResponse var3 = net.badlion.clientcommon.util.x.bAs().execute(var2);
            Throwable var4 = null;

            try {
               Header var5 = var3.getFirstHeader("Last-Modified");
               boolean var6 = true;
               if (var5 != null && this.bmD > 0L) {
                  long var7 = DateUtils.parseDate(var5.getValue()).getTime();
                  var6 = var7 >= this.bmD;
               }

               if (var6) {
                  this.bmD = System.currentTimeMillis();
                  LOGGER.debug("[BazaarData] Got response code " + var3.getStatusLine().getStatusCode());

                  try (BufferedReader var39 = net.badlion.clientcommon.util.x.j(var3.getEntity().getContent())) {
                     this.bmC = (apO)db.iR.fromJson(var39, apO.class);
                     if (var1.enableBazaarSuggestions.getValue()) {
                        this.aFG();
                     }

                     return;
                  }
               }
            } catch (Throwable var36) {
               var4 = var36;
               throw var36;
            } finally {
               if (var3 != null) {
                  if (var4 != null) {
                     try {
                        var3.close();
                     } catch (Throwable var32) {
                        var4.addSuppressed(var32);
                     }
                  } else {
                     var3.close();
                  }
               }
            }
         } catch (Exception var38) {
            LOGGER.warn("[BazaarData] Failed to get bazaar data from the server: " + var38.getMessage());
         }
      });
   }

   private void aFG() {
      if (this.bmC != null) {
         HashMap var1 = new HashMap<>(this.bmB);

         for (Entry var3 : this.bmC.products.entrySet()) {
            apN var4 = (apN)var3.getValue();
            if (!this.bmw.containsKey(var4.productId)) {
               this.bmw.put(var4.productId, var4.productId);
               this.bmx.put(var4.productId, var4.productId);
            }

            double var5 = var4.buySummary.size() > 0 && var4.sellSummary.size() > 0 ? var4.buySummary.get(0).pricePerUnit : 0.0;
            double var7 = var4.sellSummary.size() > 0 && var4.buySummary.size() > 0 ? var4.sellSummary.get(0).pricePerUnit : 0.0;
            apM var9 = new apM(this.bmw.get(var4.productId), var5, var7, (long)var4.quickStatus.buyMovingWeek, (long)var4.quickStatus.sellMovingWeek);
            var9.ak(var9.aVs() * 0.99 - var9.aVv());
            var9.aj(var9.aVq() + var9.aVr() == 0L ? 0.0 : var9.aVq() * var9.aVr() / (10080.0 * (var9.aVq() + var9.aVr())) * var9.aVu());
            var1.put(var9.aVp(), var9);
         }

         this.bmB = this.t(var1);
      }
   }

   private Map<String, apM> t(Map<String, apM> var1) {
      LinkedList var2 = new LinkedList(var1.entrySet());
      var2.sort(Comparator.comparingDouble(var0 -> ((apM)var0.getValue()).aVt()));
      LinkedHashMap var3 = new LinkedHashMap();

      for (Entry var5 : var2) {
         var3.put(var5.getKey(), var5.getValue());
      }

      return var3;
   }

   public Map<String, apM> aFH() {
      return this.bmB;
   }

   public apO aFI() {
      return this.bmC;
   }

   public void a(apL.a var1) {
      this.bmy = var1;
   }

   public apL.a aFJ() {
      return this.bmy;
   }

   public Map<String, String> aFK() {
      if (!this.bmz) {
         this.aFF();
      }

      return this.bmw;
   }

   public Map<String, String> aFL() {
      if (!this.bmz) {
         this.aFF();
      }

      return this.bmx;
   }
}
