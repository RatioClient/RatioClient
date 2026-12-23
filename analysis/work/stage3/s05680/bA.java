package net.badlion.clientcommon.util;
import mc.*;

import java.awt.Color;
import java.awt.Graphics2D;
import java.awt.image.BufferedImage;
import java.util.regex.Pattern;
import net.badlion.a.Uu;
import net.badlion.a.WJ;
import net.badlion.a.Yl;
import net.badlion.a.aBP;
import net.badlion.a.db;

public class bA {
   public static final int cHl = 3618615;
   public static final int cHm = 14860458;
   public static final int cHn = 5225112;
   public static final int cHo = 16711680;
   public static final int cHp = 1060021;
   public static final int cHq = 1564002;
   public static final int cHr = 16576075;
   public static final int cHs = 6155509;
   public static final int cHt = 15064789;
   public static final int cHu = 16646144;
   public static final int cHv = 14863038;
   public static final boolean cHw = !db.getInstance().fr().is1_19_3AndUp();
   public static final Pattern cHx = Pattern.compile("coal_ore" + (cHw ? "\\d*\\.png$" : "$"));
   public static final Pattern cHy = Pattern.compile("iron_ore" + (cHw ? "\\d*\\.png$" : "$"));
   public static final Pattern cHz = Pattern.compile("copper_ore" + (cHw ? "\\d*\\.png$" : "$"));
   public static final Pattern cHA = Pattern.compile("redstone_ore" + (cHw ? "\\d*\\.png$" : "$"));
   public static final Pattern cHB = Pattern.compile("lapis_ore" + (cHw ? "\\d*\\.png$" : "$"));
   public static final Pattern cHC = Pattern.compile("emerald_ore" + (cHw ? "\\d*\\.png$" : "$"));
   public static final Pattern cHD = Pattern.compile("gold_ore" + (cHw ? "\\d*\\.png$" : "$"));
   public static final Pattern cHE = Pattern.compile("diamond_ore" + (cHw ? "\\d*\\.png$" : "$"));
   public static final Pattern cHF = Pattern.compile((db.getInstance().fr().is1_14AndUp() ? "nether_quartz_ore" : "quartz_ore") + (cHw ? "\\d*\\.png$" : "$"));
   public static final Pattern cHG = Pattern.compile((db.getInstance().fr().is1_14AndUp() ? "tripwire" : "trip_wire") + (cHw ? "\\d*\\.png$" : "$"));
   public static final Pattern cHH = Pattern.compile("((ancient_debris_side)|(ancient_debris_top))\\d*\\.png$");

   public static int y(WJ var0) {
      String var1 = var0.ais();
      if (cHx.matcher(var1).find()) {
         return 3618615;
      } else if (cHy.matcher(var1).find()) {
         return 14860458;
      } else if (cHz.matcher(var1).find()) {
         return 5225112;
      } else if (cHA.matcher(var1).find()) {
         return 16711680;
      } else if (cHB.matcher(var1).find()) {
         return 1060021;
      } else if (cHC.matcher(var1).find()) {
         return 1564002;
      } else if (cHD.matcher(var1).find()) {
         return 16576075;
      } else if (cHE.matcher(var1).find()) {
         return 6155509;
      } else if (cHF.matcher(var1).find()) {
         return 15064789;
      } else if (cHG.matcher(var1).find()) {
         return 16646144;
      } else {
         return cHH.matcher(var1).find() ? 14863038 : -1;
      }
   }

   @aBP
   public static void process(WJ var0, BufferedImage[] var1) {
      int var2 = y(var0);
      Yl var3 = db.getInstance().getWrapper().getActiveModProfile();
      if (var2 == 16646144) {
         if (!var3.getPackTweaks().ard()) {
            return;
         }

         var2 = W.c(var3.getPackTweaks().arp().Ay());

         for (BufferedImage var7 : var1) {
            if (var7 != null) {
               a(var7, var2);
            }
         }
      } else {
         if (!var3.getPackTweaks().ari()) {
            return;
         }

         if (var2 != -1) {
            for (BufferedImage var12 : var1) {
               if (var12 != null) {
                  b(var12, var2 | 0xFF000000);
               }
            }
         }
      }
   }

