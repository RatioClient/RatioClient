package net.badlion.a;
import mc.*;

import java.util.ArrayDeque;
import java.util.Deque;
import java.util.List;
import java.util.Optional;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.clientcommon.util.Pair;
import org.jetbrains.annotations.NotNull;

public class ash extends aiP {
   private static final float[] bWe = new float[]{
      0.0F,
      50.0F,
      175.0F,
      375.0F,
      675.0F,
      1175.0F,
      1925.0F,
      2925.0F,
      4425.0F,
      6425.0F,
      9925.0F,
      14925.0F,
      22425.0F,
      32425.0F,
      47425.0F,
      67425.0F,
      97425.0F,
      147425.0F,
      222425.0F,
      322425.0F,
      522425.0F,
      822425.0F,
      1222425.0F,
      1722425.0F,
      2322425.0F,
      3022425.0F,
      3822425.0F,
      4722425.0F,
      5722425.0F,
      6822425.0F,
      8022425.0F,
      9322425.0F,
      1.0722425E7F,
      1.2222425E7F,
      1.3822425E7F,
      1.5522425E7F,
      1.7322424E7F,
      1.9222424E7F,
      2.1222424E7F,
      2.3322424E7F,
      2.5522424E7F,
      2.7822424E7F,
      3.0222424E7F,
      3.2722424E7F,
      3.5322424E7F,
      3.8072424E7F,
      4.0972424E7F,
      4.4072424E7F,
      4.7472424E7F,
      5.1172424E7F,
      5.5172424E7F,
      5.9472424E7F,
      6.4072424E7F,
      6.8972424E7F,
      7.4172424E7F,
      7.9672424E7F,
      8.5472424E7F,
      9.1572424E7F,
      9.7972424E7F,
      1.04672424E8F,
      1.11672424E8F
   };
   private static final Pattern bWf = Pattern.compile(" (?<skill>[\\w ]+) (?<level>\\d+): (?<percent>\\d+(?:.\\d+)?%|MAX)");
   private static final Pattern bWg = Pattern.compile(" (?<skill>[\\w ]+) (?<level>\\d+): (?<exp>[\\d,]+)/[\\d.,]+[kMBT]?");
   private static final Pattern bWh = Pattern.compile(".* (?<initialExp>(§e([0-9.,]+))§6/§e([0-9.,]+)([kMBT])?)");
   private static final Pattern bWi = Pattern.compile(".* (?<initialExp>(§6([0-9.,]+))) XP");
   private static final Pattern bWj = Pattern.compile("\\s*SKILL LEVEL UP (?<skill>\\w+) [^➜]+➜(?<level>.+)");
   private static final Pattern bWk = Pattern.compile("\\s*SKILL LEVEL UP (?<skill>\\w+) [I1]]");
   private ash.b bWl = null;
   private double bWm = 0.0;
   private int bWn = 0;
   private long bWo = 0L;
   @aiG
   private final ajZ.a bWp = new ajZ.a().aHW().a(ake.CONTAINS, "SKILL LEVEL UP").a((var0, var1) -> {
      String var2 = WY.getTextWithoutFormattingCodes(var0.bqz);
      Matcher var3 = bWj.matcher(var2);
      Matcher var4 = bWk.matcher(var2);
      if (var3.matches() || var4.matches()) {
         String var5 = var3.matches() ? var3.group("skill") : var4.group("skill");
         String var6 = var3.matches() ? var3.group("level") : "1";
         ajX var7 = ajX.getFromString(var5);
         if (var7 != null) {
            int var8;
            try {
               var8 = Integer.parseInt(var6);
            } catch (NumberFormatException var10) {
               var8 = net.badlion.clientcommon.util.bZ.mF(var6);
            }

            if (var8 != -1) {
               ais.bhf.g(var7).a(gM(var8), gM(var8 + 1) - 0.1, ash.c.CHAT_LEVELUP);
            }
         }
      }
   });

