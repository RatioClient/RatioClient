package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Map;
import java.util.Objects;
import java.util.Optional;
import java.util.Set;
import java.util.UUID;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import java.util.stream.Collectors;
import net.badlion.clientcommon.event.Event;

public class anK extends aiP {
   public static final aIR.v bBQ = new aIR.v();
   public static final Pattern bBR = Pattern.compile("§7Pet Exp Boost: §a\\+(?<expBonus>[0-9]*)%");
   public static final int[][] bBS = new int[][]{
      {100, 175, 275, 440, 660},
      {110, 190, 300, 490, 730},
      {120, 210, 330, 540, 800},
      {130, 230, 360, 600, 880},
      {145, 250, 400, 660, 960},
      {160, 275, 440, 730, 1050},
      {175, 300, 490, 800, 1150},
      {190, 330, 540, 880, 1260},
      {210, 360, 600, 960, 1380},
      {230, 400, 660, 1050, 1510},
      {250, 440, 730, 1150, 1650},
      {275, 490, 800, 1260, 1800},
      {300, 540, 880, 1380, 1960},
      {330, 600, 960, 1510, 2130},
      {360, 660, 1050, 1650, 2310},
      {400, 730, 1150, 1800, 2500},
      {440, 800, 1260, 1960, 2700},
      {490, 880, 1380, 2130, 2920},
      {540, 960, 1510, 2310, 3160},
      {600, 1050, 1650, 2500, 3420},
      {660, 1150, 1800, 2700, 3700},
      {730, 1260, 1960, 2920, 4000},
      {800, 1380, 2130, 3160, 4350},
      {880, 1510, 2310, 3420, 4750},
      {960, 1650, 2500, 3700, 5200},
      {1050, 1800, 2700, 4000, 5700},
      {1150, 1960, 2920, 4350, 6300},
      {1260, 2130, 3160, 4750, 7000},
      {1380, 2310, 3420, 5200, 7800},
      {1510, 2500, 3700, 5700, 8700},
      {1650, 2700, 4000, 6300, 9700},
      {1800, 2920, 4350, 7000, 10800},
      {1960, 3160, 4750, 7800, 12000},
      {2130, 3420, 5200, 8700, 13300},
      {2310, 3700, 5700, 9700, 14700},
      {2500, 4000, 6300, 10800, 16200},
      {2700, 4350, 7000, 12000, 17800},
      {2920, 4750, 7800, 13300, 19500},
      {3160, 5200, 8700, 14700, 21300},
      {3420, 5700, 9700, 16200, 23200},
      {3700, 6300, 10800, 17800, 25200},
      {4000, 7000, 12000, 19500, 27400},
      {4350, 7800, 13300, 21300, 29800},
      {4750, 8700, 14700, 23200, 32400},
      {5200, 9700, 16200, 25200, 35200},
      {5700, 10800, 17800, 27400, 38200},
      {6300, 12000, 19500, 29800, 41400},
      {7000, 13300, 21300, 32400, 44800},
      {7800, 14700, 23200, 35200, 48400},
      {8700, 16200, 25200, 38200, 52200},
      {9700, 17800, 27400, 41400, 56200},
      {10800, 19500, 29800, 44800, 60400},
      {12000, 21300, 32400, 48400, 64800},
      {13300, 23200, 35200, 52200, 69400},
      {14700, 25200, 38200, 56200, 74200},
      {16200, 27400, 41400, 60400, 79200},
      {17800, 29800, 44800, 64800, 84700},
      {19500, 32400, 48400, 69400, 90700},
      {21300, 35200, 52200, 74200, 97200},
      {23200, 38200, 56200, 79200, 104200},
      {25200, 41400, 60400, 84700, 111700},
      {27400, 44800, 64800, 90700, 119700},
      {29800, 48400, 69400, 97200, 128200},
      {32400, 52200, 74200, 104200, 137200},
      {35200, 56200, 79200, 111700, 146700},
      {38200, 60400, 84700, 119700, 156700},
      {41400, 64800, 90700, 128200, 167700},
      {44800, 69400, 97200, 137200, 179700},
      {48400, 74200, 104200, 146700, 192700},
      {52200, 79200, 111700, 156700, 206700},
      {56200, 84700, 119700, 167700, 221700},
      {60400, 90700, 128200, 179700, 237700},
      {64800, 97200, 137200, 192700, 254700},
      {69400, 104200, 146700, 206700, 272700},
      {74200, 111700, 156700, 221700, 291700},
      {79200, 119700, 167700, 237700, 311700},
      {84700, 128200, 179700, 254700, 333700},
      {90700, 137200, 192700, 272700, 357700},
      {97200, 146700, 206700, 291700, 383700},
      {104200, 156700, 221700, 311700, 411700},
      {111700, 167700, 237700, 333700, 441700},
      {119700, 179700, 254700, 357700, 476700},
      {128200, 192700, 272700, 383700, 516700},
      {137200, 206700, 291700, 411700, 561700},
      {146700, 221700, 311700, 441700, 611700},
      {156700, 237700, 333700, 476700, 666700},
      {167700, 254700, 357700, 516700, 726700},
      {179700, 272700, 383700, 561700, 791700},
      {192700, 291700, 411700, 611700, 861700},
      {206700, 311700, 441700, 666700, 936700},
      {221700, 333700, 476700, 726700, 1016700},
      {237700, 357700, 516700, 791700, 1101700},
      {254700, 383700, 561700, 861700, 1191700},
      {272700, 411700, 611700, 936700, 1286700},
      {291700, 441700, 666700, 1016700, 1386700},
      {311700, 476700, 726700, 1101700, 1496700},
      {333700, 516700, 791700, 1191700, 1616700},
      {357700, 561700, 861700, 1286700, 1746700},
      {383700, 611700, 936700, 1386700, 1886700}
   };
   private static final int[][] bBT = new int[][]{{5555, 5555, 5555, 5555, 5555}, {1886700, 1886700, 1886700, 1886700, 1886700}};
   private anO bBU;
   private UUID bBV;
   private final Map<String, Set<anO>> bBW = new HashMap<>();
   private final Map<String, Float> bBX = new HashMap<>();
   private boolean bBY;
   private long bBZ;
   @aiG
   private final ajZ.a bCa = new ajZ.a()
      .b(
         Pattern.compile(
            "(?:§r)?§cAutopet §eequipped your §7\\[Lvl (?<petLevel>([0-9]*))\\] (?<petRarity>(§[0-9a-z]))(?<petName>([a-zA-z -_]*))(?:(§[0-9a-z])? ✦)?§e! §a§lVIEW RULE"
         )
      )
      .a((var1, var2) -> this.a(Integer.parseInt(var2.group("petLevel")), var2.group("petRarity"), var2.group("petName")));
   @aiG
   private final ajZ.a bCb = new ajZ.a().aHW().a(ake.STARTS_WITH, "You despawned your").a(() -> ais.bhJ.aQf().isPresent()).a((var1, var2) -> this.c(null));
   @aiG
   private final ajZ.a bCc = new ajZ.a()
      .aHW()
      .a(() -> this.aQf().isPresent())
      .b(Pattern.compile("Your (?<pet>[a-zA-Z0-9]+) leveled up to level (?<newLevel>[0-9]+)!"))
      .a((var1, var2) -> {
         try {
            anO var3 = this.aQf().get();
            int var4 = Integer.parseInt(var2.group("newLevel"));
            String var5 = var2.group("pet");
            if (WY.getTextWithoutFormattingCodes(var3.fH(false)).equals(var5) && var3.aQz() == var4 - 1) {
               var3.di(a(var4, var3.aQH()));
            }
         } catch (NumberFormatException var6) {
         }
      });

