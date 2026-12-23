package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.math.BigDecimal;
import java.util.Arrays;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajY;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.alB;
import net.badlion.a.aoE;
import net.badlion.a.apL;
import net.badlion.a.asF;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.util.ab;
import org.joml.Vector3i;

public class x extends aiP {
   private static final Pattern bmH = Pattern.compile("\\[NPC] Puzzler: ([▲▶▼◀]+)");
   private static final Pattern bmI = Pattern.compile("\\[NPC] Puzzler: ✌✓");
   public static final Pattern ALPHA_NUMERIC_PATTERN = Pattern.compile("[^a-z A-Z:0-9_/'.!§\\[\\]❤]");
   private static final List<Pattern> bmJ = Arrays.asList(
      Pattern.compile(" ☺ You found a ([a-zA-Z]+) Jerry!"),
      Pattern.compile(" ☺ Some ([a-zA-Z]+) Jerry was hiding, but you found it!"),
      Pattern.compile(" ☺ A wild ([a-zA-Z]+) Jerry spawned!"),
      Pattern.compile(" ☺ A ([a-zA-Z]+) Jerry appeared!"),
      Pattern.compile(" ☺ You located a hidden ([a-zA-Z]+) Jerry!"),
      Pattern.compile(" ☺ There is a ([a-zA-Z]+) Jerry!"),
      Pattern.compile(" ☺ You discovered a ([a-zA-Z]+) Jerry!")
   );
   private Vector3i bmK;
   @aiG
   private final ajZ.a bmL = new ajZ.a().aHW().a(ake.STARTS_WITH, "PET DROP! Scatha").a((var0, var1) -> {
      String var2 = var0.qE.ajq().split(" ")[2];
      asF var3 = asF.getRarityColorFromString(var2);
      aiP.getSkyblockAddons().aCP().c(var3);
   });
   @aiG
   private final ajZ.a bmM = new ajZ.a().aHW().a(ake.STARTS_WITH, "HEART OF THE MOUNTAIN TIER ").a((var0, var1) -> aoE.aRT().aRR().fE(false));
   @aiG
   private final ajZ.a bmN = new ajZ.a()
      .aHW()
      .b(
         Pattern.compile(
            "((\\[(✌|[0-9]*)\\] )?([^\\w\\[\\]] )?|Party > |Guild > )*(\\[([a-zA-Z+])*\\] )?(?<name>\\w+)( \\[([a-zA-Z])*\\])?: x: (?<valueX>[\\+\\-0-9.]+), y: (?<valueY>[\\+\\-0-9.]+), z: (?<valueZ>[+\\-0-9.]+)( \\| (?<location>[⏣a-zA-Z \\[\\]!]*))?"
         )
      )
      .a(
         (var0, var1) -> {
            String var2 = var1.group("location");
            aiP.getSkyblockAddons()
               .aDr()
               .a(
                  var1.group("name"),
                  Float.parseFloat(var1.group("valueX")),
                  Float.parseFloat(var1.group("valueY")),
                  Float.parseFloat(var1.group("valueZ")),
                  var2
               );
         }
      );
   @aiG
   private final ajZ.a bmO = new ajZ.a().aHW().b(Pattern.compile(" ☠ (?<username>\\w+) (?<causeOfDeath>.+)\\.")).a((var0, var1) -> {
      String var2 = var1.group("causeOfDeath");
      if (!var2.equals("reconnected")) {
         String var4 = var1.group("username");
         UP var3;
         if (var4.equals("You")) {
            if (aiP.getSkyblockAddons().preventMovementOnDeath.isTrue()) {
               db.jI.cK();
            }

            String var5 = ais.bhA.getProfileName();
            if (var5 != null) {
               Map var6 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().profileEnabledChallenges;
               if (var6.containsKey(var5)) {
                  Set var7 = (Set)var6.get(var5);
                  if (var7.contains(ajY.HARDCORE)) {
                     Xl var8 = ab.a(LC.b("You died while hardcore mode was enabled. Your SkyblockAddons hardcore status has been removed."), WY.RED);
                     db.minecraft.UP().f(var8);
                     var7.remove(ajY.HARDCORE);
                  } else if (var7.contains(ajY.SOFTCORE)) {
                     String var10 = var1.group(1);
                     if (!var10.equals("fell into the void.") && !var10.equals("died.")) {
                        Xl var9 = ab.a(LC.b("You died while softcore mode was enabled. Your SkyblockAddons softcore status has been removed."), WY.RED);
                        db.minecraft.UP().f(var9);
                        var7.remove(ajY.SOFTCORE);
                     }
                  }
               }
            }

            var3 = db.minecraft.UP();
            ais.bhY.gM(var2);
            ais.bhD.aJA().ifPresent(var0x -> var0x.aKV().aLw());
         } else {
            var3 = db.minecraft.kA().eU(var4);
            ais.bhD.aJA().flatMap(var1x -> var1x.hE(var4)).ifPresent(alB::aLw);
         }

         if (var3 != null) {
            ais.bhD.a(var3, var2);
         }
      }
   });
   @aiG
   private final ajZ.a bmP = new ajZ.a()
      .aHW()
      .b(Pattern.compile("\\[NPC] Wizard: Oh my lovely crystal ball, mi so happy"))
      .a((var0, var1) -> aiP.getSkyblockAddons().aCL().aTu());
   @aiG
   private final ajZ.a bmQ = new ajZ.a().aHV().b(Pattern.compile("^(?:§r)?§eYou added a minute of rain!")).a((var0, var1) -> {
      net.badlion.clientcommon.mods.misc.skyblockaddons.mods.f var2 = aiP.getSkyblockAddons().aCH();
      if (var2.aSZ() != -1L && var2.aSZ() >= System.currentTimeMillis()) {
         var2.ac(var2.aSZ() + 60000L);
      } else {
         var2.ac(System.currentTimeMillis() + 60000L);
      }
   });
   @aiG
   private final ajZ.a bmR = new ajZ.a()
      .aHW()
      .a(ake.STARTS_WITH)
      .ab(Arrays.asList("Warped to ", "Warped from ", "This Teleport Pad does not have a destination set!"))
      .a(() -> aiP.getSkyblockAddons().disableTeleportPadMessages.isTrue())
      .a((var0, var1) -> null);
   @aiG
   private final ajZ.a bmS = new ajZ.a()
      .aHW()
      .ab(
         Arrays.asList(
            "I feel like I can fly!",
            "What was in that soup?",
            "Hmm… tasty!",
            "Hmm... tasty!",
            "You can now fly for 2 minutes.",
            "Your flight has been extended for 2 extra minutes.",
            "You can now fly for 200 minutes.",
            "Your flight has been extended for 200 extra minutes."
         )
      )
      .a(() -> aiP.getSkyblockAddons().disableMagicalSoupMessages.isTrue())
      .a((var0, var1) -> null);
   @aiG
   private final ajZ.a bmT = new ajZ.a()
      .aHW()
      .a(ake.STARTS_WITH, "[Bazaar] Cancelled")
      .b(Pattern.compile("\\[Bazaar] Cancelled! Refunded ((?<refund>[0-9.,]+) coins|(?<amount>[0-9,]+)x (?<item>.+)) from cancelling (Buy Order|Sell Offer)!"))
      .a((var0, var1) -> {
         String var2 = var0.bqz;
         double var3 = 0.0;
         int var5 = 0;
         String var6 = "";
         ais var7 = aiP.getSkyblockAddons();
         if (var2.endsWith("Buy Order!")) {
            var3 = Double.parseDouble(var1.group("refund").replaceAll(",", ""));
            if (var3 >= 10000.0) {
               var3 = Math.round(var3);
            }
         } else if (var2.endsWith("Sell Offer!")) {
            var5 = Integer.parseInt(var1.group("amount"));
            var6 = var1.group("item");
         }

         for (int var8 = 0; var8 < var7.aCz().aVi().size(); var8++) {
            apL.a var9 = var7.aCz().aVi().get(var8);
            if (var2.endsWith("Buy Order!") && var9.aVo()) {
               if (BigDecimal.valueOf(var3 >= 10000.0 ? Math.round(var9.aVm()) : var9.aVm()).compareTo(BigDecimal.valueOf(var3)) == 0) {
                  var7.aCz().aVi().remove(var8);
                  break;
               }
            } else if (var2.endsWith("Sell Offer!") && !var9.aVo() && var9.getProduct().equalsIgnoreCase(var6) && var9.aVn() == var5) {
               var7.aCz().aVi().remove(var8);
               break;
            }
         }
      });
   @aiG
   private final ajZ.a bmU = new ajZ.a().aHV().b(Pattern.compile("(?:§r)?§6§lRARE DROP! §r§5Summoning Eye§r")).a((var0, var1) -> {
      if (aiP.getSkyblockAddons().alertSummoningEye.isTrue()) {
         db.minecraft.UP().b("random.orb", 1.0F, 0.5F);
         ais.bha.a(u.a.SUMMONING_EYE_ALERT, System.currentTimeMillis());
      }

      PersistentValuesManager.a var2 = ais.bhq.aFe();
      UUID var3 = db.getInstance().getActiveModProfile().getModProfileInfo().anH();
      PersistentValuesManager.b var4 = var2.z(var3);
      if (var4 == null) {
         if (var2.kills <= 0 && var2.totalKills <= 0 && var2.summoningEyeCount <= 0) {
            var4 = new PersistentValuesManager.b();
         } else {
            var4 = new PersistentValuesManager.b(var2.kills, var2.totalKills, var2.summoningEyeCount);
            var2.kills = 0;
            var2.totalKills = 0;
            var2.summoningEyeCount = 0;
         }

         var2.a(var4);
      }

      var4.summoningEyeCount++;
      ais.bhq.save();
   });
   @aiG
   private final ajZ.a bmV = new ajZ.a().aHV().b(Pattern.compile("(?:§r)?§aA special §r§5Zealot §r§ahas spawned nearby!§r")).a((var0, var1) -> {
      ais var2 = aiP.getSkyblockAddons();
      if (var2.alertSpecialZealot.isTrue()) {
         db.minecraft.UP().b("random.orb", 1.0F, 0.5F);
         ais.bha.a(u.a.SPECIAL_ZEALOT_ALERT, System.currentTimeMillis());
      }

      PersistentValuesManager.a var3 = ais.bhq.aFe();
      UUID var4 = db.getInstance().getActiveModProfile().getModProfileInfo().anH();
      PersistentValuesManager.b var5 = var3.z(var4);
      if (var5 == null) {
         if (var3.kills <= 0 && var3.totalKills <= 0 && var3.summoningEyeCount <= 0) {
            var5 = new PersistentValuesManager.b();
         } else {
            var5 = new PersistentValuesManager.b(var3.kills, var3.totalKills, var3.summoningEyeCount);
            var3.kills = 0;
            var3.totalKills = 0;
            var3.summoningEyeCount = 0;
         }

         var3.a(var5);
      }

      int var6 = var5.kills;
      var5.totalKills += var6;
      var5.kills = -1;
      ais.bhq.save();
      if (var2.zealotCounter.isTrue()) {
         Xl var7 = ab.a(" (" + var6 + ")", WY.GRAY);
         var0.qE.s(var7);
         return var0.qE;
      } else {
         return null;
      }
   });

