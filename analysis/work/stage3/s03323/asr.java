package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;

public class asr {
   private static final Pattern ALPHA_NUMERIC_PATTERN = Pattern.compile("[^a-z A-Z:0-9_/'.!§\\[\\]❤]");
   private static boolean bWT;
   private static double bWU;

   public static void update() {
      for (asr.a var1 : aSy()) {
         if (var1.baN().startsWith("Purse: ")) {
            bWT = false;
            String var2 = var1.baO().replace("Purse: ", "").split(" ")[0];

            try {
               bWU = Double.parseDouble(var2);
            } catch (NumberFormatException var4) {
            }
         } else if (var1.baN().startsWith("Piggy: ")) {
            bWT = true;
            String var6 = var1.baO().replace("Piggy: ", "").split(" ")[0];

            try {
               bWU = Long.parseLong(var6);
            } catch (NumberFormatException var5) {
            }
         }
      }
   }

   public static double baK() {
      return bWU;
   }

   public static boolean baL() {
      return bWT;
   }

   public static List<asr.a> aSy() {
      ArrayList var0 = new ArrayList();
      boolean var1 = db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal();
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         Wy var3 = var2.YV();
         Wx var4 = var3.dr(1);
         if (var4 != null) {
            for (Ww var7 : var3.a(var4)) {
               String var8 = var7.getPlayerName();
               if (var8 != null && !var8.startsWith("#")) {
                  Wz var9 = var3.eq(var8);
                  var0.add(new asr.a(var9 == null ? var8 : var9.bd(var1 ? "" : var7.agh()), var7.getValue()));
               }
            }
         }
      }

      return var0;
   }

   public static class a {
      private final String bWV;
      private final String bWW;
      private final String bWX;
      private final int number;

      public a(String var1, int var2) {
         this.bWV = var1;
         this.bWW = WY.getTextWithoutFormattingCodes(var1);
         this.bWX = asr.ALPHA_NUMERIC_PATTERN.matcher(this.bWW).replaceAll("");
         this.number = var2;
      }

      public String baM() {
         return this.bWV;
      }

      public String baN() {
         return this.bWW;
      }

      public String baO() {
         return this.bWX;
      }

      public int getNumber() {
         return this.number;
      }
   }
}