   @aiG
   private void e(fT var1) {
      if (asw.getProfileName() != null) {
         Wr var2 = db.minecraft.US();
         if (var2 != null && var2.afN() && var2.afP().ZQ().equals("Your Skills")) {
            Vg var3 = var2.afP().cJ(19);
            Vg var4 = var2.afP().cJ(20);
            Vg var5 = var2.afP().cJ(21);
            Vg var6 = var2.afP().cJ(22);
            Vg var7 = var2.afP().cJ(23);
            Vg var8 = var2.afP().cJ(24);
            Vg var9 = var2.afP().cJ(25);
            Vg var10 = var2.afP().cJ(29);
            Vg var11 = var2.afP().cJ(30);
            Vg var12 = var2.afP().cJ(31);
            Vg var13 = var2.afP().cJ(32);
            this.g(ajX.TAMING).a(this.ab(var12), ash.c.SKILLS_GUI);
            this.g(ajX.FARMING).a(this.ab(var4), ash.c.SKILLS_GUI);
            this.g(ajX.MINING).a(this.ab(var6), ash.c.SKILLS_GUI);
            this.g(ajX.COMBAT).a(this.ab(var3), ash.c.SKILLS_GUI);
            this.g(ajX.FORAGING).a(this.ab(var7), ash.c.SKILLS_GUI);
            this.g(ajX.FISHING).a(this.ab(var5), ash.c.SKILLS_GUI);
            this.g(ajX.ENCHANTING).a(this.ab(var8), ash.c.SKILLS_GUI);
            this.g(ajX.ALCHEMY).a(this.ab(var9), ash.c.SKILLS_GUI);
            this.g(ajX.RUNECRAFTING).a(this.ab(var11), ash.c.SKILLS_GUI);
            this.g(ajX.CARPENTRY).a(this.ab(var10), ash.c.SKILLS_GUI);
            this.g(ajX.SOCIAL).a(this.ab(var13), ash.c.SKILLS_GUI);
         }

         ais.bhA.iA("Skills").ifPresent(var1x -> {
            for (String var3x : var1x.aSK()) {
               Matcher var4x = bWf.matcher(var3x);
               if (var4x.matches()) {
                  String var5x = var4x.group("skill");
                  String var6x = var4x.group("level");
                  String var7x = var4x.group("percent");
                  ajX var8x = ajX.getFromString(var5x);
                  if (var8x == null) {
                     continue;
                  }

                  try {
                     int var9x = Integer.parseInt(var6x);
                     if ("MAX".equals(var7x)) {
                        double var10x = gM(var9x);
                        this.g(var8x).a(var10x, Double.POSITIVE_INFINITY, ash.c.TABLIST);
                     } else {
                        double var24 = Double.parseDouble(var7x.replace("%", "")) / 100.0;
                        double var12x = gM(var9x);
                        double var14x = gM(var9x + 1) - gM(var9x);
                        this.g(var8x).a(var12x + var14x * (var24 - 5.0E-4), var12x + var14x * (var24 + 5.0E-4), ash.c.TABLIST);
                     }
                  } catch (NumberFormatException var16x) {
                  }
               }

               var4x = bWg.matcher(var3x);
               if (var4x.matches()) {
                  String var19x = var4x.group("skill");
                  String var20x = var4x.group("level");
                  String var21x = var4x.group("exp");
                  ajX var22x = ajX.getFromString(var19x);
                  if (var22x != null) {
                     try {
                        int var23 = Integer.parseInt(var20x);
                        double var25 = Double.parseDouble(var21x.replace(",", ""));
                        double var26 = gM(var23);
                        this.g(var22x).a(var25 + var26, var25 + var26 + 1.0, ash.c.TABLIST);
                     } catch (NumberFormatException var17x) {
                     }
                  }
               }
            }
         });
         if (db.minecraft != null && db.minecraft.UP() != null) {
            List var14 = db.minecraft.UP().YF().getContents();
            double var15 = 0.0;
            int var16 = 0;

            for (int var17 = 0; var17 < 9; var17++) {
               Vg var19 = (Vg)var14.get(var17);
               if (!var19.isEmpty()) {
                  Optional var20 = var19.aaO();
                  if (var20.isPresent()) {
                     VN var21 = (VN)var20.get();
                     if (var21.ej("champion_combat_xp")) {
                        double var22 = var21.getDouble("champion_combat_xp");
                        var15 += var22;
                        var16++;
                     }
                  }
               }
            }

            if (var16 != this.bWn) {
               this.bWn = var16;
            } else if (var15 > this.bWm) {
               double var18 = var15 - this.bWm;
               this.bWo = System.currentTimeMillis();
               this.g(ajX.COMBAT).b(var18, ash.c.CHAMPION);
            }

            this.bWm = var15;
         }
      }
   }

