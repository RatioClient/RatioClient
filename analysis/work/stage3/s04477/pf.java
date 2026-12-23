package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class pf extends ph {
   public pf(oZ var1) {
      super(var1);
   }

   @Override
   public List<zu<?>> a(aIR var1) {
      ArrayList var2 = new ArrayList();
      var2.add(
         ((Ab)new Ab().bT("sba-stats-menu-main-container"))
            .d(
               new zu[]{
                  ((Ab)new Ab().bT("sba-profile-viewer-container-25")).l(b(var1, true)), ((Ab)new Ab().bT("sba-stats-menu-container-50")).l(a(var1, true))
               }
            )
      );
      return var2;
   }

   public static List<? extends zu<?>> a(aIR var0, boolean var1) {
      String var2 = var1 ? "sba-profile-viewer-text-wrapper-exp-small" : "sba-profile-viewer-text-wrapper-exp";
      return Arrays.asList(
         new zt()
            .bT("sba-profile-viewer-container-sub-25")
            .d(
               new zu[]{
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.LIGHT_PURPLE + LC.b("Taming")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.taming.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0, var0.playerSkills.taming).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.GRAY + LC.b("Mining")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.mining.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0, var0.playerSkills.mining).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.DARK_GREEN + LC.b("Foraging")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.foraging.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0, var0.playerSkills.foraging).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.GREEN + LC.b("Enchanting")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.enchanting.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0, var0.playerSkills.enchanting).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.DARK_RED + LC.b("Carpentry")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.carpentry.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0, var0.playerSkills.carpentry).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.YELLOW + LC.b("Farming")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.farming.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0, var0.playerSkills.farming).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.RED + LC.b("Combat")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.combat.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0, var0.playerSkills.combat).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.AQUA + LC.b("Fishing")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.fishing.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0, var0.playerSkills.fishing).bT("sba-profile-viewer-exp-bar")})
               }
            ),
         new zt()
            .bT("sba-profile-viewer-container-sub-25")
            .d(
               new zu[]{
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.BLUE + LC.b("Alchemy")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.alchemy.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0, var0.playerSkills.alchemy).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.DARK_PURPLE + LC.b("Runecrafting")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.runecrafting.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0, var0.playerSkills.runecrafting).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.GREEN + LC.b("Social")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.social.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0, var0.playerSkills.social).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.GOLD + LC.b("Revenant Slayer")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.zombieSlayer.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0.playerSkills.zombieSlayer).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.GOLD + LC.b("Tarantula Slayer")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.spiderSlayer.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0.playerSkills.spiderSlayer).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.GOLD + LC.b("Sven Slayer")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.wolfSlayer.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0.playerSkills.wolfSlayer).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.GOLD + LC.b("Enderman Slayer")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.endermanSlayer.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0.playerSkills.endermanSlayer).bT("sba-profile-viewer-exp-bar")}),
                  new zt()
                     .bT("sba-profile-viewer-text-wrapper")
                     .d(
                        new zu[]{
                           new Ah(WY.GOLD + LC.b("Blaze Slayer")).bT("sba-profile-viewer-text"),
                           new Ah(Integer.toString(var0.playerSkills.blazeSlayer.level)).bT("sba-profile-viewer-text-right")
                        }
                     ),
                  new zt().bT(var2).d(new zu[]{new Ig(var0.playerSkills.blazeSlayer).bT("sba-profile-viewer-exp-bar")})
               }
            )
      );
   }

   public static List<? extends zu<?>> b(aIR var0, boolean var1) {
      String var2 = var1 ? "sba-profile-viewer-text-wrapper-small" : "sba-profile-viewer-text-wrapper";
      String var3 = "";
      zt[] var10000 = new zt[15];
      zt var10003 = new zt().bT(var2);
      zu[] var10004 = new zu[4];
      var3 = "Health";
      var10004[0] = f("Health", var1);
      var10004[1] = new Ah(WY.RED + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.health.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.health, LC.b(var3));
      var10000[0] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "Defence";
      var10004[0] = f("Defence", var1);
      var10004[1] = new Ah(WY.GREEN + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.defense.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.defense, LC.b(var3));
      var10000[1] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "Strength";
      var10004[0] = f("Strength", var1);
      var10004[1] = new Ah(WY.RED + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.strength.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.strength, LC.b(var3));
      var10000[2] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "Speed";
      var10004[0] = f("Speed", var1);
      var10004[1] = new Ah(WY.WHITE + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.speed.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.speed, LC.b(var3));
      var10000[3] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "Crit Chance";
      var10004[0] = f("Crit Chance", var1);
      var10004[1] = new Ah(WY.DARK_BLUE + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.critChance.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.critChance, LC.b(var3));
      var10000[4] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "Crit Damage";
      var10004[0] = f("Crit Damage", var1);
      var10004[1] = new Ah(WY.DARK_BLUE + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.critDamage.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.critDamage, LC.b(var3));
      var10000[5] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "Attack Speed";
      var10004[0] = f("Attack Speed", var1);
      var10004[1] = new Ah(WY.YELLOW + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.attackSpeed.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.attackSpeed, LC.b(var3));
      var10000[6] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "Intelligence";
      var10004[0] = f("Intelligence", var1);
      var10004[1] = new Ah(WY.AQUA + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.intelligence.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.intelligence, LC.b(var3));
      var10000[7] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "SC Chance";
      var10004[0] = f("SC Chance", var1);
      var10004[1] = new Ah(WY.BLUE + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.seaCreatureChance.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.seaCreatureChance, LC.b(var3));
      var10000[8] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "Magic Find";
      var10004[0] = f("Magic Find", var1);
      var10004[1] = new Ah(WY.AQUA + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.magicFind.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.magicFind, LC.b(var3));
      var10000[9] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "Pet Luck";
      var10004[0] = f("Pet Luck", var1);
      var10004[1] = new Ah(WY.LIGHT_PURPLE + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.petLuck.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.petLuck, LC.b(var3));
      var10000[10] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "Ferocity";
      var10004[0] = f("Ferocity", var1);
      var10004[1] = new Ah(WY.RED + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.ferocity.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.ferocity, LC.b(var3));
      var10000[11] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "Ability Dmg";
      var10004[0] = f("Ability Dmg", var1);
      var10004[1] = new Ah(WY.RED + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.abilityDamage.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = a(var0.playerStats.abilityDamage, LC.b(var3));
      var10000[12] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[3];
      var3 = "Soulflow";
      var10004[0] = f("Soulflow", var1);
      var10004[1] = new Ah(WY.DARK_AQUA + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.w(var0.playerStats.soulflow))).bT("sba-profile-viewer-text-right");
      var10000[13] = var10003.d(var10004);
      var10003 = new zt().bT(var2);
      var10004 = new zu[4];
      var3 = "Magical Power";
      var10004[0] = f("Magical Power", var1);
      var10004[1] = new Ah(WY.GOLD + LC.b(var3)).bT("sba-profile-viewer-text");
      var10004[2] = new Ah(Integer.toString(XG.cx(var0.playerStats.magicalPower.total))).bT("sba-profile-viewer-text-right");
      var10004[3] = new II(
         LC.b("Common: {0}", Integer.toString(var0.playerStats.magicalPower.common))
            + "\n"
            + LC.b("Uncommon: {0}", Integer.toString(var0.playerStats.magicalPower.uncommon))
            + "\n"
            + LC.b("Rare: {0}", Integer.toString(var0.playerStats.magicalPower.rare))
            + "\n"
            + LC.b("Epic: {0}", Integer.toString(var0.playerStats.magicalPower.epic))
            + "\n"
            + LC.b("Legendary: {0}", Integer.toString(var0.playerStats.magicalPower.legendary))
            + "\n"
            + LC.b("Mythic: {0}", Integer.toString(var0.playerStats.magicalPower.mythic))
            + "\n"
            + LC.b("Special: {0}", Integer.toString(var0.playerStats.magicalPower.special))
            + "\n"
            + LC.b("Rift Prism: {0}", Integer.toString(var0.playerStats.magicalPower.riftPrism))
            + "\n"
            + LC.b("Total: {0}", Integer.toString(var0.playerStats.magicalPower.total)),
         "sba-profile-viewer"
      );
      var10000[14] = var10003.d(var10004);
      return Arrays.asList(var10000);
   }

   private static zu<?> f(String var0, boolean var1) {
      if (var1) {
         return null;
      } else {
         String var2 = "";
         switch (var0) {
            case "Health":
               var2 = WY.RED + "❤";
               break;
            case "Defence":
               var2 = WY.GREEN + "❈";
               break;
            case "Strength":
               var2 = WY.RED + "❁";
               break;
            case "Speed":
               var2 = WY.WHITE + "✦";
               break;
            case "Crit Chance":
               var2 = WY.DARK_BLUE + "☣";
               break;
            case "Crit Damage":
               var2 = WY.DARK_BLUE + "☠";
               break;
            case "Attack Speed":
               var2 = WY.YELLOW + "⚔";
               break;
            case "Intelligence":
               var2 = WY.AQUA + "✎";
               break;
            case "SC Chance":
               var2 = WY.BLUE + "α";
               break;
            case "Magic Find":
               var2 = WY.AQUA + "✯";
               break;
            case "Pet Luck":
               var2 = WY.LIGHT_PURPLE + "♣";
               break;
            case "Ferocity":
               var2 = WY.RED + "⫽";
               break;
            case "Ability Dmg":
               var2 = WY.RED + "๑";
               break;
            case "Soulflow":
               var2 = WY.DARK_AQUA + "⸎";
               break;
            case "Magical Power":
               var2 = WY.LIGHT_PURPLE + "\ud83d\udd2e";
         }

         return new Ah(var2).bT("sba-profile-viewer-text-prefix");
      }
   }

   private static zu<?> a(aIR.y var0, String var1) {
      return new II(
         LC.b("Base {0}: {1}", var1, Integer.toString(XG.cx(var0.base)))
            + "\n"
            + LC.b("Passive {0} bonus: {1}", var1, Integer.toString(XG.cx(var0.passive)))
            + "\n"
            + LC.b("Item {0} bonus: {1}", var1, Integer.toString(XG.cx(var0.bonus)))
            + "\n"
            + LC.b("Final {0}: {1}", var1, Integer.toString(XG.cx(var0.total))),
         "sba-profile-viewer"
      );
   }
}
