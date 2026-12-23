package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

public class akW {
   protected final akV bsC;

   public akW(akV var1) {
      this.bsC = var1;
   }

   public void f(alj var1, alw var2, double var3, double var5, double var7, double var9) {
      boolean var13 = var2.aKZ() >= 6;
      int var11;
      int var12;
      String var14;
      if (var2.lw()) {
         var11 = 279;
         var12 = 5;
         var14 = (var1.scoreInfoSimplifiedShowMimicText.isTrue() ? WY.GRAY + "Mimic: " : "") + WY.GREEN + "✔";
      } else {
         aqK var15 = db.getInstance().getActiveModProfile().getSkyblockAddons().aDi();
         var11 = var15.aXo();
         var12 = ais.bhD.aJv();
         if (var15.aXq()) {
            var14 = (var1.scoreInfoSimplifiedShowMimicText.isTrue() ? WY.GRAY + "Mimic: " : "") + WY.GREEN + "✔";
         } else {
            var14 = (var1.scoreInfoSimplifiedShowMimicText.isTrue() ? WY.GRAY + "Mimic: " : "") + WY.RED + "✕";
         }
      }

      WY var17 = WY.RED;
      WY var16 = WY.RED;
      if (var11 >= 300) {
         var16 = WY.GREEN;
      } else if (var11 >= 270) {
         var16 = WY.YELLOW;
      }

      if (var12 >= 5) {
         var17 = WY.GREEN;
      } else if (var12 >= 3) {
         var17 = WY.YELLOW;
      }

      this.bsC.a(var16.toString() + var11, var3 + (var13 ? 20 : 25), var5 + 6.5, 1.0, alf.a.SHADOW);
      this.bsC.a(var17.toString() + var12 + "c", var3 + (var13 ? 43 : 75), var5 + 6.5, 1.0, alf.a.SHADOW);
      if (var13) {
         this.bsC.a(var14, var3 + 75.0, var5 + 6.5, 1.0, alf.a.SHADOW);
      }

      if (var9 >= var5 && var9 <= var5 + 15.0 && var7 >= var3 && var7 <= var3 + 100.0) {
         this.bsC.ad(this.b(var2));
      }
   }

   public void g(alj var1, alw var2, double var3, double var5, double var7, double var9) {
      boolean var11 = var2.aKZ() >= 6;
      String var18;
      String var19;
      if (var2.lw()) {
         String var12 = "§7Secrets: §b20§8-§e9§8-§c29";
         String var13 = "§7Crypts: §a5";
         String var14 = "§7Mimic: §a✔";
         String var15 = "§7Min Secrets: §a26";
         String var16 = "§7Deaths: §a0";
         String var17 = "§7Score: §e279";
         var18 = var12 + "    " + var13 + "    " + var14 + "".trim();
         var19 = var15 + "    " + var16 + "    " + var17 + "".trim();
      } else {
         aqK var20 = db.getInstance().getActiveModProfile().getSkyblockAddons().aDi();
         akC var21 = ais.bhD;
         String var22 = "§7Secrets: " + (var21.aIT() == 0 ? "§b?" : "§b" + var21.aIT() + "§8-§e" + (var21.aIU() - var21.aIT()) + "§8-§c" + var21.aIU());
         String var23 = "§7Crypts: " + (var21.aJv() >= 5 ? "§a" + var21.aJv() : (var21.aJv() > 0 ? "§e" + var21.aJv() : "§c0"));
         String var24 = var2.aKZ() >= 6 ? "§7Mimic: " + (var11 ? "§a✔" : "§c✘") : "";
         String var25 = "§7Min Secrets: " + (var21.aIT() == 0 ? "§b?" : (var20.aXu() > var21.aIT() ? "§e" + var20.aXu() : "§a" + var20.aXu()));
         String var26 = "§7Deaths: " + (var20.aXv() > 0 ? "§c-" + var20.aXv() : "§a0");
         String var27 = "§7Score: " + (var20.aXo() >= 300 ? "§a" : (var20.aXo() >= 270 ? "§e" : "§c")) + var20.aXo();
         var18 = var22 + "    " + var23 + "    " + var24 + "".trim();
         var19 = var25 + "    " + var26 + "    " + var27 + "".trim();
      }

      this.bsC.a(var18, var3 + 50.0, var5 + 5.0, 0.4, alf.a.SHADOW);
      this.bsC.a(var19, var3 + 50.0, var5 + 10.0, 0.4, alf.a.SHADOW);
      if (var9 >= var5 && var9 <= var5 + 15.0 && var7 >= var3 && var7 <= var3 + 100.0) {
         this.bsC.ad(this.b(var2));
      }
   }

   private List<String> b(alw var1) {
      ArrayList var2 = new ArrayList();
      if (var1.lw()) {
         var2.add("§fTotal score: §b279");
         var2.add("§fSkill score: §a100");
         var2.add("§fExploration score: §a84");
         var2.add("§fTime score: §a84");
         var2.add("§fBonus score: §a7");
         var2.add("§f");
         var2.add("§fSecrets Found: §b20");
         var2.add("§fSecrets Left: §e9");
         var2.add("§fTotal Secrets: §c29");
         var2.add("§f");
         var2.add("§fCrypts: §a5");
         if (var1.aKZ() >= 6) {
            var2.add("§fMimic: §a✔");
         }

         var2.add("§f");
         var2.add("§fMin Secrets (s+): §a26");
         var2.add("§fDeath penalty: §c0");
      } else {
         aqK var3 = db.getInstance().getActiveModProfile().getSkyblockAddons().aDi();
         akC var4 = ais.bhD;
         var2.add("§fTotal score: §b" + var3.aXo());
         var2.add("§fSkill score: §a" + var3.aXr());
         var2.add("§fExploration score: §a" + var3.aXs());
         var2.add("§fTime score: §a" + var3.aXn());
         var2.add("§fBonus score: §a" + var3.aXt());
         var2.add("§f");
         var2.add("§fSecrets Found: §b" + var4.aIT());
         var2.add("§fSecrets Left: §e" + (var4.aIT() > 0 ? var4.aIU() - var4.aIT() : "?"));
         var2.add("§fTotal Secrets: §c" + (var4.aIT() > 0 ? var4.aIU() : "?"));
         var2.add("§f");
         var2.add("§fCrypts: §a" + var4.aJv());
         if (var1.aKZ() >= 6) {
            var2.add("§fMimic: " + (var3.aXq() ? "§a✔" : "§c✘"));
         }

         var2.add("§f");
         var2.add("§fMin Secrets (s+): §a" + (var4.aIT() > 0 ? var3.aXu() : "?"));
         var2.add("§fDeath penalty: §c" + var3.aXv());
      }

      return var2;
   }
}
