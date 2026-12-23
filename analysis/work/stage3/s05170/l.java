package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Locale;
import java.util.Optional;
import java.util.TreeMap;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.amA;
import net.badlion.a.amB;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.aP;
import org.apache.commons.lang3.text.WordUtils;

public class l extends aiP {
   private static final List<String> bkB = Collections.unmodifiableList(
      Arrays.asList(
         "smite",
         "bane of arthropods",
         "knockback",
         "fire aspect",
         "venomous",
         "thorns",
         "growth",
         "protection",
         "depth strider",
         "respiration",
         "aqua affinity",
         "lure",
         "caster",
         "luck of the sea",
         "blessing",
         "angler",
         "frail",
         "magnet",
         "spiked hook",
         "dragon hunter",
         "power",
         "snipe",
         "piercing",
         "aiming",
         "infinite quiver",
         "sharpness",
         "critical",
         "first strike",
         "giant killer",
         "execute",
         "lethality",
         "ender slayer",
         "cubism",
         "impaling",
         "vampirism",
         "life steal",
         "looting",
         "luck",
         "scavenger",
         "experience",
         "cleave",
         "thunderlord",
         "punch",
         "flame",
         "telekinesis"
      )
   );
   private static final Pattern bkC = Pattern.compile(" \\* (?<enchantment>[A-Za-z0-9 ]*)");
   private final List<amA> bkD;
   private List<String> bkE = new LinkedList<>();
   private List<String> bkF = new LinkedList<>();
   private amA bkG;
   private String bkH;
   private String bkI;
   @aiG
   private final ajZ.a bkJ = new ajZ.a()
      .aHW()
      .b(Pattern.compile("You applied the (?<reforge>\\w+) reforge to (?:\\d+) accessories in your Accessory Bag!"))
      .a(() -> aiP.getSkyblockAddons().showEnchantmentsReforges.isTrue())
      .a((var1, var2) -> this.bkH = var2.group("reforge"));
   @aiG
   private final ajZ.a bkK = new ajZ.a().aHW().b(Pattern.compile("You selected the (?<power>\\w+) power for your Accessory Bag!")).a((var1, var2) -> {
      this.bkI = var2.group("power");
      db.getInstance().getActiveModProfile().getSkyblockAddons().aDv().aUd();
   });

   public l() {
      this.bkD = new LinkedList<>();
   }