   public void a(aiC.a var1) {
      this.g(ajX.TAMING).a(var1.tamingExp, ash.c.API);
      this.g(ajX.FARMING).a(var1.farmingExp, ash.c.API);
      this.g(ajX.MINING).a(var1.miningExp, ash.c.API);
      this.g(ajX.COMBAT).a(var1.combatExp, ash.c.API);
      this.g(ajX.FORAGING).a(var1.foragingExp, ash.c.API);
      this.g(ajX.FISHING).a(var1.fishingExp, ash.c.API);
      this.g(ajX.ENCHANTING).a(var1.enchantingExp, ash.c.API);
      this.g(ajX.ALCHEMY).a(var1.alchemyExp, ash.c.API);
      this.g(ajX.RUNECRAFTING).a(var1.runeCraftingExp, ash.c.API);
      this.g(ajX.CARPENTRY).a(var1.carpentryExp, ash.c.API);
   }

   public ash.a g(ajX var1) {
      return ais.bhq.aFe().aFf().aRC().computeIfAbsent(var1, var0 -> new ash.a(var0, null));
   }

   private double ab(@NotNull Vg var1) {
      double var2 = 0.0;
      if (!var1.isEmpty() && var1.aaN() != null) {
         String[] var4 = WY.getTextWithoutFormattingCodes(var1.getDisplayName()).split(" ");
         if (var4.length < 2) {
            return var2;
         } else {
            int var5;
            try {
               var5 = Integer.parseInt(var4[1]);
            } catch (NumberFormatException var11) {
               var5 = net.badlion.clientcommon.util.bZ.mF(var4[1]);
               if (var5 == -1) {
                  return var2;
               }
            }

            var2 += gM(var5);
            boolean var6 = db.getInstance().fr().is1_14AndUp();

            for (int var7 = 0; var7 <= 5; var7++) {
               String var8 = var1.aaN().en("display").n("Lore", 8).cZ(var7);
               if (var6) {
                  var8 = db.jd.dW(var8).ajo().replace("§r", "");
               }

               if (var8.isEmpty()) {
                  String var9 = var1.aaN().en("display").n("Lore", 8).cZ(var7 + 2);
                  if (var6) {
                     var9 = db.jd.dW(var9).ajq().replace("§r", "");
                  }

                  Matcher var10 = bWh.matcher(var9);
                  if (!var10.matches()) {
                     var10 = bWi.matcher(var9);
                  }

                  if (var10.matches()) {
                     var2 += Double.parseDouble(WY.getTextWithoutFormattingCodes(var10.group("initialExp")).split("/")[0].replaceAll(",", ""));
                  }
                  break;
               }
            }

            return var2;
         }
      } else {
         return var2;
      }
   }

   public static float gM(int var0) {
      if (var0 < 1) {
         return 0.0F;
      } else {
         int var1 = bWe.length - 1;
         if (var0 > var1) {
            var0 = var1;
         }

         return bWe[var0];
      }
   }

   public static int an(double var0) {
      int var2 = bWe.length - 1;

      for (int var3 = 1; var3 <= var2; var3++) {
         float var4 = gM(var3);
         if (var0 < var4) {
            return var3 - 1;
         }
      }

      return var2;
   }

   public static int ao(double var0) {
      int var2 = bWe.length;

      for (int var3 = 1; var3 <= var2; var3++) {
         float var4 = gM(var3);
         float var5 = gM(var3 + 1);
         if (XG.F(var0, var5 - var4, 1.0)) {
            return var3 - 1;
         }
      }

      return var2 - 1;
   }

   public Optional<ash.b> bat() {
      return Optional.ofNullable(this.bWl);
   }

   @aBN
   public static class a {
      private final ajX type;
      private double minXp;
      private double maxXp;
      private double estimatedXp;
      private boolean dataKnown;
      private transient Deque<Pair<Long, Double>> expGainedPast5Minute = new ArrayDeque<>();
      private transient double expGainedPastMinuteTotal = 0.0;
      private transient boolean loadedYet = false;

      private a(ajX var1) {
         this.type = var1;
         this.minXp = 0.0;
         this.maxXp = Double.POSITIVE_INFINITY;
         this.estimatedXp = 0.0;
         this.dataKnown = false;
      }

      public ajX bau() {
         return this.type;
      }

      public int getLevel() {
         return Math.min(this.bau().getMaxLevelCap(), ash.an(this.bax()));
      }

      public double bav() {
         return this.minXp;
      }

      public double baw() {
         return this.maxXp;
      }

      public double bax() {
         return this.estimatedXp;
      }

      public boolean isKnown() {
         return this.dataKnown;
      }

      public void a(double var1, ash.c var3) {
         this.a(var1, var1, var3);
      }

