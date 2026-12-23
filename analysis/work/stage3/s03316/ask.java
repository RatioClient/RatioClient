package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class ask extends aiP {
   private static final Pattern bWt = Pattern.compile("(\\d+) (\\w+) Essence");
   private static final Pattern bWu = Pattern.compile("^(\\w+) found a (\\w+) Essence");
   private static final Pattern[] bWv = new Pattern[]{
      Pattern.compile("\\[Bazaar\\] Sold (?<amt>[\\d,]+)x (?<type>\\w+) Essence for [\\d,.]+ coins!"),
      Pattern.compile("\\[Bazaar\\] Sell Offer Setup! (?<amt>[\\d,]+)x (?<type>\\w+) Essence for [\\d,.]+ coins\\.")
   };
   private static final Pattern[] bWw = new Pattern[]{
      Pattern.compile("\\[Bazaar\\] Bought (?<amt>[\\d,]+)x (?<type>\\w+) Essence for [\\d,.]+ coins!"),
      Pattern.compile("\\[Bazaar\\] Cancelled! Refunded (?<amt>[\\d,]+)x (?<type>\\w+) Essence from cancelling Sell Offer!"),
      Pattern.compile("\\[Bazaar\\] Claimed (?<amt>[\\d,]+)x (?<type>\\w+) Essence worth [\\d,.]+ coins bought for [\\d,.]+ each!")
   };
   private int bWx;
   private asl bWy;
   private int bWz;
   private long bWA = 0L;

   public int b(asl var1) {
      return ais.bhq.aFe().aFh().getOrDefault(var1, 0);
   }

   @aiG
   private void e(fT var1) {
      if (ais.aCv()) {
         ais.bhA.iA("Essence").ifPresent(var1x -> {
            for (Entry var3x : var1x.entrySet()) {
               try {
                  asl var4x = asl.fromName((String)var3x.getKey());
                  int var5x = Integer.parseInt(((String)var3x.getValue()).replace(",", ""));
                  this.b(var4x, var5x);
               } catch (NumberFormatException var6x) {
               }
            }
         });
         Wr var2 = db.minecraft.US();
         if (var2 != null && var2.afN() && var2.afP().ZQ().equals("Your Essence")) {
            Vg var3 = var2.afP().cJ(10);
            Vg var4 = var2.afP().cJ(12);
            Vg var5 = var2.afP().cJ(14);
            Vg var6 = var2.afP().cJ(16);
            Vg var7 = var2.afP().cJ(28);
            Vg var8 = var2.afP().cJ(30);
            Vg var9 = var2.afP().cJ(32);
            Vg var10 = var2.afP().cJ(34);
            this.b(asl.WITHER, this.ac(var3));
            this.b(asl.SPIDER, this.ac(var4));
            this.b(asl.UNDEAD, this.ac(var5));
            this.b(asl.DRAGON, this.ac(var6));
            this.b(asl.GOLD, this.ac(var7));
            this.b(asl.DIAMOND, this.ac(var8));
            this.b(asl.ICE, this.ac(var9));
            this.b(asl.CRIMSON, this.ac(var10));
         }

         if (var2 != null && var2.afN() && var2.afP().ZQ().endsWith("Essence Shop")) {
            String var11 = var2.afP().ZQ().replace("Essence Shop", "").trim();
            asl var13 = asl.fromName(var11);
            Vg var15 = var2.afP().cJ(4);
            this.b(var13, this.b(var15, var11));
         }

         if (var2 != null && var2.afN() && var2.afP().ZQ().startsWith("Essence ➜ ")) {
            String var12 = var2.afP().ZQ().replace("Essence ➜ ", "").split(" ")[0];
            asl var14 = asl.fromName(var12);
            Vg var16 = var2.afP().cJ(11);
            this.b(var14, this.b(var16, var12));
         }
      }
   }

   @aiG
   private void g(eO var1) {
      String var2 = WY.getTextWithoutFormattingCodes(var1.kE().ajo());
      Matcher var3 = bWu.matcher(var2);
      if (var3.matches()) {
         String var4 = var3.group(1);
         if (!"You".equals(var4)) {
            asl var5 = asl.fromName(var3.group(2));
            this.a(var5, 1);
         }
      }

      for (Pattern var7 : bWv) {
         Matcher var8 = var7.matcher(var2);
         if (var8.matches()) {
            try {
               asl var9 = asl.fromName(var8.group("type"));
               int var10 = Integer.parseInt(var8.group("amt"));
               this.a(var9, -var10);
            } catch (NumberFormatException var13) {
            }
         }
      }

      for (Pattern var22 : bWw) {
         Matcher var23 = var22.matcher(var2);
         if (var23.matches()) {
            try {
               asl var24 = asl.fromName(var23.group("type"));
               int var25 = Integer.parseInt(var23.group("amt"));
               this.a(var24, var25);
            } catch (NumberFormatException var12) {
            }
         }
      }

      if (var2.equals("You salvaged 1 item for:") || var2.startsWith("You salvaged ") && var2.endsWith(" items for:")) {
         this.bWA = System.currentTimeMillis();
      }

      if (var2.endsWith(" Essence!") && System.currentTimeMillis() - this.bWA < 100L) {
         String[] var16 = var2.trim().split(" ");
         if (var16.length == 3) {
            try {
               asl var19 = asl.fromName(var16[1]);
               int var21 = Integer.parseInt(var16[0].replace("x", ""));
               this.a(var19, var21);
            } catch (NumberFormatException var11) {
            }
         }
      }
   }

   private int b(Vg var1, String var2) {
      if (var1.isEmpty()) {
         return -1;
      } else {
         for (String var5 : var1.dB(false)) {
            String var6 = WY.getTextWithoutFormattingCodes(var5);
            if (var6.startsWith("Your " + var2 + " Essence: ")) {
               String var7 = var6.split(":")[1].trim().replace(",", "");

               try {
                  return Integer.parseInt(var7);
               } catch (NumberFormatException var9) {
               }
            }
         }

         return -1;
      }
   }

   private int ac(Vg var1) {
      if (var1.isEmpty()) {
         return -1;
      } else {
         List var2 = var1.dB(false);
         if (var2.size() < 2) {
            return -1;
         } else {
            String var3 = WY.getTextWithoutFormattingCodes((String)var2.get(1));
            if (!var3.startsWith("You currently own ")) {
               return -1;
            } else {
               String var4 = var3.replace("You currently own ", "").split(" ")[0].replace(",", "");

               try {
                  return Integer.parseInt(var4);
               } catch (NumberFormatException var6) {
                  return -1;
               }
            }
         }
      }
   }

   public void jW(String var1) {
      Matcher var2 = bWt.matcher(var1);

      while (var2.find()) {
         try {
            int var3 = Integer.parseInt(var2.group(1));
            asl var4 = asl.fromName(var2.group(2));
            if (this.bWy != null && this.bWx == var3 && this.bWy == var4) {
               this.bWz++;
               if (this.bWz == 3) {
                  this.bWy = null;
               }
            } else {
               this.bWy = var4;
               this.bWx = var3;
               this.bWz = 1;
               this.a(var4, var3);
            }
         } catch (NumberFormatException var5) {
         }
      }
   }

   private void a(asl var1, int var2) {
      if (var1 != null) {
         Map var3 = ais.bhq.aFe().aFh();
         if (var3.containsKey(var1)) {
            var3.put(var1, (Integer)var3.get(var1) + var2);
         } else {
            var3.put(var1, var2);
         }

         int var4 = (Integer)var3.get(var1);
         db.getInstance().getActiveModProfile().passEvent(new fN(var1, var4, var2));
      }
   }

   private void b(asl var1, int var2) {
      if (var1 != null && var2 != -1) {
         Map var3 = ais.bhq.aFe().aFh();
         Integer var4 = (Integer)var3.get(var1);
         var3.put(var1, var2);
         if (var4 != null) {
            int var5 = var2 - var4;
            db.getInstance().getActiveModProfile().passEvent(new fN(var1, var2, var5));
         } else {
            db.getInstance().getActiveModProfile().passEvent(new fN(var1, var2, 0));
         }
      }
   }
}