   public void a(String var1, int var2, int var3, int var4, Vg var5) {
      if (asw.isOnSkyblock()) {
         ais var6 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var6.isEnabled() && var6.showEnchantmentsReforges.isTrue()) {
            float var7 = 0.8F;
            if (var5 != null && var5.aaG()) {
               if (var5.getDisplayName().startsWith(WY.GREEN + "Enchant Item")) {
                  List var8 = var5.dB(false);
                  if (var8.size() > 2) {
                     String var9 = (String)var8.get(2);
                     Matcher var10 = bkC.matcher(WY.getTextWithoutFormattingCodes(var9));
                     if (var10.matches()) {
                        String var11 = var10.group("enchantment");
                        int var12 = WY.YELLOW.getColor();
                        if (!this.bkE.isEmpty() && this.gH(var11)) {
                           var12 = WY.RED.getColor();
                        }

                        boolean var13 = false;
                        boolean var14 = false;
                        int var15 = db.minecraft.UO().cq(var11);
                        float var16 = 23.0F;
                        if (var4 == 29) {
                           var16 = 38.0F;
                           if (var15 > 50) {
                              var13 = true;
                           }
                        } else if (var4 == 33) {
                           var16 = 38.0F;
                           if (var15 > 50) {
                              var14 = true;
                           }
                        }

                        float var18 = (var3 + var16) / var7;
                        float var17;
                        if (var13) {
                           var17 = (var2 + 32 - 2) / var7 - var15;
                        } else if (var14) {
                           var17 = (var2 - 16 + 2) / var7;
                        } else {
                           var17 = (var2 + 8) / var7 - var15 / 2.0F;
                        }

                        this.bkD.add(new amA(var17, var18, var11, var12));
                     }
                  }
               } else if (var4 == 13) {
                  String var19 = null;
                  if (amB.getCurrentInventoryType() == amB.BASIC_REFORGING) {
                     var19 = this.G(var5);
                  } else if (amB.getCurrentInventoryType() == amB.BASIC_ACCESSORY_BAG_REFORGING) {
                     var19 = ais.bhj.aEK();
                  }

                  if (var19 != null) {
                     int var21 = WY.YELLOW.getColor();
                     if (this.bkE.size() > 0 && this.gH(var19)) {
                        var21 = WY.RED.getColor();
                     }

                     int var23 = db.minecraft.UO().cq(var19);
                     float var24 = var2 - 28 - var23 / 2.0F;
                     int var25 = var3 + 22;
                     this.bkG = new amA(var24, var25, var19, var21);
                  }
               }
            }

            if (var4 == 53) {
               db.iW.aes();
               db.iW.adW();
               db.iW.adX();
               db.iW.aea();
               if (this.bkG != null) {
                  D(this.bkG.getX(), this.bkG.getY(), db.minecraft.UO().cq(this.bkG.aNi()), 8.0F);
                  db.minecraft.UO().c(this.bkG.aNi(), this.bkG.getX(), this.bkG.getY(), this.bkG.getColor(), true);
                  this.bkG = null;
               }

               db.iW.r(var7, var7, 1.0F);
               Iterator var20 = this.bkD.iterator();

               while (var20.hasNext()) {
                  amA var22 = (amA)var20.next();
                  D(var22.getX(), var22.getY(), db.minecraft.UO().cq(var22.aNi()), 8.0F);
                  db.minecraft.UO().c(var22.aNi(), var22.getX(), var22.getY(), var22.getColor(), true);
                  var20.remove();
               }

               db.iW.adV();
               db.iW.adY();
               db.iW.aet();
            }
         }
      }
   }

   private static void D(float var0, float var1, float var2, float var3) {
      int var4 = -267386864;
      aP.c(var0 - 3.0F, var1 - 4.0F, var0 + var2 + 3.0F, var1 - 3.0F, var4);
      aP.c(var0 - 3.0F, var1 + var3 + 3.0F, var0 + var2 + 3.0F, var1 + var3 + 4.0F, var4);
      aP.c(var0 - 3.0F, var1 - 3.0F, var0 + var2 + 3.0F, var1 + var3 + 3.0F, var4);
      aP.c(var0 - 4.0F, var1 - 3.0F, var0 - 3.0F, var1 + var3 + 3.0F, var4);
      aP.c(var0 + var2 + 3.0F, var1 - 3.0F, var0 + var2 + 4.0F, var1 + var3 + 3.0F, var4);
      int var5 = 1347420415;
      aP.c(var0 - 3.0F, var1 - 3.0F + 1.0F, var0 - 3.0F + 1.0F, var1 + var3 + 3.0F - 1.0F, var5);
      aP.c(var0 + var2 + 2.0F, var1 - 3.0F + 1.0F, var0 + var2 + 3.0F, var1 + var3 + 3.0F - 1.0F, var5);
      aP.c(var0 - 3.0F, var1 - 3.0F, var0 + var2 + 3.0F, var1 - 3.0F + 1.0F, var5);
      aP.c(var0 - 3.0F, var1 + var3 + 2.0F, var0 + var2 + 3.0F, var1 + var3 + 3.0F, var5);
   }

   public boolean gH(String var1) {
      var1 = var1.toLowerCase(Locale.ROOT);

      for (String var3 : this.bkE) {
         var3 = var3.trim().toLowerCase(Locale.ROOT);
         if (!var3.equals("") && var1.contains(var3)) {
            boolean var4 = false;

            for (String var6 : this.bkF) {
               var6 = var6.trim().toLowerCase(Locale.ROOT);
               if (!var6.equals("") && var1.contains(var6)) {
                  var4 = true;
                  break;
               }
            }

            if (!var4) {
               return true;
            }
         }
      }

      return false;
   }

   public String G(Vg var1) {
      if (var1.aaM()) {
         Optional var2 = var1.aaO();
         if (var2.isPresent()) {
            VN var3 = (VN)var2.get();
            if (var3.ej("modifier")) {
               String var4 = WordUtils.capitalizeFully(var3.getString("modifier"));
               var4 = var4.replace("_sword", "");
               return var4.replace("_bow", "");
            }
         }
      }

      return null;
   }

   void Q(List<String> var1) {
      TreeMap var2 = new TreeMap();

      for (int var3 = 0; var3 < var1.size(); var3++) {
         int var4 = ((String)var1.get(var3)).lastIndexOf(32);
         if (var4 < 0) {
            var4 = ((String)var1.get(var3)).length();
         }

         int var5 = bkB.indexOf(((String)var1.get(var3)).substring(0, var4).toLowerCase(Locale.US));
         if (var5 < 0) {
            var5 = 100 + var3;
         }

         var2.put(var5, var1.get(var3));
      }

      var1.clear();
      var1.addAll(var2.values());
   }

   public List<String> aEI() {
      return this.bkE;
   }

   public void R(List<String> var1) {
      this.bkE = var1;
   }

   public List<String> aEJ() {
      return this.bkF;
   }

   public void S(List<String> var1) {
      this.bkF = var1;
   }

   public String aEK() {
      return this.bkH;
   }

   public String aEL() {
      return this.bkI;
   }

   public void gI(String var1) {
      this.bkI = var1;
   }
}
