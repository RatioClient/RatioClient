package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ImmutableList;
import com.google.common.collect.Multimap;
import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.math.BigDecimal;
import java.math.RoundingMode;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.Map.Entry;
import java.util.concurrent.TimeUnit;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.VO;
import net.badlion.a.Va;
import net.badlion.a.Vg;
import net.badlion.a.Vi;
import net.badlion.a.WY;
import net.badlion.a.Wk;
import net.badlion.a.Wr;
import net.badlion.a.Xl;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.aIR;
import net.badlion.a.aIS;
import net.badlion.a.aIT;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajY;
import net.badlion.a.amQ;
import net.badlion.a.amR;
import net.badlion.a.amS;
import net.badlion.a.anK;
import net.badlion.a.aoH;
import net.badlion.a.aoJ;
import net.badlion.a.arP;
import net.badlion.a.asF;
import net.badlion.a.asp;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fo;
import net.badlion.a.fq;
import net.badlion.a.nU;
import net.badlion.a.nW;
import net.badlion.a.nX;
import net.badlion.a.oE;
import net.badlion.a.oG;
import net.badlion.clientcommon.mods.misc.skyblockaddons.mods.P;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.ab;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.StringUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class z extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(C.class);
   private static final Pattern bmX = Pattern.compile("Next Upgrade: \\+([0-9]+❈) \\(([0-9,]+)/([0-9,]+)\\)");
   public static final String bmY = "TOXIC_ARROW_POISON";
   public static final String bmZ = "SKELETON_HELMET";
   public static final Pattern Ct = Pattern.compile("§7\\[Lvl [0-9]+] §(?<colorCode>.)(?<name>[A-Za-z ]+)");
   private final Multimap<String, amR> bna;
   private final Cache<String, aIT> bnb = Caffeine.newBuilder().expireAfterWrite(5L, TimeUnit.MINUTES).build();
   private List<Vg> bnc;
   private boolean bnd;
   private final amS[] bne = new amS[4];
   private final List<z.a> bnf = new ArrayList<>();
   private boolean bng = false;
   private boolean bnh;
   private final List<UUID> bni = new ArrayList<>();

   public z() {
      this.bnd = false;
      this.bna = ArrayListMultimap.create();
   }

   public Map<amQ, aIR.t> a(amQ... var1) {
      aIT var2 = (aIT)this.bnb.getIfPresent(db.minecraft.UP().WI().toString());
      if (var2 != null && var2.success) {
         List var15 = Arrays.asList(var1);
         HashMap var4 = new HashMap();
         JsonObject var5 = var2.data.get("profiles").getAsJsonObject();

         for (Entry var7 : var5.entrySet()) {
            String var8 = (String)var7.getKey();
            if (var8.equals(ais.bhA.getProfileName())) {
               for (Entry var10 : ((JsonElement)var7.getValue()).getAsJsonObject().entrySet()) {
                  amQ var11 = amQ.valueOf((String)var10.getKey());
                  if (var15.contains(var11)) {
                     JsonObject var12 = ((JsonElement)var10.getValue()).getAsJsonObject();
                     if (!var12.has("type") && !var12.has("data")) {
                        Map var16 = (Map)db.iR.fromJson(var12, new A(this).getType());
                        aIR.t var14 = new aIR.t();
                        var14.inventories.putAll(var16);
                        var4.put(var11, var14);
                     } else {
                        aIR.t var13 = new aIR.t((aIR.l)db.iR.fromJson(var12, aIR.l.class));
                        var4.put(var11, var13);
                     }
                  }
               }
            }
         }

         return var4;
      } else {
         UUID var3 = db.minecraft.UP().WI();
         if (this.bni.contains(var3)) {
            return null;
         } else {
            this.a(var3, ImmutableList.copyOf(amQ.values()), var2x -> this.bnb.put(var3.toString(), var2x));
            return null;
         }
      }
   }

   public void a(cx<Map<amQ, aIR.t>> var1, amQ... var2) {
      this.a(db.minecraft.UP().WI(), ais.bhA.getProfileName(), var1, Arrays.asList(var2));
   }

   public void a(UUID var1, String var2, cx<Map<amQ, aIR.t>> var3, List<amQ> var4) {
      aIT var5 = (aIT)this.bnb.getIfPresent(var1.toString());
      if (var5 != null) {
         db.jp.l(() -> this.a(var5, var2, var4, var3));
      } else {
         this.a(var1, ImmutableList.copyOf(amQ.values()), var5x -> {
            this.bnb.put(var1.toString(), var5x);
            this.a(var5x, var2, var4, var3);
         });
      }
   }

   private void a(aIT var1, String var2, List<amQ> var3, cx<Map<amQ, aIR.t>> var4) {
      if (!var1.success) {
         var4.update(null);
      } else {
         JsonObject var5 = var1.data.get("profiles").getAsJsonObject();
         HashMap var6 = new HashMap();

         for (Entry var8 : var5.entrySet()) {
            String var9 = (String)var8.getKey();
            if (var9.equals(var2)) {
               for (Entry var11 : ((JsonElement)var8.getValue()).getAsJsonObject().entrySet()) {
                  amQ var12 = amQ.valueOf((String)var11.getKey());
                  if (var3.contains(var12)) {
                     if (var12 == amQ.THAUMATURGY) {
                        ais.bhj.gI(((JsonElement)var11.getValue()).getAsJsonObject().get("selectedPower").toString().replace("\"", ""));
                     } else if (var12 != amQ.PETS) {
                        JsonObject var17 = ((JsonElement)var11.getValue()).getAsJsonObject();
                        if (!var17.has("type") && !var17.has("data")) {
                           Map var19 = (Map)db.iR.fromJson(var17, new B(this).getType());
                           aIR.t var20 = new aIR.t();
                           var20.inventories.putAll(var19);
                           var6.put(var12, var20);
                        } else {
                           aIR.t var18 = new aIR.t((aIR.l)db.iR.fromJson(var17, aIR.l.class));
                           var6.put(var12, var18);
                        }
                     } else {
                        JsonArray var13 = ((JsonElement)var11.getValue()).getAsJsonArray();
                        ArrayList var14 = new ArrayList();

                        for (int var15 = 0; var15 < var13.size(); var15++) {
                           aIR.u var16 = (aIR.u)db.iR.fromJson(var13.get(var15), aIR.u.class);
                           var14.add(var16);
                        }

                        anK.bBQ.pets = var14;
                     }
                  }
               }
            }
         }

         var4.update(var6);
      }
   }

   private void a(UUID var1, List<amQ> var2, cx<aIT> var3) {
      this.bni.add(var1);
      db.jp.l(() -> {
         LOGGER.debug("Requesting inventory types: " + StringUtils.join(var2, ", ") + " from: " + var1.toString());
         aIS var4 = new aIS();
         var4.uuid = var1;
         var4.inventories = var2;
         String var5 = db.getInstance().getWrapper().getHypixelData(db.iR.toJson(var4));
         LOGGER.debug("Received inventory response: \"" + var5 + "\"");
         var3.update(db.iR.fromJson(var5, aIT.class));
         db.minecraft.q(() -> this.bni.remove(var1));
      });
   }

   @aiG(
      aDQ = aiG.a.HIGH
   )
   private void d(fq var1) {
      P.aUg();
      Wr var2 = db.minecraft.US();
      if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().enableItemsUi.isTrue()) {
         boolean var3 = db.getInstance().fI().p(oE.class);
         if (var2 != null
            && (var2.afJ() == Wk.CONTAINER || var2.afJ() == Wk.CHEST || var2.afJ().isInventoryType())
            && !var3
            && !db.getInstance().fI().p(nU.class)) {
            if (arP.c(var2.afP())) {
               return;
            }

            if (!ais.bia.C(nW.class)) {
               return;
            }

            db.getInstance().fI().k(nU.class);
         }
      }

      if (var2 == null && !db.getInstance().fI().p(nX.class) && db.getInstance().fI().p(nU.class) || !ais.bia.C(nW.class)) {
         db.getInstance().fI().o(nU.class);
      }
   }

   @aiK(
      aDT = 5
   )
   private void aFN() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         Vg var2 = var1.cI(4);
         if (!var2.isEmpty() && "SKELETON_HELMET".equals(asp.ad(var2))) {
            this.bnd = true;
            return;
         }
      }

      this.bnd = false;
   }

   @aiK(
      aDT = 5
   )
   private void aFO() {
      if (db.minecraft.US() == null
         && ais.aCv()
         && (!asw.isInDungeon() || System.currentTimeMillis() - ais.bhD.aJc() > 1000L && System.currentTimeMillis() - ais.bhD.aJd() > 1000L)) {
         Vg[] var1 = db.minecraft.UP().YF().getContents().toArray(new Vg[0]);
         List var2 = this.b(var1);
         HashMap var3 = new HashMap();
         HashMap var4 = new HashMap();
         Pair var5 = new Pair<>(0, null);
         if (this.bnc != null) {
            for (int var6 = 0; var6 < var2.size(); var6++) {
               if (var6 != 8) {
                  Vg var7 = this.bnc.get(var6);
                  Vg var8 = (Vg)var2.get(var6);
                  if (var7 != null && !var7.isEmpty()) {
                     int var9 = (Integer)this.a(var3, var7.getDisplayName(), var5).getA() + var7.getStackSize();
                     Optional var10 = var7.aaO();
                     var3.put(var7.getDisplayName(), new Pair<>(var9, var10.orElse(null)));
                  }

                  if (var8 != null && !var8.isEmpty()) {
                     if (var8.getDisplayName().contains(" " + WY.DARK_GRAY + "x")) {
                        String var19 = var8.getDisplayName().substring(0, var8.getDisplayName().lastIndexOf(" "));
                        var8.dR(var19);
                     }

                     int var20 = (Integer)this.a(var4, var8.getDisplayName(), var5).getA() + var8.getStackSize();
                     Optional var23 = var8.aaO();
                     var4.put(var8.getDisplayName(), new Pair<>(var20, var23.orElse(null)));
                  }
               }
            }

            LinkedList var15 = new LinkedList();
            HashSet var16 = new HashSet(var3.keySet());
            var16.addAll(var4.keySet());

            for (String var21 : var16) {
               Pair var24 = this.a(var3, var21, var5);
               Pair var11 = this.a(var4, var21, var5);
               int var12 = (Integer)var11.getA() - (Integer)var24.getA();
               if (var12 != 0) {
                  var15.add(new amR(var21, var11.getB() != null ? (VN)var11.getB() : (VN)var24.getB(), var12));
               }
            }

            ais.bhF.W(var15);
            ais.bhH.ac(var15);
            ais.bhM.W(var15);
            ais var18 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            ais.bhQ.a(var18, var15);

            for (amR var25 : var15) {
               Collection var26 = this.bna.get(var25.getDisplayName());
               if (var26.size() <= 0) {
                  this.bna.put(var25.getDisplayName(), var25);
               } else {
                  boolean var27 = false;

                  for (amR var14 : var26) {
                     if (var25.aOy() < 0 && var14.aOy() < 0 || var25.aOy() > 0 && var14.aOy() > 0) {
                        var14.add(var25.aOy());
                        var27 = true;
                     }
                  }

                  if (!var27) {
                     this.bna.put(var25.getDisplayName(), var25);
                  }
               }
            }
         }

         this.bnc = var2;
      }
   }

   @aiG
   private void c(fo var1) {
      if (var1.lb()) {
         this.aFT();
      }
   }

   @aiG(
      aDQ = aiG.a.LOW
   )
   private void e(fq var1) {
      this.bna.entries().removeIf(var0 -> ((amR)var0.getValue()).aOz() > 5000L);
   }

   @aiK(
      aDT = 5
   )
   private void aFP() {
      UP var1 = db.minecraft.UP();
      if (var1 != null && aiP.getSkyblockAddons().slayerIndicator.isTrue()) {
         for (int var2 = 3; var2 >= 0; var2--) {
            Vg var3 = var1.YF().cS(var2);
            String var4 = asp.ad(var3);
            if (var4 != null && (var4.startsWith("REVENANT") || var4.startsWith("TARANTULA") || var4.startsWith("FINAL_DESTINATION"))) {
               String var5 = null;

               for (String var8 : var3.dB(false)) {
                  Matcher var9 = bmX.matcher(WY.getTextWithoutFormattingCodes(var8));
                  if (var9.matches()) {
                     try {
                        float var10 = Float.parseFloat(var9.group(2).replace(",", "")) / Integer.parseInt(var9.group(3).replace(",", "")) * 100.0F;
                        BigDecimal var11 = new BigDecimal((double)var10).setScale(0, RoundingMode.HALF_UP);
                        var5 = WY.AQUA + var11.toString() + "% (" + WY.GREEN + var9.group(1) + WY.AQUA + ")";
                        break;
                     } catch (NumberFormatException var12) {
                     }
                  }
               }

               if (var5 != null) {
                  if (this.bne[var2] == null) {
                     this.bne[var2] = new amS(var3, var5);
                  }

                  this.bne[var2].hS(var5);
               }
            } else {
               this.bne[var2] = null;
            }
         }
      }
   }

   @aiG
   private void a(fq var1) {
      String var2 = ais.bhA.getProfileName();
      UP var3 = db.minecraft.UP();
      if (var2 != null && var3 != null) {
         Set var4 = aiP.getSkyblockAddons().profileEnabledChallenges.get(var2);
         Va var5 = var3.Zb();
         if (var4 != null && var5 instanceof UZ && ((UZ)var5).ZQ() != null) {
            String var6 = WY.getTextWithoutFormattingCodes(((UZ)var5).ZQ());
            if ((
                  var4.contains(ajY.IRONMAN)
                     || var4.contains(ajY.IRONMAN_PLUS)
                     || var4.contains(ajY.ULTIMATE_IRONMAN)
                     || var4.contains(ajY.ULTIMATE_IRONMAN_PLUS)
               )
               && (var6.startsWith("You ") || var6.contains("Auction House"))) {
               Xl var11 = ab.a(LC.b("You cannot trade or use the auction house because of your currently enabled SkyblockAddons challenges!"), WY.RED);
               db.minecraft.UP().f(var11);
               var3.Zi();
               return;
            }

            if ((var4.contains(ajY.IRONMAN_PLUS) || var4.contains(ajY.ULTIMATE_IRONMAN_PLUS)) && var6.startsWith("Bazaar")) {
               Xl var10 = ab.a(LC.b("You cannot use the bazaar because of your currently enabled SkyblockAddons challenges!"), WY.RED);
               db.minecraft.UP().f(var10);
               var3.Zi();
               return;
            }

            if ((var4.contains(ajY.ULTIMATE_IRONMAN) || var4.contains(ajY.ULTIMATE_IRONMAN_PLUS))
               && (
                  var6.startsWith("Ender Chest")
                     || var6.startsWith("Wardrobe")
                     || var6.contains("Backpack")
                     || var6.equals("Large Chest")
                     || var6.equals("Chest")
                     || var6.startsWith("Fishing Bag")
                     || var6.startsWith("Quiver")
                     || var6.startsWith("Sack of Sacks")
                     || var6.startsWith("Potion Bag")
                     || var6.startsWith("Accessory Bag")
               )) {
               Xl var9 = ab.a(LC.b("You cannot use this container because of your currently enabled SkyblockAddons challenges!"), WY.RED);
               db.minecraft.UP().f(var9);
               var3.Zi();
               return;
            }

            if (var4.contains(ajY.NO_BANK) && var6.startsWith("Bank")) {
               Xl var7 = ab.mp(LC.b("You cannot use the bank because of your currently enabled SkyblockAddons challenges!"));
               var7.c(var7.ajw().f(WY.RED));
               db.minecraft.UP().f(var7);
               var3.Zi();
            }

            if (var4.contains(ajY.DEVILISH) && var6.equals("Fairy")) {
               Xl var8 = ab.mp(LC.b("You cannot redeem your fairy souls because of your currently enabled SkyblockAddons challenges!"));
               var8.c(var8.ajw().f(WY.RED));
               db.minecraft.UP().f(var8);
               var3.Zi();
            }
         }
      }
   }

   @aiK(
      aDT = 5
   )
   private void aFQ() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         this.bnh = false;
      } else {
         if (aiP.getSkyblockAddons().turnBowGreenToxicArrowPoison.isTrue()) {
            for (Vg var3 : var1.YF().getContents()) {
               if (!var3.isEmpty() && "TOXIC_ARROW_POISON".equals(asp.ad(var3))) {
                  this.bnh = true;
                  return;
               }
            }

            this.bnh = false;
         }
      }
   }

   boolean aFR() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return false;
      } else {
         Vi var2 = var1.YF();

         for (Vg var4 : var2.getContents()) {
            if (var4.isEmpty()) {
               return false;
            }
         }

         return true;
      }
   }

   public boolean aFS() {
      return this.bnd;
   }

   private <T> T a(Map<String, T> var1, String var2, T var3) {
      Object var4 = var1.get(var2);
      return (T)(var4 == null ? var3 : var4);
   }

   public void aFT() {
      this.bnc = null;
   }

   public Collection<amR> aFU() {
      return this.bna.values();
   }

   private List<Vg> b(Vg[] var1) {
      ArrayList var2 = new ArrayList(var1.length);

      for (Vg var6 : var1) {
         if (var6 != null) {
            var2.add(var6.aaL());
         } else {
            var2.add(null);
         }
      }

      return var2;
   }

   private void T(List<Vg> var1) {
      for (Vg var3 : var1) {
         if (!var3.isEmpty()) {
            ais.bhx.J(var3);
         }
      }
   }

   private void U(List<Vg> var1) {
      for (Vg var3 : var1) {
         if (!var3.isEmpty()) {
            Matcher var4 = Ct.matcher(var3.getDisplayName());
            if (var4.matches()) {
               char var5 = var4.group("colorCode").toCharArray()[0];
               String var6 = var4.group("name");
               WY var7 = WY.fromFormattingCode(var5);
               if (var7 != null) {
                  asF var8 = asF.fromColorCode(var7);
                  if (var8 != null) {
                     for (Entry var10 : ais.bhx.aFK().entrySet()) {
                        aoH var11 = (aoH)var10.getValue();
                        if (var11.aSe().contains(aoJ.PET) && var8 == var11.getItemRarity() && var11.BB().aaG() && var11.BB().getDisplayName().contains(var6)) {
                           ais.bhx.ha((String)var10.getKey());
                        }
                     }
                  }
               }
            }
         }
      }
   }

   public amS[] aFV() {
      return this.bne;
   }

   public boolean aFW() {
      return this.bnh;
   }

   public void e(aoH var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         boolean var3 = false;

         for (Vg var5 : var2.YF().getContents()) {
            if (!var5.isEmpty()) {
               String var6 = ais.bhx.K(var5);
               if (var6 != null && var1.getInternalName().startsWith(var6)) {
                  this.bnf.add(new z.a(var1, System.currentTimeMillis()));
                  var3 = true;
               }
            }
         }

         if (!var3) {
            this.a(
               var1x -> {
                  Pair var2x = null;

                  label55:
                  for (Entry var4 : var1x.entrySet()) {
                     int var5x = 0;

                     for (Entry var7 : ((aIR.t)var4.getValue()).inventories.entrySet()) {
                        var5x++;
                        aIR.l var8 = (aIR.l)var7.getValue();
                        if (var8.bzC() != null && var8.bzC().ej("i")) {
                           VO var9 = var8.bzC().n("i", 10);
                           int var10 = 0;

                           for (int var11 = var9.adA(); var10 < var11; var10++) {
                              VN var12 = var9.cY(var10);
                              Vg var13 = oG.a(var12);
                              if (!var13.isEmpty()) {
                                 String var14 = asp.ad(var13);
                                 if (var14 != null && var14.startsWith(var1.getInternalName())) {
                                    var2x = Pair.of(var4.getKey(), var5x);
                                    break label55;
                                 }
                              }
                           }
                        }
                     }
                  }

                  if (var2x == null) {
                     db.getInstance()
                        .fJ()
                        .a(new aHI().a(aHH.a.INFO).lM(LC.b("Skyblock")).lN(LC.b("This item is not in your inventory.")).hw(true).aC(3000L).byS());
                  } else {
                     String var15;
                     if ((Integer)var2x.getB() > 1) {
                        var15 = LC.b("The item was found in your {0}, on page {1}.", ((amQ)var2x.getA()).getName(), var2x.getB());
                     } else {
                        var15 = LC.b("The item was found in your {0}.", ((amQ)var2x.getA()).getName());
                     }

                     db.getInstance().fJ().a(new aHI().a(aHH.a.INFO).lM(LC.b("Skyblock")).lN(var15).hw(true).aC(3000L).byS());
                  }
               },
               amQ.ENDERCHEST,
               amQ.BACKPACK
            );
         }
      }
   }

   public void b(List<aoH> var1, boolean var2) {
      if (!this.bng) {
         UP var3 = db.minecraft.UP();
         if (var3 != null) {
            this.bng = true;
            boolean var4 = false;

            for (aoH var6 : var1) {
               for (Vg var8 : var3.YF().getContents()) {
                  if (!var8.isEmpty() && var6.getInternalName() != null && var6.getInternalName().startsWith(ais.bhx.K(var8))) {
                     this.bnf.add(new z.a(var6, System.currentTimeMillis()));
                     var4 = true;
                  }
               }
            }

            if (!var2 && !var4) {
               db.getInstance()
                  .fJ()
                  .a(
                     new aHI()
                        .a(aHH.a.INFO)
                        .lM(LC.b("Skyblock"))
                        .lN(LC.b("None of the current filtered items are in your inventory."))
                        .hw(true)
                        .aC(3000L)
                        .byS()
                  );
               this.bng = false;
            } else {
               if (var2) {
                  HashSet var9 = new HashSet();
                  boolean var10 = var4;
                  this.a(
                     var4x -> {
                        label72:
                        for (aoH var6x : var1) {
                           for (Entry var8x : var4x.entrySet()) {
                              for (Entry var10x : ((aIR.t)var8x.getValue()).inventories.entrySet()) {
                                 aIR.l var11 = (aIR.l)var10x.getValue();
                                 if (var11.bzC() != null && var11.bzC().ej("i")) {
                                    VO var12 = var11.bzC().n("i", 10);
                                    int var13 = 0;

                                    for (int var14 = var12.adA(); var13 < var14; var13++) {
                                       VN var15 = var12.cY(var13);
                                       Vg var16 = oG.a(var15);
                                       if (!var16.isEmpty() && var6x.getInternalName().startsWith(ais.bhx.K(var16))) {
                                          var9.add(var8x.getKey());
                                          continue label72;
                                       }
                                    }
                                 }
                              }
                           }
                        }

                        if (var9.isEmpty()) {
                           db.getInstance()
                              .fJ()
                              .a(
                                 new aHI()
                                    .a(aHH.a.INFO)
                                    .lM(LC.b("Skyblock"))
                                    .lN(LC.b("None of the current filtered items are in your inventory, Enderchest or Backpack!"))
                                    .hw(true)
                                    .aC(3000L)
                                    .byS()
                              );
                        } else {
                           ArrayList var17 = new ArrayList();

                           for (amQ var19 : var9) {
                              var17.add(var19.getName());
                           }

                           if (var10) {
                              var17.add(LC.b("Player Inventory"));
                           }

                           db.getInstance()
                              .fJ()
                              .a(
                                 new aHI()
                                    .a(aHH.a.INFO)
                                    .lM(LC.b("Skyblock"))
                                    .lN(LC.b("Found some of the filtered items in: {0}", StringUtils.join(var17, ", ")))
                                    .hw(true)
                                    .aC(3000L)
                                    .byS()
                              );
                        }

                        this.bng = false;
                     },
                     amQ.BACKPACK,
                     amQ.ENDERCHEST
                  );
               }
            }
         }
      }
   }

   public List<z.a> aFX() {
      return this.bnf;
   }

   public static class a {
      private final aoH Hw;
      private final long time;

      public a(aoH var1, long var2) {
         this.Hw = var1;
         this.time = var2;
      }

      public aoH sW() {
         return this.Hw;
      }

      public long getTime() {
         return this.time;
      }
   }
}