   @aiK(
      aDT = 5
   )
   private void Cz() {
      if (this.aQe()) {
         this.bBW.clear();
         this.bBX.clear();
         this.bBV = db.minecraft.lT().getPlayerUUID();
         this.a(this.bBW, this.bBX);
      }
   }

   private void a(Map<String, Set<anO>> var1, Map<String, Float> var2) {
      ais.bgW
         .a(
            "petdisplay-load",
            var3 -> var3.allProfiles
               .forEach(
                  var3x -> {
                     Set var4 = new aKy(var3x.thePlayer)
                        .mN("pets_data")
                        .mN("pets")
                        .asList()
                        .stream()
                        .filter(var0 -> var0.bEn().isPresent())
                        .map(var0 -> (anK.b)db.iR.fromJson((JsonElement)var0.bEn().get(), anK.b.class))
                        .map(var0 -> {
                           try {
                              return anO.a(var0, null);
                           } catch (anH var2xxx) {
                              return null;
                           }
                        })
                        .filter(Objects::nonNull)
                        .collect(Collectors.toSet());
                     var1.put(var3x.cuteName, var4);
                     if (var3x.selected) {
                        for (anO var6 : var4) {
                           if (var6.isActive()) {
                              this.b(var6);
                           }
                        }
                     }

                     new aKy(var3x.thePlayer).mN("inventory").mN("bag_contents").mN("talisman_bag").bEn().ifPresent(var2xxx -> {
                        aIR.l var3xx = (aIR.l)db.iR.fromJson(var2xxx, aIR.l.class);
                        float var4x = b(var3xx);
                        var2.put(var3x.cuteName, 1.0F + var4x);
                     });
                  }
               )
         );
   }

