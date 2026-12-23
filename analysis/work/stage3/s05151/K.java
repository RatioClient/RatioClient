package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.google.common.collect.ImmutableMap;
import java.time.Instant;
import java.time.LocalDate;
import java.time.LocalDateTime;
import java.time.Period;
import java.time.ZoneId;
import java.time.ZonedDateTime;
import java.time.format.DateTimeFormatter;
import java.time.format.DateTimeFormatterBuilder;
import java.time.format.FormatStyle;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Optional;
import java.util.Set;
import java.util.TreeSet;
import java.util.WeakHashMap;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UX;
import net.badlion.a.UZ;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.WY;
import net.badlion.a.Wr;
import net.badlion.a.aCN;
import net.badlion.a.aRe;
import net.badlion.a.aRh;
import net.badlion.a.afk;
import net.badlion.a.ais;
import net.badlion.a.anK;
import net.badlion.a.aoS;
import net.badlion.a.apo;
import net.badlion.a.app;
import net.badlion.a.apq;
import net.badlion.a.asF;
import net.badlion.a.asp;
import net.badlion.a.asu;
import net.badlion.a.asw;
import net.badlion.a.asz;
import net.badlion.a.db;
import net.badlion.clientcommon.util.Pair;
import net.badlion.clientcommon.util.U;
import net.badlion.clientcommon.util.bZ;
import net.badlion.clientcommon.util.bv;
import net.badlion.clientcommon.util.ct;
import org.apache.commons.lang3.math.NumberUtils;
import org.jetbrains.annotations.NotNull;

public class K {
   public static final TreeSet<Integer> boM = new TreeSet<>(Arrays.asList(0, 50, 100, 250, 500, 1000, 2500, 5500, 10000, 15000));
   private static final Pattern boN = Pattern.compile("^§5§o((§[89]|§d§l)([\\w \\-]+)(§9, )?){1,3}$");
   private static final Pattern boO = Pattern.compile("§.§.(§9[\\w ]+(, )?)+");
   private static final Pattern boP = Pattern.compile("([\\w -](, )?)+");
   private static final Pattern boQ = Pattern.compile("(\\u00A7k)(.+\\u00A7r)(\\u00A7[0-9])?");
   private static final Pattern boR = Pattern.compile("^(?<name>.+?)(?: x(?<size>\\d+))?");
   private static final Map<app, String> boS = ImmutableMap.builder()
      .put(app.RUBY, "§7Gain back §a1%§7 of your missing §c❤ Health")
      .put(app.SAPPHIRE, "§7Gain §b+5 ✎ Mana")
      .put(app.JASPER, "§7Gain §c+10 ❁ Strength§7 for §a5s")
      .put(app.AMETHYST, "§7Gain §a+10 ❈ Defense§7 for §a5s")
      .put(app.AMBER, "§7Gain §6+30 ⸕ Mining Speed§7 for §a5s")
      .put(app.OPAL, "§7Gain §f+10 ❂ True Defence§7 for §a5s")
      .build();
   private static final DateTimeFormatter boT = DateTimeFormatter.ofPattern("M/d/yy h:mm a", Locale.US);
   private static final DateTimeFormatter boU = DateTimeFormatter.ofPattern("d/M/yy HH:mm", Locale.US);
   private static final DateTimeFormatter boV = new DateTimeFormatterBuilder()
      .append(DateTimeFormatter.ofLocalizedDateTime(FormatStyle.MEDIUM, FormatStyle.SHORT))
      .toFormatter();
   private static final aRe boW = new aRe().ie(false);
   private final transient Map<Vg, Double> boX = new WeakHashMap<>();
   public transient boolean boY;
   public transient U boZ;
   public transient aCN bpa;
   public transient int bpb = -1;
   public transient List<Pair<Pattern, aCN>> bpc;
   public transient Map<Integer, Pair<aCN, Integer>> bpd;
   public transient boolean aBX;
   private transient Map<String, Set<String>> bpe = new L(this);

   public void aHf() {
      this.boY = false;
      this.boZ = null;
      this.bpa = null;
      this.bpb = -1;
      this.bpc = null;
      this.bpd = null;
      this.aBX = false;
   }

   public void a(@NotNull Vg var1, List<String> var2) {
      this.a(false, var1, var2);
   }