   public Xl b(Xl var1, int var2) {
      String var3 = var1.ajq();
      String var4 = var1.ajo();
      ais var5 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var2 == 0) {
         String var6 = WY.getTextWithoutFormattingCodes(var3);
         y.gW(var4);
         if (var5.isEnabled()) {
            if (var5.jerrySpawnAlert.isTrue() || var5.jerrySpawnTracker.isTrue() || var5.jerrySpawnCooldown.isTrue()) {
               label102:
               for (Pattern var8 : bmJ) {
                  Matcher var9 = var8.matcher(var6);
                  if (var9.matches()) {
                     String var10 = var9.group(1);
                     PersistentValuesManager.a var12 = ais.bhq.aFe();
                     String var13 = var10.toLowerCase(Locale.ROOT);
                     u.a var11;
                     switch (var13) {
                        case "green":
                           if (var5.jerrySpawnTracker.isTrue()) {
                              var12.greenJerryBoxes++;
                           }

                           var11 = u.a.GREEN_JERRY_SPAWN;
                           break;
                        case "blue":
                           if (var5.jerrySpawnTracker.isTrue()) {
                              var12.blueJerryBoxes++;
                           }

                           var11 = u.a.BLUE_JERRY_SPAWN;
                           break;
                        case "purple":
                           if (var5.jerrySpawnTracker.isTrue()) {
                              var12.purpleJerryBoxes++;
                           }

                           var11 = u.a.PURPLE_JERRY_SPAWN;
                           break;
                        case "golden":
                           if (var5.jerrySpawnTracker.isTrue()) {
                              var12.goldenJerryBoxes++;
                           }

                           var11 = u.a.GOLDEN_JERRY_SPAWN;
                           break;
                        default:
                           break label102;
                     }

                     long var23 = System.currentTimeMillis();
                     if (var5.jerrySpawnAlert.isTrue()) {
                        ais.bha.a(var11, var23);
                     }

                     if (var5.jerrySpawnCooldown.isTrue()) {
                        var12.lastJerryBoxTime = var23;
                     }

                     if (var5.jerrySpawnTracker.isTrue() || var5.jerrySpawnCooldown.isTrue()) {
                        ais.bhq.save();
                     }
                     break;
                  }
               }
            }

            if (asw.getCurrentLocation() == asw.DWARVEN_MINES && var5.puzzlerSolver.isTrue() && var6.startsWith("[NPC] Puzzler:")) {
               Matcher var16 = bmH.matcher(var6);
               if (var16.matches()) {
                  String var18 = var16.group(1);
                  int var19 = 181;
                  short var20 = 195;
                  int var21 = 135;

                  for (char var15 : var18.toCharArray()) {
                     switch (var15) {
                        case '▲':
                           var21++;
                           break;
                        case '▶':
                           var19--;
                           break;
                        case '▼':
                           var21--;
                           break;
                        case '◀':
                           var19++;
                     }
                  }

                  this.bmK = new Vector3i(var19, var20, var21);
               } else {
                  var16 = bmI.matcher(var6);
                  if (var16.matches()) {
                     this.bmK = null;
                  }
               }
            }
         }
      }

      return var1;
   }

   public Vector3i aFM() {
      return this.bmK;
   }
}