   private static float b(aIR.l var0) {
      if (var0.bzC() != null && var0.bzC().ej("i")) {
         VO var1 = var0.bzC().n("i", 10);
         int var2 = 0;

         for (int var3 = var1.adA(); var2 < var3; var2++) {
            VN var4 = var1.cY(var2);
            if (var4.ej("tag") && var4.en("tag").ej("display")) {
               VO var5 = var4.en("tag").en("display").n("Lore", 8);

               for (int var6 = 0; var6 < var5.adA(); var6++) {
                  Matcher var7;
                  if ((var7 = bBR.matcher(var5.cZ(var6))).matches()) {
                     return Float.parseFloat(var7.group("expBonus")) / 100.0F;
                  }
               }
            }
         }

         return 0.0F;
      } else {
         return 0.0F;
      }
   }

   private boolean aQe() {
      return !Objects.equals(this.bBV, db.minecraft.lT().getPlayerUUID());
   }

   public static anK.a a(float var0, asF var1, int var2) {
      int var3 = var1.ordinal();
      if (var3 >= 5) {
         var3 = 4;
      }

      int var4 = 0;

      int var5;
      for (var5 = 0; var5 < var2; var5++) {
         int var6 = bv(var3, var5);
         if (var4 + var6 > var0) {
            int var7 = (int)(var0 - var4);
            if (var5 + 1 >= var2) {
               var6 = 0;
            }

            return new anK.a(var5 + 1, var7, var6);
         }

         var4 += var6;
      }

      int var8 = (int)var0 - var4;
      return new anK.a(var5, var8, 0);
   }

   public static float a(int var0, asF var1) {
      int var2 = var1.ordinal();
      if (var2 >= 5) {
         var2 = 4;
      }

      int var3 = 0;

      for (int var4 = 0; var4 + 1 < var0; var4++) {
         int var5 = bv(var2, var4);
         var3 += var5;
      }

      return var3;
   }

   private static int bv(int var0, int var1) {
      if (var1 < bBS.length) {
         return bBS[var1][var0];
      } else {
         int var2 = var1 - bBS.length;
         if (var2 > bBT.length - 1) {
            var2 = bBT.length - 1;
         }

         return bBT[var2][var0];
      }
   }

   public void b(anO var1) {
      if (System.currentTimeMillis() >= this.bBZ) {
         this.bBU = var1;
         aiP.getSkyblockAddons().aDv().aUc();
      }
   }

   public void a(int var1, String var2, String var3) {
      for (anO var5 : this.aQg()) {
         if (var5.aQz() == var1 && var5.aQy().getColorCode().toString().equals(var2) && var5.getDisplayName().equals(var3)) {
            this.c(var5);
            break;
         }
      }
   }

   @aiG
   private void b(fO var1) {
      if (var1.lH()) {
         ajX var2 = var1.lI().bau();
         if (var2 != ajX.TAMING && var2 != ajX.DUNGEONEERING && var2 != ajX.RUNECRAFTING && var2 != ajX.CARPENTRY && var2 != ajX.SOCIAL) {
            anO var3 = this.aQf().orElse(null);
            if (var3 != null) {
               float var4 = this.c(var1);
               if (!this.bBY) {
                  var3.di(var3.aQA() + var4);
               }

               if (var2 == ajX.ALCHEMY) {
                  ais.bhf.g(ajX.TAMING).b(var4 / 40.0F, ash.c.TAMING);
               } else {
                  ais.bhf.g(ajX.TAMING).b(var4 / 4.0F, ash.c.TAMING);
               }
            }
         }
      }
   }