   public void a(boolean var1, @NotNull Vg var2, List<String> var3) {
      if (asw.isOnSkyblock()) {
         if (this.fi(var1)) {
            var3.clear();
         } else {
            ais var4 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            boolean var5 = var4.isEnabled();
            if (var5) {
               var2 = var4.aCM().b(var1, var2, var3);
               if (var4.hideExCoops.isTrue()) {
                  this.X(var3);
               }

               if (var3.size() > 1 && ((String)var3.get(1)).contains("Power Stone")) {
                  this.Y(var3);
               }

               if (var4.hideGreyEnchants.isTrue()) {
                  boolean var6 = true;
                  Wr var7 = db.minecraft.US();
                  if (var7 != null && var7.afN()) {
                     UZ var8 = var7.afP();
                     String var9 = var8.ZQ();
                     if ("Enchant Item".equals(var9)) {
                        var6 = false;
                     }
                  }

                  if (var6) {
                     for (int var27 = 1; var27 <= 3; var27++) {
                        if (var27 < var3.size()) {
                           String var35 = (String)var3.get(var27);
                           if (!var35.startsWith("§5§o§9")
                              && (
                                 var35.contains("Respiration")
                                    || var35.contains("Aqua Affinity")
                                    || var35.contains("Depth Strider")
                                    || var35.contains("Efficiency")
                              )) {
                              var3.remove(var35);
                              var27--;
                           }
                        }
                     }
                  }
               }

               if (var4.replaceRomanNumerals.isTrue()) {
                  for (int var20 = 0; var20 < var3.size() - 1; var20++) {
                     var3.set(var20, bZ.parseString((String)var3.get(var20)));
                  }
               }

               if (var4.organizeEnchantments.isTrue()) {
                  ArrayList var21 = new ArrayList();
                  int var23 = -1;
                  int var28 = -1;

                  for (int var36 = 0; var36 < var3.size(); var36++) {
                     if (boO.matcher((CharSequence)var3.get(var36)).matches()) {
                        String var10 = WY.getTextWithoutFormattingCodes((String)var3.get(var36));
                        int var11 = var10.indexOf(44);
                        if (var11 >= 0 && var10.length() > var11 + 2) {
                           var21.add(var10.substring(0, var11));
                           var21.add(var10.substring(var11 + 2));
                        } else {
                           var21.add(var10);
                        }

                        if (var23 < 0) {
                           var23 = var36;
                        }
                     } else if (var23 >= 0) {
                        var28 = var36;
                        break;
                     }
                  }

                  if (var21.size() > 4) {
                     var3.subList(var23, var28).clear();
                     ais.bhj.Q(var21);
                     int var37 = var21.size() < 15 ? 2 : 3;

                     for (int var47 = 0; !var21.isEmpty(); var47++) {
                        StringBuilder var61 = new StringBuilder();
                        var61.append("§5§o");

                        for (int var12 = 0; var12 < var37 && !var21.isEmpty(); var12++) {
                           var61.append("§9");
                           var61.append((String)var21.get(0));
                           var61.append(", ");
                           var21.remove(0);
                        }

                        var61.setLength(var61.length() - 2);
                        var3.add(var23 + var47, var61.toString());
                     }
                  }
               }

               ais.bic.c(var2, var3);
            }

            Optional var22 = var2.aaO();
            if (var22.isPresent()) {
               ais var24 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
               VN var29 = (VN)var22.get();
               if (var24.isEnabled() && var24.useCustomEnchantColors.isTrue()) {
                  VN var38 = var29.en("enchantments");
                  if (!var38.ady().isEmpty()) {
                     if (var38.ej("aiming")) {
                        var38.o("dragon_tracer", var38.ek("aiming"));
                     }

                     for (afk var62 : var24.customEnchantColorSettings.awX()) {
                        asu var71 = var62.awZ();
                        String var13 = var71.getTag();
                        int var14 = var38.ek(var13);
                        if (var14 == 0) {
                           var14 = var38.ek(var13.toUpperCase(Locale.ROOT));
                        }

                        if (var62.eT(var14)) {
                           for (int var15 = 0; var15 < var3.size(); var15++) {
                              String var16 = (String)var3.get(var15);
                              if (var62.getPattern().matcher(WY.getTextWithoutFormattingCodes(var16)).find()) {
                                 var3.set(var15, var16.replace(var62.getDisplayName(), "§l" + var62.getDisplayName()));
                              }
                           }
                        }

                        boolean var89 = var14 != 0;
                        if (var89) {
                           if (!this.boY) {
                              this.boY = true;
                              this.bpc = new ArrayList<>();
                           }

                           this.bpc.add(Pair.of(var62.getPattern(), var62.eU(var14)));
                        }
                     }
                  }
               }

               if (var5) {
                  int var39 = var3.size();
                  var39--;
                  if (db.minecraft.getGameSettings().ahq()) {
                     var39 -= 2;
                     if (var2.aaS()) {
                        var39--;
                     }

                     VN var49 = var2.aaN().en("display");
                     if (var49 != null && var49.ej("color")) {
                        int var63 = var3.indexOf("§oDyed");
                        String var72 = "Color: #" + Integer.toHexString(var49.ek("color"));
                        if (var63 != -1) {
                           var3.remove(var63);
                           var3.add(var63, var72);
                        } else {
                           var3.add(1, var72);
                        }
                     }
                  }

                  if (var39 < 0) {
                     var39 = 0;
                  }

                  if (var4.showAnvilUses.isTrue() && var29.m("anvil_uses", 3)) {
                     int var50 = var29.ek("anvil_uses");
                     if (var29.m("hot_potato_count", 3)) {
                        var50 -= var29.ek("hot_potato_count");
                     }

                     if (var50 > 0) {
                        var3.add(var39++, LC.b("Anvil Uses: {0}", String.valueOf(var50)));
                     }
                  }

                  if (var4.showBrokenFragments.isTrue() && var2.getDisplayName().contains("Dragon Fragment") && var29.ej("bossId") && var29.ej("spawnedFor")) {
                     var3.add(var39++, "§c§lBROKEN FRAGMENT§r");
                  }

                  if (var4.showBaseStatBoost.isTrue() && var29.m("baseStatBoostPercentage", 3)) {
                     int var51 = var29.ek("baseStatBoostPercentage");
                     WY var64 = var4.showBaseStatBoostColor;
                     if (var4.showBaseStatBoostColorByRarity.isTrue()) {
                        int var73 = var51 / 10;
                        if (var73 < 0) {
                           var73 = 0;
                        }

                        if (var73 >= asF.values().length) {
                           var73 = asF.values().length - 1;
                        }

                        var64 = asF.values()[var73].getColorCode();
                     }

                     var3.add(var39++, "§7Base Stat Boost: " + var64 + "+" + var51 + "%");
                  }

                  if (var4.showExpertiseKills.isTrue() && var2.kC().aac() && var29.m("expertise_kills", 3)) {
                     int var52 = var29.ek("expertise_kills");
                     WY var65 = var4.showExpertiseKillsColor;
                     if (var52 >= boM.last()) {
                        var3.add(var39++, "§7Expertise Kills: " + var65 + var52 + " (Maxed)");
                     } else {
                        var3.add(var39++, "§7Expertise Kills: " + var65 + var52 + " / " + boM.higher(var52));
                     }
                  }

                  if (var4.showSwordKills.isTrue()) {
                     String var53 = var29.getString("uuid");
                     Integer var66 = ais.bhR.aUJ().get(var53);
                     if (var66 == null) {
                        Map var74 = ais.bhx.aGj();
                        if (!var74.isEmpty() && var29.ej("id")) {
                           String var78 = var29.getString("id");
                           aoS var82 = (aoS)var74.get(var78);
                           if (var82 != null && var82.mq() != null && var82.mq().equals("SWORD")) {
                              if (!var29.ej("sword_kills")) {
                                 var29.o("sword_string", 0);
                              }

                              int var90 = ais.bhR.iU(var53);
                              ais.bhR.aUJ().put(var53, var90);
                              if (var90 > 0) {
                                 WY var93 = var4.showSwordKillsColor;
                                 var3.add(var39++, "§7Sword Kills: " + var93 + var90);
                              }
                           }
                        }
                     } else if (var66 > 0) {
                        WY var75 = var4.showSwordKillsColor;
                        var3.add(var39++, "§7Sword Kills: " + var75 + var66);
                     }
                  }

                  if (var4.showItemDungeonFloor.isTrue() && var29.m("item_tier", 3)) {
                     int var54 = var29.ek("item_tier");
                     WY var67 = var4.showItemDungeonFloorColor;
                     var3.add(var39++, "§7Obtained on Floor: " + var67 + (var54 == 0 ? "Entrance" : var54));
                  }

                  if (var4.showRarityUpgraded.isTrue() && var29.m("rarity_upgrades", 3)) {
                     int var55 = 0;

                     for (String var76 : var3) {
                        String var79 = var76.split(" ")[0];
                        if (var79.contains("§ka")) {
                           break;
                        }

                        var55++;
                     }

                     var3.add(var55, var4.showRarityUpgradedColor + "§lRARITY UPGRADED");
                  }

                  if (var24.showPowerScrollBuffs.isTrue() && var29.ady().contains("power_ability_scroll")) {
                     int var56 = net.badlion.clientcommon.util.cm.a("⦾ ", var3, false);

                     while (var3.size() > var56 + 1 && !WY.getTextWithoutFormattingCodes((String)var3.get(var56 + 1)).trim().equals("")) {
                        var56++;
                     }

                     this.a(var3, var56 + 1, var29);
                  }

                  if (var24.showGemstoneBuffs.isTrue() && var29.ady().contains("gems")) {
                     this.a(var3, var2, var29.en("gems"));
                  }

                  if (var4.showItemPriceInfo.isTrue() && (var1 || var4.showItemPriceWithKeybind.isFalse() || var4.isShowItemStackPrice.isTrue())) {
                     for (int var57 = 0; var57 < var3.size(); var57++) {
                        String var69 = (String)var3.get(var57);
                        if (var69.contains("Soulbound ")) {
                           var3.add(WY.DARK_RED + LC.b("Cannot be sold") + WY.RESET);
                           break;
                        }
                     }

                     if (ais.bhx.aGi()) {
                        int var58 = var2.getStackSize();
                        int var70 = -1;
                        anK.b var77 = anK.T(var2);
                        if (var77 != null) {
                           try {
                              asF var80 = asF.valueOf(var77.tier);
                              String var83 = var77.type + ";" + var80.ordinal();
                              this.a(var83, var3, 1, -1, var2);
                           } catch (IllegalArgumentException var18) {
                           }
                        } else {
                           String var81 = var29.getString("id");
                           if (var81 != null) {
                              if ("ENCHANTED_BOOK".equals(var81)) {
                                 if (var2.aaM()) {
                                    VN var88 = var29.en("enchantments");
                                    if (var88 != null) {
                                       Set var92 = var88.ady();
                                       if (!var92.isEmpty()) {
                                          String var95 = (String)var92.iterator().next();
                                          var81 = var95.toUpperCase(Locale.ROOT) + ";" + var88.ek(var95);
                                       }
                                    }
                                 }
                              } else if (!"RUNE".equals(var81) && !"UNIQUE_RUNE".equals(var81)) {
                                 if (!"PARTY_HAT_CRAB".equals(var81) && !"PARTY_HAT_CRAB_ANIMATED".equals(var81)) {
                                    if ("PARTY_HAT_SLOTH".equals(var81)) {
                                       if (var2.aaM()) {
                                          String var86 = var29.getString("party_hat_emoji");
                                          if (var86 != null) {
                                             var81 = var81 + "_" + var86.toUpperCase(Locale.ROOT);
                                          }
                                       }
                                    } else {
                                       var70 = var29.ek("dungeon_item_level");
                                       if (var29.ej("upgrade_level")) {
                                          int var87 = var29.ek("upgrade_level");
                                          var70 = Math.max(var70, var87);
                                       }
                                    }
                                 } else if (var2.aaM()) {
                                    String var85 = var29.getString("party_hat_color");
                                    if (var85 != null) {
                                       var81 = var81 + "_" + var85.toUpperCase(Locale.ROOT);
                                    }
                                 }
                              } else if (var2.aaM()) {
                                 VN var84 = var29.en("runes");
                                 if (var84 != null) {
                                    Set var91 = var84.ady();
                                    if (!var91.isEmpty()) {
                                       String var94 = (String)var91.iterator().next();
                                       var81 = var81 + ":" + var94 + ":" + var84.ek(var94);
                                    }
                                 }
                              }

                              this.a(var81, var3, var58, var70, var2);
                           }
                        }
                     }
                  }
               }
            } else if (!var2.isEmpty()
               && var4.showItemPriceInfo.isTrue()
               && (var4.showItemPriceWithKeybind.isFalse() || var4.isShowItemStackPrice.isTrue())
               && ais.bhx.aGi()
               && var2.aaG()) {
               anK.b var25 = anK.T(var2);
               if (var25 != null) {
                  try {
                     asF var30 = asF.valueOf(var25.tier);
                     String var42 = var25.type + ";" + var30.ordinal();
                     this.a(var42, var3, var1 ? var2.getStackSize() : 1, -1, var2);
                  } catch (IllegalArgumentException var17) {
                  }
               } else {
                  String var31 = WY.getTextWithoutFormattingCodes(var2.getDisplayName());
                  Matcher var43 = boR.matcher(var31);
                  if (!var43.matches()) {
                     return;
                  }

                  int var59 = NumberUtils.toInt(var43.group("size"), 1);
                  if (var2.aaF().equals("enchanted_book")) {
                     var31 = "Enchanted Book;" + var31;
                     var31 = ais.bhx.hb(var31);
                  } else {
                     var31 = var43.group("name");
                     if (var31.endsWith(" Essence")) {
                        var31 = ais.bhx.hb(var31);
                     }
                  }

                  if (var31 == null) {
                     return;
                  }

                  this.a(var31, var3, var59, -1, var2);
               }
            }

            if (var5 && var22.isPresent()) {
               try {
                  VN var26 = (VN)var22.get();
                  ZonedDateTime var34 = null;
                  if (var26.m("timestamp", 4)) {
                     long var44 = var26.getLong("timestamp");
                     var34 = ZonedDateTime.ofInstant(Instant.ofEpochMilli(var44), ZoneId.systemDefault());
                  } else if (var26.m("timestamp", 8)) {
                     String var45 = var26.getString("timestamp");
                     LocalDateTime var60 = var45.endsWith("M") ? LocalDateTime.parse(var45, boT) : LocalDateTime.parse(var45, boU);
                     var34 = ZonedDateTime.of(var60, ZoneId.of("America/Toronto")).withZoneSameInstant(ZoneId.systemDefault());
                  }

                  if (var34 != null) {
                     if (var4.showItemTimestamp.isTrue() && var4.showItemAgeKeybind.matches()) {
                        Period var46 = Period.between(var34.toLocalDate(), LocalDate.now());
                        var3.add(LC.b("Item Age: {0}", WY.DARK_GRAY + ct.a(var46)));
                     } else if (var4.showItemTimestamp.isTrue()) {
                        var3.add(LC.b("Timestamp: {0}", WY.DARK_GRAY + var34.format(boV)));
                     }
                  }
               } catch (Exception var19) {
               }
            }
         }
      }
   }

