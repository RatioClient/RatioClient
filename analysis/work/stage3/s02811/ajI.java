package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonPrimitive;
import java.io.BufferedReader;
import java.io.ByteArrayInputStream;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.NoSuchElementException;
import java.util.Set;
import java.util.TreeMap;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.ExecutorService;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import org.apache.commons.codec.binary.Base64;
import org.apache.http.client.config.RequestConfig;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.RequestBuilder;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class ajI extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(ajI.class);
   private static final String bph = "BLClient-Skyblock/auctions.json";
   private static final String[] bpi = new String[]{
      "I", "II", "III", "IV", "V", "VI", "VII", "VIII", "IX", "X", "XI", "XII", "XIII", "XIV", "XV", "XVI", "XVII", "XIX", "XX"
   };
   private static final String[] bpj = new String[]{"sword", "fishingrod", "pickaxe", "axe", "shovel", "petitem", "travelscroll", "reforgestone", "bow"};
   private static final String[] bpk = new String[]{"COMMON", "UNCOMMON", "RARE", "EPIC", "LEGENDARY", "MYTHIC", "SPECIAL", "VERY SPECIAL"};
   private static final ExecutorService bpl = aBu.newFixedThreadPool(10, new ThreadFactoryBuilder().setNameFormat("Auction House Thread %d").build());
   private final Map<String, ajH> bpm = new ConcurrentHashMap<>();
   public final Map<String, Set<String>> bpn = new HashMap<>();
   private final Set<String> bpo = new HashSet<>();
   private final Set<String> bpp = new HashSet<>();
   private final Set<String> bpq = new HashSet<>();
   private String bpr = null;
   private final Map<String, Vg> bps = new HashMap<>();
   private final Map<Pattern, Long> bpt = new HashMap<>();
   public final TreeMap<String, Map<Integer, Set<String>>> bpu = new TreeMap<>();
   private LinkedList<Integer> bpv = null;
   private final File bpw;
   private long bpx = 0L;
   private long bpy = 0L;
   private long bpz = 0L;
   private long bpA = 0L;
   private long bpB = 0L;
   private long bpC = 0L;
   private long bpD = 0L;
   private long bpE = 0L;
   public int bpF = 0;
   public int bpG = 0;
   public int bpH = 0;
   public int bpI = 0;
   public int bpJ = 0;
   public int bpK = 0;
   private Set<String> bpL = new HashSet<>();
   private List<String> bpM = new ArrayList<>();
   private boolean bpN = false;
   public boolean bpO = false;
   private boolean bpP;
   private Va bpQ;
   public long bpR;
   private String bpS = "";
   private String bpT = "";
   private int bpU = -1;
   private final ExecutorService bpV = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Auction House Thread").build());
   public String bpW;
   @aiG
   private final ajZ.a bpX = new ajZ.a().aHW().b(Pattern.compile("Bid of (?<amount>([0-9.,]*)) coins placed for (?<item>(.+))!")).a((var1, var2) -> {
      String var3 = var2.group("item");
      if (Pattern.compile("[0-9]+x .+").matcher(var3).matches()) {
         var3 = var3.split(" ", 2)[1];
      }

      this.ho(var1.bqz);
      this.hn(var3);
      this.fq(Integer.parseInt(var2.group("amount").replaceAll(",", "")));
   });

   public ajI() {
      this.bpw = new File(db.minecraft.UE(), "BLClient-Skyblock/auctions.json");
      this.aFF();
   }

   public void aFF() {
      if (this.bpw.isFile()) {
         ajR var1 = null;

         try (BufferedReader var2 = net.badlion.clientcommon.util.x.w(this.bpw)) {
            var1 = (ajR)db.iR.fromJson(var2, ajR.class);
         } catch (Exception var15) {
            LOGGER.error("Failed to auction values : " + var15.getMessage(), var15);
         }

         if (var1 != null && var1.aHD() != null) {
            this.bpm.putAll(var1.aHD());
            this.bpo.addAll(var1.aHD().keySet());
         }
      }
   }

   public void aHl() {
      this.bpE = 0L;
      this.bpv = null;
      this.bpm.clear();
      this.bpn.clear();
      this.bpu.clear();
   }

   @aiK(
      aDT = 5
   )
   public void tick() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var1.isEnabled() && var1.auctionHouse.getValue()) {
         long var2 = System.currentTimeMillis();
         if (!asw.isOnSkyblock()) {
            if (var2 - this.bpB > 300000L) {
               this.aHl();
            }
         } else {
            if (var2 - this.bpx > 60000L) {
               this.bpx = var2;
               this.aHo();
            }

            if (var2 - this.bpy > 10000L) {
               this.bpy = var2;
               this.aHn();
               this.aHm();
            }

            if (var2 - this.bpA > 60000L) {
               this.bpA = var2;
               this.cleanup();
            }

            if (var2 - this.bpz > 60000L) {
               this.bpz = var2;
               this.aHp();
            }

            if (var2 - this.bpB > 300000L) {
               this.bpB = var2 - 240000L;
            }

            if (var2 - this.bpC > 300000L) {
               this.bpC = var2;
            }

            if (var2 - this.bpD > 120000L) {
               this.bpD = var2;
            }
         }
      }
   }

   public String hi(String var1) {
      return var1.length() != 32
         ? var1
         : var1.substring(0, 8) + "-" + var1.substring(8, 12) + "-" + var1.substring(12, 16) + "-" + var1.substring(16, 20) + "-" + var1.substring(20, 32);
   }

   private void aHm() {
      this.bpp.retainAll(this.bpo);
      this.bpq.retainAll(this.bpo);

      for (String var2 : this.bpo) {
         ajH var3 = this.bpm.get(var2);
         String var4 = null;
         if (!this.bpp.contains(var2) && var3 != null && var3.end - System.currentTimeMillis() < 300000L) {
            var4 = WY.YELLOW + LC.b("The {0} you have bid on is ending soon! Click here to view.", var3.la().getDisplayName() + WY.YELLOW);
            this.bpp.add(var2);
         }

         if (!this.bpq.contains(var2) && var3 != null && var3.end < System.currentTimeMillis()) {
            var4 = WY.YELLOW + LC.b("The {0} you have bid on (might) have ended! Click here to view.", var3.la().getDisplayName() + WY.YELLOW);
            this.bpq.add(var2);
         }

         if (var4 != null) {
            Xl var5 = net.badlion.clientcommon.util.ab.mr(var4);
            Xu var6 = var5.ajw();
            var6.c(UV.a.RUN_COMMAND, "/viewauction " + this.hi(var2));
            var6.c(UW.a.SHOW_TEXT, WY.getComponentWithFormattingCodesFromParagraph(WY.YELLOW + LC.b("View auction")));
            var5.c(var6);
            db.minecraft.UP().f(var5);
         }
      }
   }

   private void cleanup() {
      this.bpV.submit(new ajJ(this));
   }

   private void f(Set<String> var1) {
      this.bpm.keySet().removeAll(var1);

      for (Map var3 : this.bpu.values()) {
         for (Set var5 : var3.values()) {
            var5.removeAll(var1);
         }
      }

      for (Set var7 : this.bpn.values()) {
         var7.removeAll(var1);
      }
   }

   private void aHn() {
      if (this.bpv != null && !this.bpv.isEmpty()) {
         if (this.bpE != 0L && (System.currentTimeMillis() - this.bpE) % 60000L <= 15000L) {
            while (!this.bpv.isEmpty()) {
               try {
                  int var1 = this.bpv.pop();
                  this.fp(var1);
               } catch (NoSuchElementException var2) {
               }
            }
         }
      }
   }

   private void aHo() {
      if (this.bpv == null) {
         this.fp(0);
      }
   }

   public void aHp() {
      try {
         this.bpG = this.bpn.size();
         HashSet var1 = new HashSet();

         for (Set var3 : this.bpn.values()) {
            var1.addAll(var3);
         }

         this.bpI = var1.size();
         this.bpH = this.bpu.size();
         var1 = new HashSet();

         for (Map var9 : this.bpu.values()) {
            for (Set var5 : var9.values()) {
               var1.addAll(var5);
            }
         }

         this.bpJ = var1.size();
      } catch (Exception var6) {
         var6.printStackTrace();
      }
   }

   public int a(String var1, boolean var2, String... var3) {
      String[] var4 = var1.split("\n");

      for (int var5 = var4.length - 1; var5 >= 0; var5--) {
         String var6 = var4[var5].trim();

         for (String var10 : bpk) {
            for (int var11 = 0; var11 < var3.length; var11++) {
               if (var2) {
                  if (var6.contains(var10 + " " + var3[var11])) {
                     return var11;
                  }

                  if (var6.contains(var10 + " DUNGEON " + var3[var11])) {
                     return var11;
                  }
               } else {
                  if (var6.endsWith(var10 + " " + var3[var11])) {
                     return var11;
                  }

                  if (var6.endsWith(var10 + " DUNGEON " + var3[var11])) {
                     return var11;
                  }
               }
            }
         }
      }

      return -1;
   }

   private void k(JsonObject var1) {
      if (this.bpr == null) {
         this.bpr = db.minecraft.UP().WI().toString().replaceAll("-", "");
      }

      String var2 = var1.get("uuid").getAsString();
      String var3 = var1.get("auctioneer").getAsString();
      long var4 = var1.get("end").getAsLong();
      double var6 = var1.get("starting_bid").getAsDouble();
      double var8 = var1.get("highest_bid_amount").getAsDouble();
      int var10 = var1.get("bids").getAsJsonArray().size();
      boolean var11 = false;
      if (var1.has("bin")) {
         var11 = var1.get("bin").getAsBoolean();
      }

      String var12 = var1.get("category").getAsString();
      String var13 = var1.get("extra").getAsString().toLowerCase(Locale.ROOT);
      String var14 = var1.get("item_name").getAsString();
      String var15 = var1.get("item_lore").getAsString();
      String var16 = var1.get("item_bytes").getAsString();
      String var17 = var1.get("tier").getAsString();
      if (var17.equals("SUPREME")) {
         var17 = "DIVINE";
      }

      JsonArray var18 = var1.get("bids").getAsJsonArray();
      this.bpL.add(var2);

      try {
         VN var19;
         try {
            var19 = db.minecraft.Vp().f(new ByteArrayInputStream(Base64.decodeBase64(var16)));
         } catch (IOException var32) {
            return;
         }

         VN var20 = var19.n("i", 10).cY(0).en("tag");
         String var21 = this.p(var20);
         VN var22 = var20.en("display");
         if (var22.m("Lore", 9)) {
            VO var23 = db.minecraft.Vp().adx();

            for (String var27 : var15.split("\n")) {
               VN var28 = db.minecraft.Vp().adw();
               var28.setString("Value", var27);
               var23.g(var28);
            }

            var22.a("Lore", var23);
         }

         var20.a("display", var22);
         var19.n("i", 10).cY(0).a("tag", var20);
         if (var14.equals("Attribute Shard") && var15.contains("\n")) {
            String var34 = WY.getTextWithoutFormattingCodes(var15.split("\n")[0]);
            if (var34.contains("✖")) {
               var34 = var34.replace(" ✖", "");
            }

            String[] var38 = var34.split(" ");
            if (var38.length >= 2) {
               String var42 = var38[var38.length - 1];
               if (!var42.equals("the")) {
                  VN var48 = db.minecraft.Vp().adw();
                  VN var54 = db.minecraft.Vp().adw();
                  StringBuilder var61 = new StringBuilder();

                  for (int var29 = 0; var29 < var38.length - 1; var29++) {
                     var61.append(var38[var29]);
                     var61.append(" ");
                  }

                  var34 = var61.substring(0, var61.lastIndexOf(" ")).toLowerCase(Locale.ROOT);
                  var42 = net.badlion.clientcommon.util.bZ.parseString(var38[var38.length - 1]);

                  try {
                     var48.o(var34, Integer.parseInt(var42));
                     var54.a("enchantments", var48);
                     var20.a("ExtraAttributes", var54);
                  } catch (NumberFormatException var31) {
                     LOGGER.error("Error parsing auction enchantment {} {} {}", var14, var61, var15, var31);
                  }

                  var13 = var13 + " " + var34;
                  var20.a("ench", db.minecraft.Vp().adx());
               }
            }
         }

         if (var20.m("ExtraAttributes", 10)) {
            VN var36 = var20.en("ExtraAttributes");
            if (var36.m("enchantments", 10)) {
               VN var39 = var36.en("enchantments");

               for (String var49 : var39.ady()) {
                  String var55 = var49.toLowerCase(Locale.ROOT).replace("ultimate_", "").replace("_", " ");
                  int var62 = var39.ek(var49);
                  String var65;
                  if (var62 >= 1 && var62 <= 20) {
                     var65 = bpi[var62 - 1];
                  } else {
                     var65 = String.valueOf(var62);
                  }

                  var13 = var13.replace(var55, var55 + " " + var65);
               }
            }
         }

         int var37 = 0;

         for (String var56 : var13.split(" ")) {
            var56 = WY.stripColorCodesIncludingInvalid(var56).toLowerCase(Locale.ROOT);
            if (var56.length() > 0) {
               Object var63 = this.bpu.get(var56);
               if (var63 == null) {
                  this.bpu.put(var56, (Map<Integer, Set<String>>)(var63 = new HashMap()));
               }

               Object var66 = (Set)var63.get(var37);
               if (var66 == null) {
                  var63.put(var37, var66 = new HashSet());
               }

               var66.add(var2);
            }

            var37++;
         }

         ArrayList var41 = new ArrayList();

         for (int var46 = 0; var46 < var18.size(); var46++) {
            JsonObject var51 = var18.get(var46).getAsJsonObject();
            ajQ var58 = new ajQ(
               var51.get("auction_id").getAsString(), var51.get("bidder").getAsString(), var51.get("amount").getAsLong(), var51.get("timestamp").getAsLong()
            );
            if (var58.aHA().equalsIgnoreCase(this.bpr)) {
               this.bpo.add(var2);
            }

            var41.add(var58);
         }

         int var47 = -1;
         if (this.a(var15, true, "DUNGEON") >= 0) {
            var47 = 0;
            int var59 = 0;

            int var52;
            while ((var52 = var14.indexOf(10026, var59)) != -1) {
               var47++;
               var59 = var52 + 1;
            }
         }

         String var53 = var12;
         int var60 = this.a(var15, true, "SWORD", "FISHING ROD", "PICKAXE", "AXE", "SHOVEL", "PET ITEM", "TRAVEL SCROLL", "REFORGE STONE", "BOW");
         if (var60 >= 0 && var60 < bpj.length) {
            var53 = bpj[var60];
         }

         if (var53.equals("consumables") && var13.contains("enchanted book")) {
            var53 = "ebook";
         }

         if (var53.equals("consumables") && var13.endsWith("potion")) {
            var53 = "potion";
         }

         if (var53.equals("misc") && var13.contains("rune")) {
            var53 = "rune";
         }

         if (var53.equals("misc") && var15.split("\n")[0].endsWith("Furniture")) {
            var53 = "furniture";
         }

         if (var15.split("\n")[0].endsWith("Pet") || var15.split("\n")[0].endsWith("Mount")) {
            var53 = "pet";
         }

         if (var16 == null) {
            return;
         }

         ajH var64 = new ajH(var3, var4, var6, var8, var10, var11, var53, var17, var47, var16, var41);
         if (var20.ej("ench")) {
            var64.enchLevel = 1;
            if (var20.m("ExtraAttributes", 10)) {
               VN var67 = var20.en("ExtraAttributes");
               int var30 = var67.ek("hot_potato_count");
               if (var30 == 10) {
                  var64.enchLevel = 2;
               }
            }
         }

         this.bpm.put(var2, var64);
         if (!this.bpn.containsKey(var21)) {
            HashSet var68 = new HashSet();
            var68.add(var2);
            this.bpn.put(var21, var68);
         } else {
            this.bpn.get(var21).add(var2);
         }
      } catch (Exception var33) {
         var33.printStackTrace();
      }
   }

   private void fp(int var1) {
      this.a(null, "skyblock/auctions", Collections.singletonMap("page", Integer.toString(var1)), new ajL(this, var1), new ajM(this, var1));
   }

   public JsonObject l(VN var1) {
      return this.m(var1.n("i", 10).cY(0));
   }

   public JsonObject m(VN var1) {
      if (var1.ady().size() == 0) {
         return null;
      } else {
         short var2 = var1.getShort("id");
         short var3 = var1.getShort("Damage");
         short var4 = var1.getShort("Count");
         var1 = var1.en("tag");
         if (var2 == 141) {
            var2 = 391;
         }

         String var5 = this.p(var1);
         if (var5 == null) {
            return null;
         } else {
            VN var6 = var1.en("display");
            String[] var7 = this.n(var1);
            Ve var8 = db.minecraft.UW().cO(var2);
            String var9 = "null";
            if (var8 != null) {
               if (db.getInstance().fr().is1_14AndUp()) {
                  var9 = "minecraft:" + net.badlion.clientcommon.util.ba.idToNewName(var2, var3);
               } else {
                  var9 = db.minecraft.UW().cN(var8.aap());
               }
            }

            String var10 = var6.getString("Name");
            JsonObject var11 = new JsonObject();
            var11.addProperty("internalname", var5);
            var11.addProperty("itemid", var9);
            var11.addProperty("displayname", var10);
            if (var1.m("ExtraAttributes", 10)) {
               VN var12 = var1.en("ExtraAttributes");
               byte[] var13 = null;

               for (String var15 : var12.ady()) {
                  if (var15.endsWith("backpack_data") || var15.equals("new_year_cake_bag_data")) {
                     var13 = var12.getByteArray(var15);
                     break;
                  }
               }

               if (var13 != null) {
                  JsonArray var22 = new JsonArray();

                  for (byte var18 : var13) {
                     var22.add(new JsonPrimitive(var18));
                  }

                  var11.add("item_contents", var22);
               }

               if (var12.ej("dungeon_item_level")) {
                  var11.addProperty("dungeon_item_level", var12.ek("dungeon_item_level"));
               }

               VN var23 = var12.en("enchantments");
               if (var23 != null) {
                  JsonObject var26 = new JsonObject();

                  for (String var30 : var23.ady()) {
                     var26.addProperty(var30, var23.ek(var30));
                  }

                  var11.add("enchantments", var26);
               }
            }

            if (var7 != null && var7.length > 0) {
               JsonArray var20 = new JsonArray();

               for (String var29 : var7) {
                  var20.add(new JsonPrimitive(var29));
               }

               var11.add("lore", var20);
            }

            var11.addProperty("damage", Integer.valueOf(var3));
            if (var4 > 1) {
               var11.addProperty("count", Integer.valueOf(var4));
            }

            if (var1.ej("SkullOwner")) {
               var11.addProperty("SkullOwnerId", var1.en("SkullOwner").getString("Id"));
               var11.addProperty("SkullOwnerProperties", var1.en("SkullOwner").en("Properties").n("textures", 10).cY(0).getString("Value"));
            }

            if (var1.en("display").ej("color")) {
               var11.addProperty("color", var1.en("display").ek("color"));
            }

            return var11;
         }
      }
   }

   public String[] n(VN var1) {
      String[] var2 = new String[0];
      VN var3 = var1.en("display");
      if (var3.m("Lore", 9)) {
         VO var4 = var3.n("Lore", 8);
         if (var4.adA() == 0) {
            var4 = var3.n("Lore", 10);
         }

         var2 = new String[var4.adA()];

         for (int var5 = 0; var5 < var4.adA(); var5++) {
            var2[var5] = var4.cZ(var5);
         }
      } else if (var3.m("Lore", 10)) {
         VO var6 = var3.n("Lore", 10);
         var2 = new String[var6.adA()];

         for (int var7 = 0; var7 < var6.adA(); var7++) {
            var2[var7] = var6.cZ(var7);
         }
      }

      return var2;
   }

   public String o(VN var1) {
      StringBuilder var2 = new StringBuilder();
      VN var3 = var1.en("display");
      if (db.getInstance().fr().is1_20_6AndUp()) {
         var3 = var1.en("components");
      }

      if (var3.m("Lore", 9)) {
         VO var4 = var3.n("Lore", 8);
         if (var4.adA() == 0) {
            var4 = var3.n("Lore", 10);
         }

         for (int var5 = 0; var5 < var4.adA(); var5++) {
            var2.append(var4.cZ(var5)).append(" ");
         }
      } else if (var3.m("Lore", 10)) {
         VO var6 = var3.n("Lore", 10);

         for (int var8 = 0; var8 < var6.adA(); var8++) {
            var2.append(var6.cZ(var8)).append(" ");
         }
      } else if (var3.ej("minecraft:lore")) {
         VO var7 = var3.em("minecraft:lore");

         for (int var9 = 0; var9 < var7.adA(); var9++) {
            var2.append(var7.cZ(var9)).append(" ");
         }
      }

      return var2.toString();
   }

   public String p(VN var1) {
      String var2 = null;
      if (var1 != null && var1.m("ExtraAttributes", 10)) {
         VN var3 = var1.en("ExtraAttributes");
         if (var3.m("id", 8)) {
            var2 = var3.getString("id").replaceAll(":", "-");
         }

         if ("PET".equals(var2)) {
            String var4 = var3.getString("petInfo");
            if (var4.length() > 0) {
               JsonObject var5 = (JsonObject)db.iR.fromJson(var4, JsonObject.class);
               var2 = var5.get("type").getAsString();
               String var6 = var5.get("tier").getAsString();
               switch (var6) {
                  case "COMMON":
                     var2 = var2 + ";0";
                     break;
                  case "UNCOMMON":
                     var2 = var2 + ";1";
                     break;
                  case "RARE":
                     var2 = var2 + ";2";
                     break;
                  case "EPIC":
                     var2 = var2 + ";3";
                     break;
                  case "LEGENDARY":
                     var2 = var2 + ";4";
               }
            }
         }

         if ("ENCHANTED_BOOK".equals(var2)) {
            VN var9 = var3.en("enchantments");
            Iterator var13 = var9.ady().iterator();
            if (var13.hasNext()) {
               String var15 = (String)var13.next();
               var2 = var15.toUpperCase(Locale.ROOT) + ";" + var9.ek(var15);
            }
         }

         if ("RUNE".equals(var2) || "UNIQUE_RUNE".equals(var2)) {
            VN var10 = var3.en("runes");
            Iterator var14 = var10.ady().iterator();
            if (var14.hasNext()) {
               String var16 = (String)var14.next();
               var2 = var2 + ":" + var16.toUpperCase(Locale.ROOT) + ":" + var10.ek(var16);
            }
         }

         if ("PARTY_HAT_CRAB".equals(var2) || "PARTY_HAT_CRAB_ANIMATED".equals(var2)) {
            String var11 = var3.getString("party_hat_color");
            if (var11 != null) {
               var2 = var2 + "_" + var11.toUpperCase(Locale.ROOT);
            }
         }

         if ("PARTY_HAT_SLOTH".equals(var2)) {
            String var12 = var3.getString("party_hat_emoji");
            if (var12 != null) {
               var2 = var2 + "_" + var12.toUpperCase(Locale.ROOT);
            }
         }
      }

      return var2;
   }

   @NotNull
   public Vg a(JsonObject var1, boolean var2) {
      return this.a(var1, var2, true, false);
   }

   @NotNull
   public Vg a(JsonObject var1, boolean var2, boolean var3, boolean var4) {
      if (var1 == null) {
         return db.minecraft.UW().a(Vl.PAINTING, 1, 10);
      } else {
         String var5 = var1.get("internalname").getAsString();
         if (var2) {
            if (this.bps.containsKey(var5)) {
               Vg var6 = this.bps.get(var5);
               if (!var6.isEmpty()) {
                  return var6.aaL();
               }

               if (var4) {
                  return Vm.aLl;
               }
            } else if (var4) {
               this.bps.put(var5, null);
               bpl.submit(new ajN(this, var1, var3));
               return Vm.aLl;
            }
         }

         Vg var15;
         if (db.minecraft.UW().n(db.jd.dY(var1.get("itemid").getAsString())) != null) {
            var15 = var1.get("itemid") != null ? db.minecraft.UW().b(db.minecraft.UW().n(db.jd.dY(var1.get("itemid").getAsString()))) : Vm.aLl;
         } else {
            var15 = var1.get("itemid") != null ? db.minecraft.UW().b(db.minecraft.UW().l(db.jd.dY(var1.get("itemid").getAsString())).akD()) : Vm.aLl;
         }

         if (!var15.isEmpty() && var1.has("count")) {
            var15.cQ(var1.get("count").getAsInt());
         }

         if (!var15.isEmpty() && var15.kC() == null) {
            var15 = db.minecraft.UW().a(UX.STONE, 0, 255);
         } else if (!var15.isEmpty()) {
            if (var1.has("damage")) {
               var15.cP(var1.get("damage").getAsInt());
            }

            VN var7 = db.minecraft.Vp().adw();
            VN var8 = db.minecraft.Vp().adw();
            boolean var9 = false;
            boolean var10 = false;
            if (var1.has("dungeon_item_level")) {
               var8.o("dungeon_item_level", var1.get("dungeon_item_level").getAsInt());
               var10 = true;
            }

            if (var1.has("enchantments")) {
               VN var11 = db.minecraft.Vp().adw();

               for (Entry var13 : var1.getAsJsonObject("enchantments").entrySet()) {
                  var11.o((String)var13.getKey(), ((JsonElement)var13.getValue()).getAsInt());
               }

               var8.a("enchantments", var11);
               var10 = true;
            }

            if (var1.has("SkullOwnerId") && var1.has("SkullOwnerProperties")) {
               VN var16 = db.minecraft.Vp().adw();
               VN var18 = db.minecraft.Vp().adw();
               VO var21 = db.minecraft.Vp().adx();
               if (db.getInstance().fr().is1_16AndUp()) {
                  var16.b("Id", asA.kd(var1.get("SkullOwnerId").getAsString()));
               } else {
                  var16.setString("Id", var1.get("SkullOwnerId").getAsString());
               }

               var16.a("Properties", var18);
               var18.a("textures", var21);
               VN var14 = db.minecraft.Vp().adw();
               var14.setString("Value", var1.get("SkullOwnerProperties").toString());
               var21.g(var14);
               var7.a("SkullOwner", var16);
               var9 = true;
            }

            if (var10) {
               var7.a("ExtraAttributes", var8);
               var9 = true;
            }

            if (var9) {
               var15.e(var7);
            }

            HashMap var17 = new HashMap();
            if (var3) {
               var17 = this.a(var15.aaN(), -1);
               String var19 = var1.get("displayname").getAsString();

               for (Entry var25 : var17.entrySet()) {
                  var19 = var19.replace("{" + (String)var25.getKey() + "}", (CharSequence)var25.getValue());
               }

               var15.dR(var19);
            }

            if (var1.has("lore")) {
               ArrayList var20 = new ArrayList();

               for (JsonElement var26 : var1.get("lore").getAsJsonArray()) {
                  var20.add(var26.getAsString());
               }

               VN var24;
               if (var15.aaN() != null && var15.aaN().ej("display")) {
                  var24 = var15.aaN().en("display");
               } else {
                  var24 = db.minecraft.Vp().adw();
               }

               var24.a("Lore", this.a(var1.get("lore").getAsJsonArray(), var17));
               VN var27 = var15.aaN() != null ? var15.aaN() : db.minecraft.Vp().adw();
               var27.a("display", var24);
               var15.e(var27);
            }

            if (var1.has("color")) {
               var15.cR(var1.get("color").getAsInt());
            }
         }

         if (var2) {
            this.bps.put(var5, var15);
         }

         return var15;
      }
   }

   public VO a(JsonArray var1, HashMap<String, String> var2) {
      VO var3 = db.minecraft.Vp().adx();

      for (JsonElement var5 : var1) {
         String var6 = var5.getAsString();
         if (!var6.contains("Click to view recipes!") && !var6.contains("Click to view recipe!")) {
            for (Entry var8 : var2.entrySet()) {
               var6 = var6.replace("{" + (String)var8.getKey() + "}", (CharSequence)var8.getValue());
            }

            VN var9 = db.minecraft.Vp().adw();
            var9.setString("Value", var6);
            var3.g(var9);
         }
      }

      return var3;
   }

   public HashMap<String, String> a(VN var1, int var2) {
      String var3 = null;
      String var4 = null;
      if (var1 != null && var1.ej("ExtraAttributes")) {
         VN var5 = var1.en("ExtraAttributes");
         if (var5.ej("petInfo")) {
            String var6 = var5.getString("petInfo");
            JsonObject var7 = (JsonObject)db.iR.fromJson(var6, JsonObject.class);
            var3 = var7.get("type").getAsString();
            var4 = var7.get("tier").getAsString();
            if (var7.has("heldItem")) {
               String var8 = var7.get("heldItem").getAsString();
               if (var8.equals("PET_ITEM_TIER_BOOST")) {
                  switch (var4) {
                     case "COMMON":
                        var4 = "UNCOMMON";
                        break;
                     case "UNCOMMON":
                        var4 = "RARE";
                        break;
                     case "RARE":
                        var4 = "EPIC";
                        break;
                     case "EPIC":
                        var4 = "LEGENDARY";
                  }
               }
            }
         }
      }

      return this.b(var3, var4, var2);
   }

   public HashMap<String, String> b(String var1, String var2, int var3) {
      Map var4 = null;
      if (var1 != null && var2 != null) {
         var4 = ais.bhx.aGg();
      }

      HashMap var5 = new HashMap();
      if (var3 < 1) {
         var5.put("LVL", "1➡100");
      } else {
         var5.put("LVL", "" + var3);
      }

      if (var4 != null && var4.containsKey(var1)) {
         Map var6 = (Map)var4.get(var1);
         asF var7 = asF.COMMON;

         try {
            var7 = asF.valueOf(var2);
         } catch (IllegalArgumentException var21) {
         }

         if (var6.containsKey(var7)) {
            JsonObject var8 = ((JsonObject)var6.get(var7)).getAsJsonObject();
            if (var8 == null || !var8.has("1") || !var8.has("100")) {
               return var5;
            }

            JsonObject var9 = var8.get("1").getAsJsonObject();
            JsonObject var10 = var8.get("100").getAsJsonObject();
            if (var3 < 1) {
               JsonArray var11 = var9.get("otherNums").getAsJsonArray();
               JsonArray var12 = var10.get("otherNums").getAsJsonArray();

               for (int var13 = 0; var13 < var12.size(); var13++) {
                  var5.put(
                     "" + var13,
                     this.G(Math.floor(var11.get(var13).getAsFloat() * 10.0F) / 10.0) + "➡" + this.G(Math.floor(var12.get(var13).getAsFloat() * 10.0F) / 10.0)
                  );
               }

               for (Entry var14 : var10.get("statNums").getAsJsonObject().entrySet()) {
                  int var15 = (int)Math.floor(((JsonElement)var14.getValue()).getAsFloat());
                  int var16 = (int)Math.floor(var9.get("statNums").getAsJsonObject().get((String)var14.getKey()).getAsFloat());
                  String var17 = (var16 > 0 ? "+" : "") + var16 + "➡" + var15;
                  var5.put(var14.getKey(), var17);
               }
            } else {
               float var22 = (100 - var3) / 99.0F;
               float var23 = (var3 - 1) / 99.0F;
               JsonArray var25 = var9.get("otherNums").getAsJsonArray();
               JsonArray var26 = var10.get("otherNums").getAsJsonArray();

               for (int var27 = 0; var27 < var26.size(); var27++) {
                  float var29 = var25.get(var27).getAsFloat() * var22 + var26.get(var27).getAsFloat() * var23;
                  var5.put("" + var27, this.G(Math.floor(var29 * 10.0F) / 10.0));
               }

               for (Entry var30 : var10.get("statNums").getAsJsonObject().entrySet()) {
                  float var31 = ((JsonElement)var30.getValue()).getAsFloat();
                  float var18 = var9.get("statNums").getAsJsonObject().get((String)var30.getKey()).getAsFloat();
                  float var19 = var18 * var22 + var31 * var23;
                  String var20 = (var18 > 0.0F ? "+" : "") + (int)Math.floor(var19);
                  var5.put(var30.getKey(), var20);
               }
            }
         }
      }

      return var5;
   }

   public String G(double var1) {
      return var1 % 1.0 == 0.0 ? String.valueOf((int)var1) : String.valueOf(var1);
   }

   public void a(String var1, String var2, Map<String, String> var3, adM<JsonObject> var4, Runnable var5) {
      this.a(this.a(var1 != null ? var1.trim() : null, var2, var3), var4, var5);
   }

   public void a(String var1, adM<JsonObject> var2, Runnable var3) {
      this.bpV.submit(new ajO(this, var2, var1, var3));
   }

   public boolean aHq() {
      Wr var1 = db.minecraft.US();
      if (var1 != null && var1.afN()) {
         String var2 = var1.afP().ZQ().trim();
         return var2.contains("Auction View") || var2.contains("BIN Auction View");
      } else {
         return false;
      }
   }

   public JsonObject hj(String var1) {
      CloseableHttpResponse var2 = net.badlion.clientcommon.util.x.bAs()
         .execute(
            RequestBuilder.get().setUri(var1).setConfig(RequestConfig.custom().setConnectTimeout(10000).setConnectionRequestTimeout(10000).build()).build()
         );
      Throwable var3 = null;

      JsonObject var6;
      try (BufferedReader var4 = net.badlion.clientcommon.util.x.j(var2.getEntity().getContent())) {
         var6 = (JsonObject)db.iR.fromJson(var4, JsonObject.class);
      } catch (Throwable var31) {
         var3 = var31;
         throw var31;
      } finally {
         if (var2 != null) {
            if (var3 != null) {
               try {
                  var2.close();
               } catch (Throwable var27) {
                  var3.addSuppressed(var27);
               }
            } else {
               var2.close();
            }
         }
      }

      return var6;
   }

   public String a(String var1, String var2, Map<String, String> var3) {
      StringBuilder var4 = new StringBuilder("https://api.hypixel.net/" + var2);
      boolean var5 = true;

      for (Entry var7 : var3.entrySet()) {
         if (var5 && var1 == null) {
            var4.append("?");
            var5 = false;
         } else {
            var4.append("&");
         }

         var4.append((String)var7.getKey()).append("=").append((String)var7.getValue());
      }

      return var4.toString();
   }

   public Map<String, ajH> aHr() {
      return this.bpm;
   }

   public Set<String> aHs() {
      return this.bpL;
   }

   public void g(Set<String> var1) {
      this.bpL = var1;
   }

   public List<String> aHt() {
      return this.bpM;
   }

   public void a(ok var1) {
      try {
         ArrayList var2 = new ArrayList<>(this.bpL);
         Collections.sort(var2, new ajP(this, var1));
         this.bpM = var2;
      } catch (Exception var3) {
         this.bpP = true;
      }
   }

   public void fj(boolean var1) {
      this.bpN = var1;
   }

   public boolean aHu() {
      return this.bpN;
   }

   @NotNull
   public Vg hk(String var1) {
      UZ var2 = db.minecraft.US().afP();
      List var3 = var2.getContents();
      if (var3.isEmpty()) {
         return Vm.aLl;
      } else {
         Vg var4 = var2.cJ(13);
         if (!var4.isEmpty()) {
            if (WY.getTextWithoutFormattingCodes(var4.getDisplayName()).equalsIgnoreCase("loading...")) {
               return Vm.aLl;
            }

            String var5 = this.M(var4);
            if (var5 != null) {
               long var6 = this.hm(var5);
               if (var6 > 0L) {
                  ajH var8 = this.bpm.get(var1);
                  if (var8 != null) {
                     var8.end = System.currentTimeMillis() + var6;
                  }
               }
            }
         }

         this.bpQ = var2;
         return var4;
      }
   }

   @NotNull
   public Vg aHv() {
      UZ var1 = db.minecraft.US().afP();
      List var2 = var1.getContents();
      if (var2.isEmpty()) {
         return Vm.aLl;
      } else {
         Vg var3 = var1.cJ(33);
         Vg var4 = var1.cJ(31);
         if (var3.isEmpty() || var3.getDisplayName().equals(" ")) {
            if (var4.isEmpty() || var4.getDisplayName().equals(" ")) {
               return Vm.aLl;
            }

            var3 = var4;
         }

         if (WY.getTextWithoutFormattingCodes(var3.getDisplayName()).equalsIgnoreCase("loading...")) {
            return Vm.aLl;
         } else if (this.bpQ != null && this.bpQ.equals(var1)) {
            return Vm.aLl;
         } else {
            this.bpQ = var1;
            return var3;
         }
      }
   }

   public static String hl(String var0) {
      return var0.replaceAll("(?i)\\u00A7.", "");
   }

   public long hm(String var1) {
      if (this.bpt.isEmpty()) {
         Pattern var2 = Pattern.compile("([0-9]+)d");
         Pattern var3 = Pattern.compile("([0-9]+)h");
         Pattern var4 = Pattern.compile("([0-9]+)m");
         Pattern var5 = Pattern.compile("([0-9]+)s");
         this.bpt.put(var2, 86400000L);
         this.bpt.put(var3, 3600000L);
         this.bpt.put(var4, 60000L);
         this.bpt.put(var5, 1000L);
      }

      if (var1 != null) {
         long var9 = 0L;
         String var10 = hl(var1);

         for (Entry var6 : this.bpt.entrySet()) {
            Matcher var7 = ((Pattern)var6.getKey()).matcher(var10);
            if (var7.find()) {
               String var8 = var7.group(1);
               var9 += Long.parseLong(var8) * var6.getValue();
            }
         }

         return var9;
      } else {
         return -1L;
      }
   }

   public String a(Vg var1, String var2) {
      if (var1.aaM()) {
         for (String var6 : this.n(var1.aaN())) {
            if (var6.trim().startsWith(var2)) {
               return var6.substring(var2.length());
            }
         }
      }

      return null;
   }

   public void fq(int var1) {
      this.bpU = var1;
   }

   public int aHw() {
      return this.bpU;
   }

   public void hn(String var1) {
      this.bpT = var1;
   }

   public String aHx() {
      return this.bpT;
   }

   public void ho(String var1) {
      this.bpS = var1;
   }

   public String aHy() {
      return this.bpS;
   }

   public void fk(boolean var1) {
      this.bpP = var1;
   }

   public boolean aHz() {
      return this.bpP;
   }

   public String M(Vg var1) {
      return this.a(var1, WY.GRAY + "Ends in: ");
   }

   public String I(long var1) {
      StringBuilder var3 = new StringBuilder();
      int var4 = (int)(var1 / 1000L) % 60;
      int var5 = (int)(var1 / 60000L % 60L);
      int var6 = (int)(var1 / 3600000L % 24L);
      if (var6 >= 1) {
         var3.append(var6).append("h ");
      }

      if (var5 >= 1) {
         var3.append(var5).append("m ");
      }

      var3.append(var4).append("s ");
      return var3.toString();
   }
}
