package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class apn {
   private static final Pattern bFu = Pattern.compile(
      "(?:(?<potion>[a-zA-Z ]+ (?:I[XV]|V?I{0,3}) )|(?<powerup>[a-zA-Z ]+ ))(?<timer>\\d{0,2}:?\\d{1,2}:\\d{2})"
   );
   private static final Pattern bFv = Pattern.compile("You have (?<effectCount>[0-9]+) active effects\\. Use \"/effects\" to see them!");
   private List<apm> bFw = new ArrayList<>();
   private List<apm> bFx = new ArrayList<>();
   private int bFy;
   private static final List<apm> bFz = Arrays.asList(new apm("§r§ePotion Effect II", "12:34"), new apm("§r§aEnchanting XP Boost III", "1:23:45"));
   private static final List<apm> bFA = Collections.singletonList(new apm("§r§bHoming Snowballs", "1:39"));

   public void N(String var1, String var2) {
      ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (!var3.hideNightVisionFromTimers.isTrue() || !var1.startsWith("§r§5Night Vision")) {
         this.a(new apm(var1, var2), this.bFw);
      }
   }

   public void O(String var1, String var2) {
      this.a(new apm(var1, var2), this.bFx);
   }

   private void a(apm var1, List<apm> var2) {
      ais var3 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var3.replaceRomanNumerals.isTrue()) {
         var1.iH(net.badlion.clientcommon.util.bZ.parseString(var1.aSM()));
      }

      var2.add(var1);
   }

   public void aSP() {
      this.bFw.clear();
      this.bFx.clear();
      Xl var1 = db.minecraft.UT().afv().afB();
      StringBuilder var2 = new StringBuilder();
      if (var1 != null) {
         for (Xl var4 : var1.ajr()) {
            var2.append(var4.ajq());
         }
      }

      String var10 = var2.toString();
      String var11 = WY.getTextWithoutFormattingCodes(var10);
      Matcher var5 = bFu.matcher(var11);

      while (var5.find()) {
         String var6;
         if ((var6 = var5.group("potion")) != null) {
            this.N(var6, var5.group("timer"));
         } else if ((var6 = var5.group("powerup")) != null) {
            this.O(var6, var5.group("timer"));
         }
      }

      boolean var7 = false;
      var5 = bFv.matcher(var11);

      while (!var7 && var5.find()) {
         try {
            this.bFy = Integer.parseInt(var5.group("effectCount"));
            var7 = true;
         } catch (NumberFormatException var9) {
            this.bFy = 0;
         }
      }

      if (!var7) {
         this.bFy = 0;
      }

      Collections.sort(this.bFw);
      Collections.sort(this.bFx);
   }

   public List<apm> aSQ() {
      return this.bFw;
   }

   public List<apm> aSR() {
      return this.bFx;
   }

   public static List<apm> aSS() {
      return bFz;
   }

   public static List<apm> aST() {
      return bFA;
   }

   public boolean aSU() {
      return !db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().aDj().fO(false).isEmpty();
   }

   public int aSV() {
      return this.bFy;
   }
}