   private void X(List<String> var1) {
      String var2 = asw.getProfileName();
      Set var3 = this.bpe.get(var2);
      if (var3 != null && !var3.isEmpty()) {
         boolean var4 = false;
         Iterator var5 = var1.iterator();

         while (var5.hasNext()) {
            String var6 = WY.getTextWithoutFormattingCodes((String)var5.next()).trim();
            if (var6.equals("Click to view!")) {
               return;
            }

            if (var6.equals("Co-op Contributions:")) {
               var4 = true;
            } else if (var4) {
               String[] var7 = var6.split(":")[0].split(" ");
               if (var7.length != 0) {
                  String var8 = var7[var7.length - 1].toLowerCase(Locale.ROOT);
                  if (var3.contains(var8)) {
                     var5.remove();
                  }
               }
            }
         }
      }
   }

   private void b(Vg var1, List<String> var2) {
      if (!var1.isEmpty()) {
         Optional var3 = var1.aaO();
         if (var3.isPresent()) {
            String var4 = "ExtraAttributes: " + this.j((VN)var3.get());
            String[] var5 = var4.split("\n");

            for (Object var9 : var5) {
               var2.add(WY.GRAY + var9);
            }
         }
      }
   }

   private String j(VN var1) {
      String var2 = db.minecraft.Vp().x(var1);
      StringBuilder var3 = new StringBuilder();
      int var4 = 0;

      for (char var8 : var2.toCharArray()) {
         boolean var9 = false;
         char var10 = '\n';
         switch (var8) {
            case ',':
               var9 = true;
               var3.append(var8);
               break;
            case ':':
               var3.append(var8);
               var3.append(' ');
               break;
            case '[':
            case '{':
               var4++;
               var9 = true;
               var3.append(var8);
               break;
            case ']':
            case '}':
               var4--;
               var10 = var8;
               var9 = true;
               break;
            default:
               var3.append(var8);
         }

         if (var9) {
            var3.append("\n");

            for (int var11 = 0; var11 < var4; var11++) {
               var3.append("    ");
            }
         }

         if (var10 != '\n') {
            var3.append(var10);
         }
      }

      return var3.toString();
   }