   private static void a(BufferedImage var0, int var1) {
      int var2 = var0.getWidth();
      int var3 = var0.getHeight();
      Graphics2D var4 = var0.createGraphics();
      var4.setColor(new Color(var1, var0.getColorModel().hasAlpha()));
      var4.fillRect(0, 0, var2, var3);
      var4.dispose();
   }

   private static void b(Uu var0, int var1) {
      int var2 = var0.getWidth();
      int var3 = var0.getHeight();

      for (int var4 = 0; var4 < var2; var4++) {
         for (int var5 = 0; var5 < var3; var5++) {
            var0.J(var4, var5, var1);
         }
      }
   }

   private static void b(BufferedImage var0, int var1) {
      int var2 = var0.getWidth();
      int var3 = var0.getHeight();
      int var4 = var2 / 16;
      if (var4 <= 0) {
         var4 = 1;
      }

      int var5 = 0;
      int var6 = var2;
      Graphics2D var7 = var0.createGraphics();
      var7.setColor(new Color(var1, var0.getColorModel().hasAlpha()));

      for (int var8 = 0; var8 < var3 / var2; var8++) {
         var7.fillRect(0, var5, var2, var4);
         int var9 = var6 - var4;
         var7.fillRect(0, var9, var2, var6 - var9);
         var7.fillRect(0, var5, var4, var6 - var5);
         int var11 = var2 - var4;
         var7.fillRect(var11, var5, var2 - var11, var6 - var5);
         var5 += var2;
         var6 = var5 + var2;
      }

      var7.dispose();
   }

   @aBP
   public static void process(WJ var0, Uu var1) {
      int var2 = y(var0);
      Yl var3 = db.getInstance().getWrapper().getActiveModProfile();
      if (var3 != null) {
         if (var2 == 16646144) {
            if (!var3.getPackTweaks().ard()) {
               return;
            }

            var2 = W.c(var3.getPackTweaks().arp().Ay());
            if (var2 != -1) {
               int var4 = var2 >> 16 & 0xFF;
               int var5 = var2 >> 8 & 0xFF;
               int var6 = var2 & 0xFF;
               if (var1 != null) {
                  if (db.getInstance().fr().is1_21_2AndUp()) {
                     var2 = var2 & 0xFF000000 | var6 | var5 << 8 | var4 << 16;
                  } else {
                     var2 = var4 | var5 << 8 | var6 << 16 | (var2 >> 24 & 0xFF) << 24;
                  }

                  b(var1, var2);
               }
            }
         } else {
            if (!var3.getPackTweaks().ari()) {
               return;
            }

            if (var2 != -1) {
               int var10 = var2 >> 16 & 0xFF;
               int var11 = var2 >> 8 & 0xFF;
               int var12 = var2 & 0xFF;
               if (var1 != null) {
                  if (db.getInstance().fr().is1_21_2AndUp()) {
                     var2 = 0xFF000000 | var12 | var11 << 8 | var10 << 16;
                  } else {
                     var2 = var10 | var11 << 8 | var12 << 16 | 0xFF000000;
                  }

                  c(var1, var2);
               }
            }
         }
      }
   }

   private static void c(Uu var0, int var1) {
      int var2 = var0.getWidth();
      int var3 = var0.getHeight();
      int var4 = var2 / 16;
      if (var4 <= 0) {
         var4 = 1;
      }

      int var5 = 0;
      int var6 = var2;

      for (int var7 = 0; var7 < var3 / var2; var7++) {
         var0.e(0, var5, var2, var4, var1);
         int var8 = var6 - var4;
         var0.e(0, var8, var2, var6 - var8, var1);
         var0.e(0, var5, var4, var6 - var5, var1);
         int var10 = var2 - var4;
         var0.e(var10, var5, var2 - var10, var6 - var5, var1);
         var5 += var2;
         var6 = var5 + var2;
      }
   }
}