   private float c(fO var1) {
      ajX var2 = var1.lI().bau();
      anO var3 = this.aQf().orElse(null);
      if (var3 != null && var3.aQB().d(var1.lI().bau())) {
         float var4 = 1.0F + ais.bhf.g(ajX.TAMING).getLevel() / 100.0F;
         float var5 = (float)var1.lJ() * var4;
         if (var3.aQC().equalsIgnoreCase(var2.name()) || var3.aQC().equals("All")) {
            var5 *= 1.0F + var3.aQD();
         }

         if (var2 == ajX.MINING || var2 == ajX.FISHING) {
            var5 *= 1.5F;
         }

         if (!var3.aQB().e(var2)) {
            switch (var2) {
               case ALCHEMY:
               case ENCHANTING:
                  var5 /= 12.0F;
                  break;
               default:
                  var5 /= 3.0F;
            }
         }

         var5 *= var3.aQB().aQw();
         if (ais.bhL.a(net.badlion.a.amy.c.PET_EXP_BUFF)) {
            var5 *= 1.35F;
         }

         return var5 * this.aQh();
      } else {
         return 0.0F;
      }
   }

   public Optional<anO> aQf() {
      return Optional.ofNullable(this.bBU);
   }

   public Set<anO> aQg() {
      String var1 = ais.bhA.getProfileName();
      return (Set<anO>)(var1 == null ? new HashSet<>() : this.bBW.computeIfAbsent(var1, var0 -> new HashSet<>()));
   }

   public float aQh() {
      String var1 = ais.bhA.getProfileName();
      return var1 == null ? 1.0F : this.bBX.getOrDefault(var1, 1.0F);
   }

   public void aQi() {
      this.b(this.aQg().stream().filter(anO::isActive).findFirst().orElse(null));
   }