   private void Y(@NotNull List<String> var1) {
      int var2 = -1;

      for (int var3 = 0; var3 < var1.size(); var3++) {
         String var4 = (String)var1.get(var3);
         if (var4.contains("§6Magical Power")) {
            var2 = var3;
            break;
         }
      }

      if (var2 != -1) {
         for (int var7 = var2; var7 < var1.size(); var7++) {
            String var8 = (String)var1.get(var7);
            if (var8.length() < 5) {
               return;
            }

            Matcher var5 = boQ.matcher(var8);
            if (var5.find()) {
               String var6 = ((String)var1.get(var7)).replace(var5.group(1), "");
               var1.set(var7, var6);
            }
         }
      }
   }

   public void a(String var1, List<String> var2, int var3, int var4, Vg var5) {
      int var6 = var3;
      ais var7 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      if (var7.itemStackPriceMode == K.a.SINGLE) {
         var3 = 1;
      }

      if (var7.itemStackPriceMode == K.a.KEYBIND && !var7.showItemStackPrice.matches()) {
         var3 = 1;
      }

      C.a var8 = ais.bhx.aGk().get(var1);
      String var9 = var1;
      if (var1.contains(":")) {
         var9 = var1.split(":")[0];
      }

      if (asz.isReforged(var1)) {
         if (var9.contains(" ")) {
            var9 = var9.substring(var9.indexOf(" ") + 1);
         } else if (var9.contains("_")) {
            var9 = var9.substring(var9.indexOf("_") + 1);
         }
      }

      C.a var10 = ais.bhx.aGk().get(var9);
      int var11 = var2.size();
      if (var8 != null) {
         if (var10 == null) {
            var10 = var8;
         }

         if (!var8.bazaar) {
            if (var7.showCurrentLowestBin.isTrue() && var8.currentLowestBin > 0.0) {
               var2.add(this.F("Current Lowest BIN: ", C.format(var3 * var8.currentLowestBin)));
            }

            if (var7.showLowestBinAvg.isTrue() && var8.lowestBinAverage > 0.0) {
               var2.add(this.F("Lowest BIN Average: ", C.format(var3 * var8.lowestBinAverage)));
            }

            if (var7.showAhAvg.isTrue() && var8.average > 0.0) {
               var2.add(this.F("AH Average: ", C.format(var3 * var8.average)));
            }

            if (var7.showCleanLowestBin.isTrue() && var10.cleanLowestBin > 0.0) {
               var2.add(this.F("Clean Lowest BIN Average: ", C.format(var3 * var10.cleanLowestBin)));
            }

            if (var7.showAhCleanAvg.isTrue() && var10.cleanAverage > 0.0) {
               var2.add(this.F("AH Clean Average: ", C.format(var3 * var10.cleanAverage)));
            }

            if (var7.showAhSalesPerDay.isTrue() && var8.salesPerDay > 0) {
               var2.add(this.F("AH Sales: ", C.format(var8.salesPerDay)));
            }

            if (var7.showCleanAhSalesPerDay.isTrue() && var10.cleanSalesPerDay > 0) {
               var2.add(this.F("Clean AH Sales: ", C.format(var10.cleanSalesPerDay)));
            }

            if (var7.showEstimatedPrice.isTrue() && var10.estimatedPrice > 0.0) {
               var2.add(this.F("Estimated Price: ", C.format(var10.estimatedPrice)));
            }
         } else {
            if (var7.showBazaarInstaSell.isTrue() && var8.lowestBin > 0.0) {
               var2.add(this.F("Bazaar Insta-Sell: ", C.format(var3 * var8.lowestBin)));
            }

            if (var7.showBazaarInstaBuy.isTrue() && var8.average > 0.0) {
               var2.add(this.F("Bazaar Insta-Buy: ", C.format(var3 * var8.average)));
            }
         }
      }

      if (var7.showNetworthValue.isTrue()) {
         Double var12;
         if (this.boX.containsKey(var5)) {
            var12 = this.boX.get(var5);
         } else {
            aRh var13 = ais.bgX.a(var5.aaN(), boW);
            if (var13 == null) {
               this.boX.put(var5, null);
               var12 = null;
            } else {
               this.boX.put(var5, var13.ceJ);
               var12 = var13.ceJ;
            }
         }

         if (var12 != null && var12 > 0.0) {
            var2.add(this.F("Networth Value: ", C.format(var12 * var3)));
         }
      }

      aoS var19 = ais.bhx.aGj().get(var1);
      if (var19 != null) {
         if (var4 != -1 && var7.showDungeonizationPrice.isTrue() && var19.aSi() != null) {
            String var20 = "Dungenization Price: ";
            Map var14 = var19.aSi().aSo();
            boolean var15 = false;

            for (Entry var17 : var14.entrySet()) {
               if (((List)var17.getValue()).size() > var4 && (Integer)((List)var17.getValue()).get(var4) != 0) {
                  String var18 = WY.GOLD.toString() + WY.BOLD + ((List)var17.getValue()).get(var4);
                  var18 = var18 + WY.LIGHT_PURPLE.toString() + WY.BOLD + " " + ((String)var17.getKey()).replace("_", " ");
                  if (!var15) {
                     var2.add(WY.YELLOW.toString() + WY.BOLD + var20);
                  }

                  var2.add(WY.GRAY + " - " + var18);
                  var15 = true;
               }
            }
         }

         if (var7.showNpcSell.isTrue() && var19.aSj() > 0.0F) {
            var2.add(WY.YELLOW + "" + WY.BOLD + "NPC Sell Price: " + WY.GOLD + WY.BOLD + C.format(var3 * var19.aSj()));
         }
      }

      if (var2.size() > var11 && var7.itemStackPriceMode == K.a.KEYBIND && var6 > 1) {
         var2.add(var11, var7.showItemStackPrice.matches() ? "" : "§7[" + var7.showItemStackPrice.getName() + " show x" + var6 + "]");
      }
   }

