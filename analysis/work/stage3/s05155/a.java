package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.HashSet;
import java.util.LinkedList;
import java.util.Locale;
import java.util.Objects;
import java.util.Set;
import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.XX;
import net.badlion.a.Xk;
import net.badlion.a.aiG;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajX;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.apE;
import net.badlion.a.asA;
import net.badlion.a.ash;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fo;
import net.badlion.clientcommon.util.ab;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector3d;
import org.joml.Vector3i;

public class a extends aiP {
   private static final Logger LOGGER = LogManager.getLogger(a.class);
   private static final Pattern bjh = Pattern.compile(
      "\\+(?<gained>[0-9,.]+) (?<skillName>[A-Za-z]+) (?<progress>\\((?<current>[0-9.,]+)/(?<total>[0-9.,]+(k|M)?)\\))"
   );
   private static final Pattern bji = Pattern.compile("\\+(?<gained>[0-9,.]+) (?<skillName>[A-Za-z]+) (?<progress>\\((?<currentPercent>[0-9.,%]+))\\)");
   private static final Pattern bjj = Pattern.compile(".*?(-0*[1-9]\\d{0,2}).*");
   private static final Pattern bjk = Pattern.compile(".*?(-0*[1-9]\\d{0,2} Mana \\(Soulcry\\)).*");
   private static final Vector3i[] bjl = new Vector3i[]{
      new Vector3i(-7, 26, -2),
      new Vector3i(-15, 26, 31),
      new Vector3i(-17, 26, 19),
      new Vector3i(47, 25, 33),
      new Vector3i(36, 26, 45),
      new Vector3i(48, 27, 45),
      new Vector3i(45, 27, -13),
      new Vector3i(-38, 26, 21),
      new Vector3i(42, 26, 27),
      new Vector3i(29, 27, -7),
      new Vector3i(22, 26, -15),
      new Vector3i(-7, 27, -26),
      new Vector3i(-2, 26, -6),
      new Vector3i(43, 27, -21),
      new Vector3i(10, 26, -11),
      new Vector3i(17, 26, 49),
      new Vector3i(19, 26, -17),
      new Vector3i(-35, 27, 35),
      new Vector3i(25, 27, 5),
      new Vector3i(-37, 24, 46),
      new Vector3i(-24, 26, 49),
      new Vector3i(-7, 26, 48),
      new Vector3i(-14, 27, -24),
      new Vector3i(-18, 27, 44),
      new Vector3i(-1, 26, -23),
      new Vector3i(41, 25, -37),
      new Vector3i(19, 26, -38),
      new Vector3i(-7, 27, 27),
      new Vector3i(42, 26, 19),
      new Vector3i(42, 26, 19),
      new Vector3i(-33, 27, 31),
      new Vector3i(6, 27, 25),
      new Vector3i(-2, 26, -17),
      new Vector3i(-15, 27, 5),
      new Vector3i(-20, 27, -12),
      new Vector3i(-25, 26, 30),
      new Vector3i(28, 27, -35),
      new Vector3i(-19, 27, -22),
      new Vector3i(4, 26, -15),
      new Vector3i(36, 26, 17)
   };
   private transient Vector3i bjm = null;
   private ais skyblockAddons;
   private final Set<Vector3i> bjn = new HashSet<>();
   private final Set<Vector3d> bjo = new HashSet<>();
   private Vector3d bjp = null;
   private double bjq = 0.0;
   private int bjr = 0;
   private transient long bjs;
   private transient int bjt;
   @aiG
   public final ajZ.a bju = new ajZ.a().aHX().aHU().aHW().a(ake.STARTS_WITH, "You found").a(() -> {
      ais var0 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var0.minesOfDivanMetalDetectorHelper.isTrue();
   }).a((var0, var1) -> ais.bht.aEg());
   @aiG
   public final ajZ.a bjv = new ajZ.a().aHX().aHU().aHY().a((var0, var1) -> {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      String var3 = var0.qE.ajo();
      String var4 = ais.bht.gz(var3);
      if (asw.isInDungeon()) {
         ais.bhD.hy(var4);
         if (var2.showDungeonSecretDisplay.isTrue()) {
            var4 = ais.bhD.hx(var4);
         }
      }

      ais.bhh.jW(var4);
      return ab.mp(var4);
   });

   @aiG
   public void a(fo var1) {
      if (var1.kw().lb()) {
         ais.bht.aEg();
      }
   }