   public void gd(int var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null && var1 != -999) {
         Va var3 = var2.Zb();
         if (var3 instanceof UZ) {
            UZ var4 = (UZ)var3;
            Vg var5 = var4.cJ(var1);
            if (!var5.isEmpty() && var5.aaN() != null) {
               Optional var6 = var5.aaO();
               if (var6.isPresent()) {
                  VN var7 = (VN)var6.get();
                  if (var7.ej("petInfo") && var7.getString("petInfo").contains("uniqueId")) {
                     String var8 = var7.getString("petInfo");
                     if (var8 != null && !var8.isEmpty()) {
                        anK.b var9 = null;

                        try {
                           var9 = (anK.b)db.iR.fromJson(var8, anK.b.class);
                        } catch (Exception var11) {
                        }

                        if (var9 != null) {
                           if (var9.active) {
                              this.b(null);
                           }
                        }
                     }
                  }
               }
            }
         }
      }
   }

   @aiK(
      aDT = 20,
      aDR = true
   )
   private void aQj() {
      anN.aQs();
   }

   @aiK(
      aDT = 20
   )
   private void aQk() {
      this.aQl();
      this.aQm();
   }

   private void aQl() {
      UP var1 = db.minecraft.UP();
      Yc var2 = db.minecraft.kA();
      if (var1 != null && var2 != null) {
         String var3 = var1.getName();

         for (UI var6 : var2.e(var1.lO() - 5.0, var1.lP() - 5.0, var1.lQ() - 5.0, var1.lO() + 5.0, var1.lP() + 5.0, var1.lQ() + 5.0)) {
            if (var6.WL() && var6.WM()) {
               String var7 = WY.getTextWithoutFormattingCodes(var6.WN());
               if (var7.contains("] " + var3 + "'s ")) {
                  String[] var8 = var7.split("'s ");
                  String var9 = var8[var8.length - 1];
                  if (this.bBU != null && WY.getTextWithoutFormattingCodes(this.bBU.fH(false)).equals(var9)) {
                     return;
                  }

                  for (anO var11 : ais.bhJ.aQg()) {
                     if (WY.getTextWithoutFormattingCodes(var11.fH(false)).equals(var9)) {
                        ais.bhJ.b(var11);
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   private void aQm() {
      this.bBY = false;
      ais.bhA.iA("Pet").ifPresent(var1 -> {
         for (String var3 : var1.aSL()) {
            String var4 = WY.getTextWithoutFormattingCodes(var3);
            if (var4.contains("No pet selected")) {
               this.b(null);
            } else if (var4.startsWith(" [Lvl ")) {
               try {
                  String[] var17 = var3.split("] ");
                  String var18 = var4.split("] ")[0].replace(" [Lvl ", "");
                  int var7 = Integer.parseInt(var18);
                  String var19 = var17[var17.length - 1];
                  String var9 = WY.getTextWithoutFormattingCodes(var19);
                  anN var10 = anN.ij(var9).orElse(null);
                  if (var10 == null) {
                     return;
                  }

                  asF var11 = asF.getRarityColorFromString(var19);
                  anO var12 = null;
                  if (this.bBU != null && this.bBU.aQB() == var10 && this.bBU.aQy() == var11) {
                     var12 = this.bBU;
                  } else {
                     for (anO var14 : ais.bhJ.aQg()) {
                        if (var14.aQB() == var10 && var14.aQz() <= var7 && var14.aQy() == var11) {
                           var12 = var14;
                        }
                     }
                  }

                  if (var12 == null) {
                     return;
                  }

                  this.b(var12);
                  if (var12.aQz() != var7) {
                     var12.di(a(var7, var12.aQH()));
                  }
               } catch (NumberFormatException var16) {
                  return;
               }
            } else if (var4.contains(" XP")) {
               String var5;
               if (var4.startsWith(" +")) {
                  var5 = var4.replace(" +", "").replace(" XP", "").replace(",", "");
               } else {
                  var5 = var4.split("/")[0].replace(",", "").trim();
               }

               if (this.bBU != null) {
                  try {
                     double var6 = Double.parseDouble(var5);
                     double var8 = a(this.bBU.aQz(), this.bBU.aQH()) + var6;
                     this.bBU.di((float)var8);
                     this.bBY = true;
                  } catch (NumberFormatException var15) {
                  }
               }
            }
         }
      });
   }

   public static anK.b T(Vg var0) {
      if (!var0.isEmpty() && var0.aaN() != null) {
         Optional var1 = var0.aaO();
         if (var1.isPresent() && ((VN)var1.get()).ej("petInfo") && ((VN)var1.get()).getString("petInfo").contains("uniqueId")) {
            String var2 = ((VN)var1.get()).getString("petInfo");
            if (var2 != null && !var2.isEmpty()) {
               anK.b var3 = null;

               try {
                  var3 = (anK.b)db.iR.fromJson(var2, anK.b.class);
               } catch (Exception var5) {
               }

               return var3;
            } else {
               return null;
            }
         } else {
            return null;
         }
      } else {
         return null;
      }
   }

   private void b(Vg var1, boolean var2) {
      anK.b var3 = T(var1);
      if (var3 != null) {
         String var4 = var3.uniqueId;
         anO var5 = null;

         for (anO var7 : ais.bhJ.aQg()) {
            if (var4.equals(var7.aQE())) {
               var5 = var7;
               break;
            }
         }

         if (var5 == null) {
            try {
               var5 = anO.a(var3, var1);
            } catch (anH var8) {
               return;
            }

            this.aQg().add(var5);
         } else {
            var5.b(var3, var1);
         }

         if (!var2 && var3.active) {
            this.b(var5);
         }

         if (var2) {
            if (var3.active) {
               this.c(null);
            } else {
               this.c(var5);
            }
         }
      }
   }

   private void c(anO var1) {
      this.a(var1, 2000L);
   }

   private void a(anO var1, long var2) {
      this.bBZ = 0L;
      this.b(var1);
      this.bBZ = System.currentTimeMillis() + var2;
   }

   @aiG
   private void c(fk var1) {
      this.b(var1);
   }

   @aiG
   private void d(fK var1) {
      this.b(var1);
   }

   private void b(Event var1) {
      Wr var2 = db.minecraft.US();
      if (var2 != null) {
         UZ var3 = var2.afP();
         if (var3 != null) {
            String var4 = WY.getTextWithoutFormattingCodes(var3.ZQ());
            if (var4.contains("Pets")) {
               if (var1 instanceof fk) {
                  fk var5 = (fk)var1;
                  Vk var6 = var5.kS();
                  if (var6 == null || var5.kR() != Yj.PICKUP) {
                     return;
                  }

                  Vg var7 = var3.cJ(var6.abs());
                  this.b(var7, true);
               } else {
                  fK var8 = (fK)var1;
                  this.b(var8.lB(), false);
               }
            }
         }
      }
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && anN.isLoaded();
   }

   public static class a {
      private final int level;
      private final int bCe;
      private final int bCf;

      public a(int var1, int var2, int var3) {
         this.level = var1;
         this.bCe = var2;
         this.bCf = var3;
      }

      public int getLevel() {
         return this.level;
      }

      public int aQn() {
         return this.bCe;
      }

      public int aQo() {
         return this.bCf;
      }

      public double aQp() {
         return (double)this.bCe / this.bCf;
      }
   }

   @aBN
   public static class b {
      public String uniqueId;
      public UUID uuid;
      public String type;
      public float exp;
      public boolean active;
      public String heldItem;
      public String skin;
      public String tier;
   }
}