   public Map<Integer, Pair<aCN, Integer>> n(String var1, boolean var2) {
      if (this.bpc == null) {
         return null;
      } else {
         String var3 = WY.getTextWithoutFormattingCodes(var1);
         if (!boP.matcher(var3).matches()) {
            return null;
         } else {
            var3 = WY.stripColorCodesIncludingInvalid(var1);
            HashMap var4 = new HashMap();

            for (Pair var6 : this.bpc) {
               Matcher var7 = ((Pattern)var6.getA()).matcher(var3);

               while (var7.find()) {
                  int var8 = var7.start("enchantName");
                  int var9 = var7.end();
                  if (var2) {
                     var8 += WY.countColorCodesUntilUnformattedCursor(var1, var8) * 2;
                     var9 += WY.countColorCodesUntilUnformattedCursor(var1, var9) * 2;
                  }

                  ((aCN)var6.getB()).awq();
                  var4.put(var8, new Pair<>(var6.getB(), var9));
               }
            }

            return var4;
         }
      }
   }

   public String F(String var1, String var2) {
      return WY.YELLOW + "" + WY.BOLD + var1 + WY.GOLD + WY.BOLD + var2;
   }

   public void Z(List<String> var1) {
      if (this.aHg()) {
         List var2 = this.aa(var1);
         if (!var2.isEmpty()) {
            VN var3 = db.minecraft.Vp().adw();
            VN var4 = db.minecraft.Vp().adw();
            VN var5 = db.minecraft.Vp().adw();

            for (String var7 : var2) {
               String[] var8 = var7.split(" ");
               StringBuilder var9 = new StringBuilder();

               for (int var10 = 0; var10 < var8.length - 1; var10++) {
                  var9.append(var8[var10]).append(" ");
               }

               if (var9.toString().contains(" ")) {
                  var9.deleteCharAt(var9.lastIndexOf(" "));
               }

               if (var8.length > 1) {
                  var4.o(var9.toString().replace(' ', '_').toLowerCase(Locale.ROOT), bZ.mF(var8[var8.length - 1]));
               }
            }

            var3.a("enchantments", var4);
            var5.a("ExtraAttributes", var3);
            Vg var11 = db.getInstance().fr().is1_14AndUp() ? db.minecraft.UW().a(UX.PLAYER_HEAD, 1, 3) : db.minecraft.UW().a(Vl.SKULL, 1, 3);
            var11.e(var5);
            ais.bhm.a(var11, var1);
         }
      }
   }