      public void a(double var1, double var3, ash.c var5) {
         double var6 = this.minXp;
         double var8 = this.maxXp;
         if (!this.loadedYet) {
            boolean var10 = ash.an(var1) == ash.an(var3);
            if (var10) {
               this.loadedYet = true;
            }
         }

         this.minXp = Math.max(this.minXp, var1);
         this.minXp = Math.min(this.minXp, var3);
         double var14 = 0.0;
         double var12 = this.estimatedXp;
         this.estimatedXp = Math.max(this.estimatedXp, this.minXp);
         if (this.isKnown() && this.estimatedXp > var12 && var5 != ash.c.API && this.loadedYet) {
            this.maxXp = this.maxXp + (this.estimatedXp - var12);
            this.maxXp = Math.min(this.maxXp, ash.gM(ash.an(this.minXp) + 1) - 0.1);
            var14 = this.estimatedXp - var12;
         }

         this.maxXp = Math.min(this.maxXp, var3);
         this.maxXp = Math.max(this.maxXp, this.minXp);
         if (this.minXp != var6 || this.maxXp != var8) {
            this.dataKnown = this.dataKnown || ash.an(var1) == ash.an(var3);
            this.ap(var14);
            db.getInstance().getActiveModProfile().passEvent(new fO(this, var14));
         }
      }

      public void b(double var1, ash.c var3) {
         if (var3 == ash.c.ACTIONBAR || var3 == ash.c.CHAMPION) {
            ais.bhf.bWl = new ash.b(this.type, var1, System.currentTimeMillis());
         }

         if (var3 != ash.c.ACTIONBAR || this.bau() != ajX.COMBAT || System.currentTimeMillis() - ais.bhf.bWo >= 500L) {
            double var4 = this.estimatedXp;
            this.estimatedXp += var1;
            this.maxXp += var1;
            int var6 = this.getLevel();
            if (var6 < this.bau().getDefaultLevelCap()) {
               this.maxXp = Math.min(this.maxXp, (double)ash.gM(var6 + 1));
            }

            this.estimatedXp = XG.E(this.estimatedXp, this.minXp, this.maxXp);
            double var7 = this.estimatedXp - var4;
            this.ap(var7);
            db.getInstance().getActiveModProfile().passEvent(new fO(this, var7));
         }
      }

      public double bay() {
         int var1 = this.getLevel();
         return this.bax() - ash.gM(var1);
      }

      public double baz() {
         int var1 = this.getLevel();
         return ash.gM(var1 + 1) - ash.gM(var1);
      }

      public double baA() {
         this.baB();
         if (this.expGainedPast5Minute.isEmpty()) {
            return 0.0;
         } else {
            int var1 = (int)((System.currentTimeMillis() - this.expGainedPast5Minute.getLast().getA()) / 1000L);
            if (var1 > 290) {
               var1 = 300;
            } else if (var1 > 280) {
               var1 += var1 - 280;
            }

            return Math.max(0.0, this.expGainedPastMinuteTotal / var1);
         }
      }

      private void baB() {
         if (this.expGainedPast5Minute == null) {
            this.expGainedPast5Minute = new ArrayDeque<>();
         }

         long var1 = System.currentTimeMillis();
         boolean var3 = true;

         while (!this.expGainedPast5Minute.isEmpty() && var3) {
            long var4 = this.expGainedPast5Minute.getLast().getA();
            if (var1 - var4 > 300000L) {
               this.expGainedPastMinuteTotal = this.expGainedPastMinuteTotal - this.expGainedPast5Minute.removeLast().getB();
            } else {
               var3 = false;
            }
         }
      }

      private void ap(double var1) {
         this.baB();
         long var3 = System.currentTimeMillis();
         this.expGainedPast5Minute.addFirst(Pair.of(var3, var1));
         this.expGainedPastMinuteTotal += var1;
      }
   }

   public static class b {
      private final ajX type;
      private double amount;
      private final long timestamp;

      public b(ajX var1, double var2, long var4) {
         this.type = var1;
         this.amount = var2;
         this.timestamp = var4;
      }

      public ajX bau() {
         return this.type;
      }

      public double baC() {
         return this.amount;
      }

      public long getTimestamp() {
         return this.timestamp;
      }
   }

   public static enum c {
      SKILLS_GUI,
      TABLIST,
      CHAT_LEVELUP,
      ACTIONBAR,
      CHAMPION,
      TAMING,
      API;
   }
}