   private String gz(String var1) {
      this.skyblockAddons = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (this.bjt > 0) {
         this.bjt--;
      }

      String[] var2 = var1.split(" {2,}");
      LinkedList var3 = new LinkedList();
      ais.bhe.ff(true);
      ais.bhe.fl(-1);
      String var4 = WY.getTextWithoutFormattingCodes(var1);
      if (var1.contains("❤") && !var1.contains("❈") && !bjj.matcher(var4).matches()) {
         ais.bhe.fk(this.bjr);
      }

      if ((this.skyblockAddons.showVoidgloomInfo.isTrue() || this.skyblockAddons.enableFerocityIndicator.isTrue()) && bjk.matcher(var4).matches()) {
         ais.bho.x("SOUL_CRY", 4);
      }

      for (String var8 : var2) {
         try {
            String var9 = this.gA(var8);
            if (var9 != null) {
               var3.add(var9);
            }
         } catch (Exception var10) {
            LOGGER.catching(var10);
            var3.add(var8);
         }
      }

      StringBuilder var11 = new StringBuilder();

      for (String var13 : var3) {
         var11.append(var13);
         if (!Objects.equals(var13, var3.get(var3.size() - 1))) {
            var11.append(asA.repeat(" ", 5));
         }
      }

      return var11.toString();
   }

   private String gA(String var1) {
      String var2 = asA.kb(WY.getTextWithoutFormattingCodes(var1)).trim();
      String[] var3 = var2.split("/");
      if (var1.contains("❤")) {
         return this.a(var1, var3);
      } else if (var1.contains("❈")) {
         return this.E(var1, var2);
      } else if (var1.contains("✎")) {
         return this.b(var1, var3);
      } else if (bjj.matcher(var1).matches()) {
         return var1;
      } else if (var1.contains("(")) {
         return this.gB(var1);
      } else if (var1.contains("Ⓞ") || var1.contains("ⓩ")) {
         return this.gC(var1);
      } else if (var1.contains("TREASURE:")) {
         return this.gD(var1);
      } else if (!var1.contains("ф")) {
         return var1;
      } else {
         boolean var4 = this.skyblockAddons.enableRiftTimerBar.isTrue() || this.skyblockAddons.enableRiftTimerText.isTrue();
         return var4 ? "" : var1;
      }
   }

   private String a(String var1, String[] var2) {
      boolean var3 = this.skyblockAddons.isEnabled() && (this.skyblockAddons.showHealthBar.isTrue() || this.skyblockAddons.showHealthText.isTrue());
      String var4 = var1;
      if (var1.startsWith("§6")) {
         var1 = var1.substring(2);
      }

      int var5;
      int var6;
      if (var1.contains("+")) {
         String[] var7 = var1.split("\\+");
         String[] var8 = asA.kb(var7[0]).split("/");
         var5 = Integer.parseInt(var8[0]);
         var6 = Integer.parseInt(var8[1]);
         if (var3) {
            var4 = "§c+" + var7[1];
         }
      } else {
         var5 = Integer.parseInt(var2[0]);
         var6 = Integer.parseInt(var2[1]);
         if (var3) {
            var4 = null;
         }
      }

      ais.bhe.fj(var5);
      ais.bhe.fi(var6);
      return var4;
   }

   private String b(String var1, String[] var2) {
      String[] var3 = var2[1].split(" ");
      int var4 = Integer.parseInt(var2[0]);
      int var5 = Integer.parseInt(var3[0]);
      ais.bhe.fg(var4);
      ais.bhe.fh(var5);
      ais.bhe.ff(false);
      if (this.skyblockAddons.isEnabled() && (this.skyblockAddons.showManaBar.isTrue() || this.skyblockAddons.showManaText.isTrue())) {
         if (var3.length > 1) {
            int var6 = var1.indexOf(var3[1]) - 2;
            if (var6 >= 0) {
               return var1.substring(var6);
            }
         }

         return null;
      } else {
         return var1;
      }
   }

   private String E(String var1, String var2) {
      int var3 = Integer.parseInt(var2);
      this.bjr = var3;
      ais.bhe.fk(var3);
      return !this.skyblockAddons.isEnabled() || !this.skyblockAddons.showDefenceText.isTrue() && !this.skyblockAddons.showDefencePercentage.isTrue()
         ? var1
         : null;
   }

