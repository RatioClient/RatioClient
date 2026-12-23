package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Set;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class aQU {
   private static final Pattern cXR = Pattern.compile("^(|HOT_|FIERY_|BURNING_|INFERNAL_)(AURORA|CRIMSON|TERROR|HOLLOW|FERVOR)_HELMET$");
   private static final Pattern cXS = Pattern.compile(
      "^(|HOT_|FIERY_|BURNING_|INFERNAL_)(AURORA|CRIMSON|TERROR|HOLLOW|FERVOR)(_HELMET|_CHESTPLATE|_LEGGINGS|_BOOTS)$"
   );
   private static final Pattern cXT = Pattern.compile("^(HOT_|FIERY_|BURNING_|INFERNAL_)");
   private final aQQ cXQ;
   private final aQS cXJ;

   public aQU(aQQ var1) {
      this.cXQ = var1;
      this.cXJ = var1.bJQ();
   }

   public aRh a(aRn var1, aRe var2) {
      if (var1.cZm.equals("PET") && var1.cZJ != null) {
         return this.cXQ.bJS().a(var1.cZJ, var2);
      } else {
         aRp var3 = this.cXQ.nq(var1.cZm);
         aRh var4 = new aRh(var1.name, var1.cZz || var1.cZT, var2);
         double var5 = this.a(var1, var4);
         this.l(var1, var4);
         this.m(var1, var4);
         this.a(var5, var1, var4);
         this.b(var5, var1, var4);
         this.b(var1, var4);
         this.c(var1, var4);
         this.a(var4, var1.cZE, "WOOD_SINGULARITY", aRg.WOOD_SINGULARITY, 0.5);
         this.a(var4, var1.cZF, "TRANSMISSION_TUNER", aRg.TRANSMISSION_TUNER, 0.7);
         this.a(var4, var1.cZP, "MANA_DISINTEGRATOR", aRg.MANA_DISINTEGRATOR, 0.8);
         this.d(var1, var4);
         this.e(var1, var4);
         this.a(var4, var1.cZt, "HOT_POTATO_BOOK", aRg.HOT_POTATO_BOOK, 1.0);
         this.a(var4, var1.cZv, "FUMING_POTATO_BOOK", aRg.FUMING_POTATO_BOOK, 0.6);
         this.f(var1, var4);
         this.a(var4, var1.cZq, "THE_ART_OF_WAR", aRg.ART_OF_WAR, 0.6);
         this.a(var4, var1.cZr, "THE_ART_OF_PEACE", aRg.ART_OF_PEACE, 0.8);
         this.a(var4, var1.cZs, "JALAPENO_BOOK", aRg.JALAPENO_BOOK, 0.8);
         this.a(var4, var1.cZu, "FARMING_FOR_DUMMIES", aRg.FARMING_FOR_DUMMIES, 0.5);
         this.g(var1, var4);
         this.a(var1, var3, var4);
         this.b(var1, var3, var4);
         this.h(var1, var4);
         this.c(var1, var3, var4);
         this.i(var1, var4);
         this.j(var1, var4);
         this.a(var4, var1.cZQ ? 1 : 0, "ETHERWARP_CONDUIT", aRg.ETHERWARP_CONDUIT, 1.0);
         this.k(var1, var4);
         return var4;
      }
   }

   private double a(aRn var1, aRh var2) {
      String var3 = var1.cZm;
      if (var1.skin != null) {
         String var4 = var3 + "_SKINNED_" + var1.skin;
         double var5 = this.cXJ.getPrice(var3);
         double var7 = this.cXJ.getPrice(var4);
         if (var7 > var5) {
            var3 = var4;
         }
      }

      if ((var3.equals("RUNE") || var3.equals("UNIQUE_RUNE")) && var1.cZn != null) {
         var3 = "RUNE_" + var1.cZn.name + "_" + var1.cZn.level;
      }

      if (var3.equals("NEW_YEAR_CAKE")) {
         var3 = "NEW_YEAR_CAKE_" + var1.cZL;
      }

      if (var3.startsWith("PARTY_HAT_CRAB") && var1.cZM != null) {
         var3 = var3 + "_" + var1.cZM.toUpperCase(Locale.ROOT);
      }

      if (var3.startsWith("PARTY_HAT_SLOTH") && var1.cZN != null) {
         var3 = var3 + "_" + var1.cZN.toUpperCase(Locale.ROOT);
      }

      if (var3.equals("DCTR_SPACE_HELM") && var1.cZO != -1) {
         var3 = "DCTR_SPACE_HELM_EDITIONED";
      }

      if (var1.cZW && this.cXJ.getPrice(var3 + "_SHINY") != 0.0) {
         var3 = var3 + "_SHINY";
      }

      if (var3.startsWith("STARRED_") && this.cXJ.getPrice(var3) != 0.0) {
         int var9 = "STARRED_".length();
         if (this.cXJ.getPrice(var3.substring(var9)) != 0.0) {
            var3 = var3.substring(var9);
         }
      }

      boolean var10 = true;
      double var11 = 0.0;
      if (var1.cZD != null) {
         if (var3.equals("MIDAS_SWORD") && var1.cZD >= 50000000) {
            var3 = "MIDAS_SWORD_50M";
         } else if (var3.equals("MIDAS_STAFF") && var1.cZD >= 100000000) {
            var3 = "MIDAS_STAFF_100M";
         } else if (var3.equals("MIDAS_SWORD") || var3.equals("MIDAS_STAFF")) {
            var11 = var1.cZD.intValue();
            var10 = false;
            var2.a(var11 * var1.count * 1.0, aRg.WINNING_BID, var1.count, var3);
         }
      }

      if (var3.equals("ENCHANTED_BOOK") && !var1.cZx.isEmpty()) {
         var10 = false;
         var11 = 0.0;
      }

      if (var10) {
         var11 = this.cXJ.getPrice(var3) * var1.count;
         var2.a(var11, aRg.BASE_PRICE, var1.count, var3);
      } else {
         var2.a(0.0, aRg.BASE_PRICE, var1.count, var3);
      }

      return var11;
   }

   private void a(double var1, aRn var3, aRh var4) {
      if (var1 == 0.0) {
         List var5 = aRc.cYS.get(var3.cZm);
         if (var5 != null) {
            for (String var7 : var5) {
               aRp var8 = this.cXQ.nq(var7);
               if (var8 != null) {
                  List var9 = var8.dad;
                  if (var9 != null) {
                     double var10 = this.aU(var9);
                     var4.a(var10, aRg.STARS, var9.size(), var7);
                  }

                  aRp.c var13 = var8.dae;
                  if (var13 != null) {
                     double var11 = this.aV(var13.dag);
                     if (var7.equals(var5.get(var5.size() - 1))) {
                        var11 += this.cXJ.getPrice(var7);
                     }

                     var4.a(var11, aRg.PRESTIGE, 1, var7);
                  }
               }
            }
         }
      }
   }

   private void a(aRh var1, aRg var2, List<List<aRp.b>> var3) {
      for (List var5 : var3) {
         for (aRp.b var7 : var5) {
            this.a(var1, var2, var7);
         }
      }
   }

   private double aU(List<List<aRp.b>> var1) {
      double var2 = 0.0;

      for (List var5 : var1) {
         for (aRp.b var7 : var5) {
            var2 += this.a(var7);
         }
      }

      return var2;
   }

   private double aV(List<aRp.b> var1) {
      double var2 = 0.0;

      for (aRp.b var5 : var1) {
         var2 += this.a(var5);
      }

      return var2;
   }

   private void a(aRh var1, aRg var2, aRp.b var3) {
      if (var3.rA == null) {
         var1.a(var3.amount, var2, 1, var3.amount + " Coins");
      } else {
         double var4 = 1.0;
         if (var3.rA.startsWith("ESSENCE_")) {
            var4 = 0.75;
         }

         var1.a(this.cXJ.getPrice(var3.rA) * var4 * var3.amount, var2, (int)var3.amount, var3.rA);
      }
   }

   private double a(aRp.b var1) {
      if (var1.rA == null) {
         return var1.amount;
      } else {
         double var2 = 1.0;
         if (var1.rA.startsWith("ESSENCE_")) {
            var2 = 0.75;
         }

         return this.cXJ.getPrice(var1.rA) * var1.amount * var2;
      }
   }

   private void b(double var1, aRn var3, aRh var4) {
      if (var3.cZA != null || var3.cZC != null) {
         double var5 = var3.cZA.longValue() * 0.85;
         if (var5 > var1) {
            var5 -= var1;
            var4.a(var5, aRg.SHENS_AUCTION, 1, var3.cZm);
         }
      }
   }

   private void b(aRn var1, aRh var2) {
      boolean var3 = var1.cZm.equals("ENCHANTED_BOOK");

      for (aRj var5 : var1.cZx) {
         if (!var3) {
            if (aRa.cYL.contains(var5.name + "_" + var5.level)) {
               continue;
            }

            Set var6 = aRa.cYM.get(var1.cZm);
            if (var6 != null && var6.contains(var5.name)) {
               continue;
            }
         }

         if (!var1.cZm.equals("STONK_PICKAXE") && var5.name.equals("EFFICIENCY") && var5.level > 5 && !aQY.cYB.contains(var1.cZm)) {
            this.a(var2, var5.level - 5, "SIL_EX", aRg.SILEX, 0.75);
         }

         int var12 = var5.level;
         if (aQY.cYA.contains(var5.name)) {
            var12 = 1;
         }

         String var7 = var5.name + "_" + var12;
         double var8 = 1.0;
         if (var3 && var1.cZx.size() == 1) {
            var2.name = var5.name + " " + var12;
         } else {
            var8 = 0.85;
         }

         if (!var3 && aQX.cYz.containsKey(var5.name)) {
            var8 = aQX.cYz.get(var5.name);
         }

         double var10 = this.cXJ.getPrice("ENCHANTMENT_" + var7) * var8;
         var2.a(var10, aRg.ENCHANT, 1, var7);
      }
   }

   private void c(aRn var1, aRh var2) {
      for (aRi var4 : var1.attributes) {
         if (var4.level != 1) {
            int var5 = (int)(Math.pow(2.0, var4.level - 1) - 1.0);
            double var6 = this.cXJ.getPrice("ATTRIBUTE_SHARD_" + var4.name);
            if (aRa.cYE.containsKey(var1.cZm) && this.cXJ.getPrice(aRa.cYE.get(var1.cZm)) < var6) {
               var6 = this.cXJ.getPrice(aRa.cYE.get(var1.cZm));
            } else if (cXR.matcher(var1.cZm).matches() && this.cXJ.getPrice("KUUDRA_HELMET_" + var4.name) < var6) {
               var6 = this.cXJ.getPrice("KUUDRA_HELMET_" + var4.name);
            } else if (cXS.matcher(var1.cZm).matches()) {
               double var8 = 0.0;
               var8 += this.cXJ.getPrice("KUUDRA_CHESTPLATE_" + var4.name) / 3.0;
               var8 += this.cXJ.getPrice("KUUDRA_LEGGINGS_" + var4.name) / 3.0;
               var8 += this.cXJ.getPrice("KUUDRA_BOOTS_" + var4.name) / 3.0;
               if (var8 > 0.0 && (var6 == 0.0 || var8 < var6)) {
                  var6 = var8;
               }
            }

            if (var6 != 0.0) {
               double var13 = var6 * var5 * 1.0;
               var2.a(var13, aRg.ATTRIBUTE, 1, var4.name + "_" + var4.level);
            }
         }
      }
   }

   private void d(aRn var1, aRh var2) {
      if (var1.cZm.equals("PULSE_RING")) {
         int var3 = var1.cZG / 50000;
         this.a(var2, var3, "THUNDER_IN_A_BOTTLE", aRg.THUNDER_CHARGE, 0.8);
      }
   }

   private void e(aRn var1, aRh var2) {
      if (var1.cZn != null && !var1.cZm.equals("RUNE") && !var1.cZm.equals("UNIQUE_RUNE")) {
         String var3 = var1.cZn.name + "_" + var1.cZn.level;
         if (aRa.cYF.contains(var3)) {
            this.a(var2, 1, "RUNE_" + var3, aRg.RUNE, 0.6);
         }
      }
   }

   private void f(aRn var1, aRh var2) {
      if (var1.cZH != null) {
         this.a(var2, 1, var1.cZH, aRg.DYE, 0.9);
      }
   }

   private void g(aRn var1, aRh var2) {
      if (var1.cZI != null) {
         double var3 = Double.POSITIVE_INFINITY;

         for (String var6 : aRa.cYN) {
            double var7 = this.cXJ.getPrice(var6);
            if (var7 != 0.0) {
               var3 = Math.min(var3, var7);
            }
         }

         if (var3 != Double.POSITIVE_INFINITY) {
            var2.a(var3 * 0.5, aRg.ENRICHMENT, 1, var1.cZI);
         }
      }
   }

   private void a(aRn var1, aRp var2, aRh var3) {
      if (!var1.cZx.isEmpty() || var1.cZK || var2 != null && aRa.cYG.contains(var2.category) || aRa.cYH.contains(var1.cZm)) {
         if (var1.cZV == 0) {
            this.a(var3, var1.cZp, "RECOMBOBULATOR_3000", aRg.RECOMBOBULATOR, 0.8 * (var1.cZm.equals("BONE_BOOMERANG") ? 0.5 : 1.0));
         }
      }
   }

   private void b(aRn var1, aRp var2, aRh var3) {
      if (var2 != null && var1.cZU != null && var2.daf != null) {
         ArrayList var4 = new ArrayList();
         HashSet var5 = new HashSet();
         Set var6 = var1.cZU.getKeys();
         List var7 = var1.cZU.ns("unlocked_slots");
         HashSet var8 = new HashSet();

         for (Entry var10 : var2.daf.entrySet()) {
            aRp.a var11 = (aRp.a)var10.getValue();
            String var12 = (String)var10.getKey();
            if (var11.dag.isEmpty()) {
               var5.add(var12);
            } else {
               Iterator var13 = var7.iterator();

               while (var13.hasNext()) {
                  String var14 = (String)var13.next();
                  if (var14.startsWith(var11.dah)) {
                     var5.add(var12);
                     var13.remove();
                     break;
                  }
               }
            }

            String var23 = null;

            for (String var15 : var6) {
               if (!var8.contains(var15) && !var15.endsWith("_gem") && var15.startsWith(var11.dah)) {
                  var23 = var15;
               }
            }

            if (var23 != null) {
               var8.add(var23);
               String var26 = aRa.cYI.contains(var11.dah) ? var1.cZU.getString(var23 + "_gem", null) : var11.dah;
               String var28 = var1.cZU.nr(var23).getString("quality", null);
               if (var28 == null) {
                  var28 = var1.cZU.getString(var23, null);
               }

               var4.add(aRu.e(var26, var28));
               if (!var11.dag.isEmpty() && !var6.contains("unlocked_slots")) {
                  var5.add(var12);
               }
            }
         }

         boolean var17 = aRa.cYJ.contains(var1.cZm);
         if (var17 || cXS.matcher(var1.cZm).matches()) {
            double var18 = var17 ? 0.9 : 0.6;

            for (String var24 : var5) {
               aRp.a var27 = var2.daf.get(var24);
               if (var27 != null) {
                  double var29 = this.aV(var27.dag);
                  var3.a(var29 * var18, aRg.GEMSTONE_SLOT_UNLOCK, 1, var24);
               }
            }
         }

         for (aRu var20 : var4) {
            String var22 = (String)var20.getB() + "_" + (String)var20.getA() + "_GEM";
            this.a(var3, 1, var22, aRg.GEMSTONE, 1.0);
         }
      }
   }

   private void h(aRn var1, aRh var2) {
      if (var1.cZo != null) {
         String var3 = aRd.cYT.get(var1.cZo);
         if (var3 != null) {
            this.a(var2, 1, var3, aRg.REFORGE, 1.0);
         }
      }
   }

   private void c(aRn var1, aRp var2, aRh var3) {
      if (var2 != null && var2.dad != null && var1.cZw != 0) {
         if (!var2.dad.isEmpty() && var1.cZw > 5 && var2.dad.size() <= 5) {
            int var4 = var1.cZw - 5;

            for (int var5 = 0; var5 < var4; var5++) {
               String var6 = aRa.cYK.get(var5);
               this.a(var3, 1, var6, aRg.MASTER_STAR, 1.0);
            }
         }

         this.a(var3, aRg.STAR, var2.dad.subList(0, Math.min(var1.cZw + 1, var2.dad.size())));
      }
   }

   private void i(aRn var1, aRh var2) {
      for (String var4 : var1.cZy) {
         this.a(var2, 1, var4, aRg.NECRON_SCROLL, 1.0);
      }
   }

   private void j(aRn var1, aRh var2) {
      for (String var4 : var1.cZR) {
         this.a(var2, 1, var4, aRg.DRILL_PART, 1.0);
      }
   }

   private void k(aRn var1, aRh var2) {
      double var3 = 0.0;

      for (int var6 : var1.cZS) {
         var3 += this.cXJ.getPrice("NEW_YEAR_CAKE_" + var6);
      }

      if (var3 > 0.0) {
         var2.a(var3, aRg.NEW_YEAR_CAKES, 1, "NEW_YEAR_CAKES");
      }
   }

   private void l(aRn var1, aRh var2) {
      if (var1.cZm.equals("PICKONIMBUS") && var1.cZX > 0 && var1.cZX < 5000) {
         double var3 = var1.cZX / 5000.0;
         var2.a(var2.ceJ * (var3 - 1.0), aRg.PICKONIMBUS_DURABILITY, 5000 - var1.cZX, "PICKONIMBUS_DURABILITY");
      }
   }

   private void m(aRn var1, aRh var2) {
      if (!var1.cZm.equals("ATTRIBUTE_SHARD") && !var1.attributes.isEmpty()) {
         Matcher var3 = cXT.matcher(var1.cZm);
         String var4 = var3.replaceFirst("");
         StringBuilder var5 = new StringBuilder().append(var4);
         var1.attributes.stream().sorted(Comparator.comparing(var0 -> var0.name)).forEachOrdered(var1x -> var5.append("_ROLL_").append(var1x.name));
         String var6 = var5.toString();
         double var7 = this.cXJ.getPrice(var6);
         if (var7 > var2.ceJ) {
            var2.a(var7 - var2.ceJ, aRg.GOD_ROLL, 1, var6.substring(var4.length() + 1));
         }
      }
   }

   private void a(aRh var1, int var2, String var3, aRg var4, double var5) {
      if (var2 != 0) {
         double var7 = this.cXJ.getPrice(var3) * var2 * var5;
         var1.a(var7, var4, var2, var3);
      }
   }
}