   private List<String> aa(List<String> var1) {
      ArrayList var2 = new ArrayList();

      for (int var3 = 0; var3 < var1.size(); var3++) {
         String var4 = (String)var1.get(var3);
         String var5 = var4.replace("§r", "");
         if (boN.matcher(var5).matches()) {
            String var6 = WY.getTextWithoutFormattingCodes(var4);
            int var7 = var6.indexOf(44);
            if (!var2.isEmpty() || !var6.endsWith(".")) {
               if (var7 >= 0 && var6.length() > var7 + 2) {
                  do {
                     var2.add(var6.substring(0, var7));
                     var6 = var6.substring(var7 + 2);
                     var7 = var6.indexOf(44);
                  } while (var7 != -1);

                  var2.add(var6);
               } else {
                  var2.add(var6);
               }
            }
         }
      }

      return var2;
   }

   public void a(List<String> var1, int var2, VN var3) {
      String var4 = var3.getString("power_ability_scroll");
      if (var4 != null) {
         app var5 = null;

         for (app var9 : app.values()) {
            if (var4.startsWith(var9.name())) {
               var5 = var9;
               break;
            }
         }

         if (var5 != null) {
            var1.add(var2++, WY.LIGHT_PURPLE + "Power Scroll: " + var5.getColor() + var5.getCharacter() + " " + var5.getName());
            var1.add(var2++, WY.GRAY + "- " + boS.get(var5));
         }
      }
   }