   private String gB(String var1) {
      Matcher var2 = bjh.matcher(WY.getTextWithoutFormattingCodes(var1));
      Matcher var3 = bji.matcher(WY.getTextWithoutFormattingCodes(var1));
      apE var4 = this.skyblockAddons.aDC();
      StringBuilder var5 = new StringBuilder();
      if (var2.matches()) {
         if (this.skyblockAddons.showSkillXPGained.isTrue()) {
            var5.append("+").append(var2.group("gained"));
         }

         String var8 = var2.group("skillName");
         double var6 = Double.parseDouble(var2.group("gained").replaceAll(",", ""));
         double var9 = Double.parseDouble(var2.group("current").replaceAll(",", ""));
         ajX var11 = ajX.getFromString(var8);
         if (var11 == null) {
            return var1;
         }

         var4.iY(var5.toString());
         String var12 = var2.group("total").replaceAll(",", "");
         String var13 = var12.substring(var12.length() - 1).toLowerCase(Locale.ROOT);
         boolean var14 = false;
         if (var12.contains(".")) {
            var14 = true;
            var12 = var12.replace(".", "");
         }

         switch (var13) {
            case "k":
               var12 = var12.replace(var13, "00" + (var14 ? "" : "0"));
               break;
            case "m":
               var12 = var12.replace(var13, "00000" + (var14 ? "" : "0"));
         }

         int var15 = Integer.parseInt(var12);
         int var27 = ash.ao(var15);
         if (var15 == 0) {
            var27 = ais.bhf.g(var11).getLevel();
            var27 = Math.max(var27, var11.getDefaultLevelCap());
         }

         int var17 = (int)Math.ceil((var15 - var9) / var6);
         boolean var18 = var15 == 0;
         if (this.skyblockAddons.skillPercentageInsteadOfXP.isTrue()) {
            String var19 = var18 ? "100%" : net.badlion.clientcommon.util.cm.O(var9 / var15 * 100.0);
            var5.append(" ").append(var19).append("%");
         } else {
            var5.append(" ").append(var2.group("progress"));
         }

         if (this.skyblockAddons.actionsUntilNextLevel.isTrue() && !var18) {
            var5.append(" - ").append(LC.b("{0} Left", var17));
         }

         if (this.bjt == 0) {
            ais.bhf.g(var11).b(var6, ash.c.ACTIONBAR);
            this.bjt = 3;
         }

         double var29 = ash.gM(var27);
         ais.bhf.g(var11).a(var29 + var9, ash.c.ACTIONBAR);
         if (var4.isEnabled()) {
            return "";
         }

         if (this.skyblockAddons.showExpGlobes.isTrue()) {
            return var1;
         }

         if (this.skyblockAddons.enablePetDisplay.isTrue() || this.skyblockAddons.aCZ().showFishingUtilities.isTrue()) {
            return var1;
         }
      } else if (var3.matches()) {
         this.skyblockAddons.aDC().iY(var5.toString());
         if (this.skyblockAddons.showSkillXPGained.isTrue()) {
            var5.append("+").append(var3.group("gained"));
         }

         String var22 = var3.group("skillName");
         ajX var23 = ajX.getFromString(var22);
         if (var23 == null) {
            return var1;
         }

         double var21 = Double.parseDouble(var3.group("gained").replaceAll(",", ""));
         ash.a var10 = ais.bhf.g(var23);
         if (this.bjt == 0) {
            var10.b(var21, ash.c.ACTIONBAR);
            this.bjt = 3;
         }

         double var24 = Double.parseDouble(var3.group("currentPercent").replaceAll(",", "").replace("%", ""));
         if (var10.isKnown()) {
            double var25 = ash.gM(var10.getLevel()) + var10.baz() * Math.max(0.0, var24 - 0.005) / 100.0;
            double var26 = var25 + var10.baz() * 0.01 / 100.0;
            var10.a(var25, var26, ash.c.ACTIONBAR);
         }

         if (this.skyblockAddons.skillPercentageInsteadOfXP.isTrue()) {
            var5.append(" ").append(net.badlion.clientcommon.util.cm.O(var24)).append("%");
         } else {
            var5.append(" ").append("(").append(String.format("%,.0f", var10.bay())).append("/").append(String.format("%,.0f", var10.baz())).append(")");
         }

         if (this.skyblockAddons.actionsUntilNextLevel.isTrue() && var10.baz() != 0.0) {
            var5.append(" - ").append(LC.b("{0} Left", (int)Math.ceil((var10.baz() - var10.bay()) / var21)));
         }

         var4.iY(var5.toString());
         if (var4.isEnabled()) {
            return "";
         }

         if (this.skyblockAddons.showExpGlobes.isTrue()) {
            return var1;
         }

         if (this.skyblockAddons.enablePetDisplay.isTrue() || this.skyblockAddons.aCZ().showFishingUtilities.isTrue()) {
            return var1;
         }
      }

      return var1;
   }

   private String gC(String var1) {
      ais.bhe.fl(0);
      ais.bhe.fm(0);
      boolean var2 = false;

      for (char var6 : var1.toCharArray()) {
         if (var2 || var6 != '7' && var6 != '2' && var6 != '6') {
            if (var6 == 9412 || var6 == 9449) {
               if (!var2) {
                  ais.bhe.fl(ais.bhe.aEC() + 1);
               }

               ais.bhe.fm(ais.bhe.aED() + 1);
            }
         } else {
            var2 = true;
         }
      }

      return this.skyblockAddons.isEnabled() && this.skyblockAddons.showTickerChargesDisplay.isTrue() ? null : var1;
   }