   public void a(List<String> var1, Vg var2, VN var3) {
      HashMap var4 = new HashMap();

      for (String var6 : var3.ady()) {
         for (apq var10 : apq.values()) {
            if (var6.startsWith(var10.name()) && var6.endsWith("_gem")) {
               try {
                  apo var11 = apo.valueOf(var3.getString(var6.substring(0, var6.length() - 4)));
                  app var12 = app.valueOf(var3.getString(var6));
                  this.a(var2, var4, var11, var12);
               } catch (IllegalArgumentException var14) {
               }
            }
         }

         for (app var21 : app.values()) {
            if (var6.startsWith(var21.name())) {
               try {
                  apo var22 = apo.valueOf(var3.getString(var6));
                  app var23 = app.valueOf(var6.split("_")[0]);
                  this.a(var2, var4, var22, var23);
               } catch (IllegalArgumentException var13) {
               }
            }
         }
      }

      if (!var4.isEmpty()) {
         var1.add(WY.DARK_AQUA + "Gemstones:");

         for (Entry var16 : var4.entrySet()) {
            double var18 = (Double)((Pair)var16.getValue()).getB();
            var1.add(
               WY.GRAY + "- " + (String)var16.getKey() + ": " + (var18 == -1.0 ? "N/A" : bv.af(var18)) + ((app)((Pair)var16.getValue()).getA()).getCharacter()
            );
         }
      }
   }

   private void a(Vg var1, Map<String, Pair<app, Double>> var2, apo var3, app var4) {
      asF var5 = asF.fromItem(var1);
      double var6 = app.getGemstoneStats(var4, var3, var5);
      if (var6 > 0.0 && asp.ae(var1)) {
         var6 /= 2.0;
      }

      String var8 = var4.getColor() + var3.getName() + " " + var4.getName();
      Pair var9 = (Pair)var2.get(var8);
      if (var9 == null) {
         var2.put(var8, Pair.of(var4, var6));
      } else {
         var2.put(var8, Pair.of(var4, (Double)var9.getB() + var6));
      }
   }

   private boolean fi(boolean var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return !var1 && var2.enableTerminalSolver.isTrue() && var2.terminalSolverHideTooltip.isTrue() && var2.aCK().aUK();
   }

   private boolean aHg() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.useCustomEnchantColors.isTrue() || var1.hideGreyEnchants.isTrue() || var1.organizeEnchantments.isTrue() || var1.replaceRomanNumerals.isTrue();
   }

   public static enum a {
      SINGLE,
      KEYBIND,
      STACK;
   }
}