   private String gD(String var1) {
      if (this.skyblockAddons.isEnabled() && this.skyblockAddons.minesOfDivanAllToolsAlert.isTrue()) {
         boolean var2 = false;
         boolean var3 = false;
         boolean var4 = false;
         boolean var5 = false;

         for (Vg var7 : db.minecraft.UP().YF().getContents()) {
            if (!var7.isEmpty()) {
               if (var7.getDisplayName().contains("Scavenged Lapis")) {
                  var2 = true;
               }

               if (var7.getDisplayName().contains("Scavenged Diamond")) {
                  var3 = true;
               }

               if (var7.getDisplayName().contains("Scavenged Emerald")) {
                  var4 = true;
               }

               if (var7.getDisplayName().contains("Scavenged Golden")) {
                  var5 = true;
               }
            }
         }

         if (var5 && var2 && var3 && var4) {
            ais.bha.a(u.b.DIVANS_ALL_TOOLS, System.currentTimeMillis());
         }
      }

      if (this.skyblockAddons.isEnabled() && this.skyblockAddons.minesOfDivanMetalDetectorHelper.isTrue()) {
         UP var15 = db.minecraft.UP();
         if (var15 != null) {
            if (this.bjm == null) {
               this.aEc();
            }

            if (this.bjm != null) {
               String var16 = WY.getTextWithoutFormattingCodes(var1);
               String var17 = var16.split(" ")[1];
               double var18 = Double.parseDouble(var17.substring(0, var17.length() - 1));
               Vector3d var19 = new Vector3d(db.minecraft.UP().lO(), db.minecraft.UP().lP(), db.minecraft.UP().lQ());
               if (Objects.equals(var19, this.bjp)) {
                  this.bjn.clear();

                  for (Vector3i var11 : bjl) {
                     Vector3i var12 = this.bjm.sub(var11, new Vector3i());
                     double var13 = var19.distance(var12.x(), var12.y() + 1, var12.z());
                     if (var13 > var18 - 0.05 && var13 < var18 + 0.05) {
                        this.bjn.add(var12);
                     }
                  }
               }

               this.bjq = var18;
               this.bjp = var19;
            }
         }
      }

      return var1;
   }

   private void aEc() {
      if (System.currentTimeMillis() - this.bjs >= 5000L) {
         this.bjs = System.currentTimeMillis();

         for (int var1 = -50; var1 < 50; var1++) {
            for (int var2 = -30; var2 < 30; var2++) {
               for (int var3 = -50; var3 < 50; var3++) {
                  Xk var4 = db.minecraft.Vr().T((int)db.minecraft.UP().lO() + var1, (int)db.minecraft.UP().lP() + var2, (int)db.minecraft.UP().lQ() + var3);
                  XX var5 = db.minecraft.kA().k(var4);
                  if (var5.alW().akY().equals("minecraft:quartz_stairs")) {
                     Xk var6 = db.minecraft
                        .Vr()
                        .T((int)db.minecraft.UP().lO() + var1, (int)db.minecraft.UP().lP() + var2 + 13, (int)db.minecraft.UP().lQ() + var3);
                     XX var7 = db.minecraft.kA().k(var6);
                     if (var7.alW().akY().equals("minecraft:barrier")) {
                        Vector3i var8 = new Vector3i(
                           (int)db.minecraft.UP().lO() + var1, (int)db.minecraft.UP().lP() + var2 + 13, (int)db.minecraft.UP().lQ() + var3
                        );

                        while (db.minecraft.kA().k(db.minecraft.Vr().T(var8.x() + 1, var8.y(), var8.z())).alW().akY().equals("minecraft:barrier")) {
                           var8.x++;
                        }

                        while (db.minecraft.kA().k(db.minecraft.Vr().T(var8.x(), var8.y() - 1, var8.z())).alW().akY().equals("minecraft:barrier")) {
                           var8.y--;
                        }

                        while (db.minecraft.kA().k(db.minecraft.Vr().T(var8.x() - 1, var8.y(), var8.z() + 1)).alW().akY().equals("minecraft:barrier")) {
                           var8.z++;
                        }

                        this.bjm = var8;
                        return;
                     }
                  }
               }
            }
         }
      }
   }

   public Set<Vector3i> aEd() {
      return this.bjn;
   }

   public Set<Vector3d> aEe() {
      return this.bjo;
   }

   public double aEf() {
      return this.bjq;
   }

   private void aEg() {
      this.bjm = null;
      this.bjn.clear();
      this.bjo.clear();
      this.bjq = 0.0;
   }
}
