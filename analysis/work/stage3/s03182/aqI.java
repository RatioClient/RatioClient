package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.regex.Pattern;

public class aqI {
   private static final Integer[] bPQ = new Integer[]{10, 11, 12, 13, 14, 15, 16, 19, 20, 21, 22, 23, 24, 25, 28, 29, 30, 31, 32, 33, 34};
   private static final Pattern bPR = Pattern.compile("(?:\\w+: [a-zA-Z]+ \\(\\d+\\))|(?:\\w+ \\(\\d+\\))");
   private final Map<Integer, aqI.a> bPS = new HashMap<>();

   public void aw(List<Vg> var1) {
      this.bPS.clear();
      Integer[] var2 = bPQ;
      int var3 = var2.length;

      for (int var4 = 0; var4 < var3; var4++) {
         int var5 = var2[var4];
         Vg var6 = (Vg)var1.get(var5);
         if (var6 == null || !var6.kC().aad()) {
            break;
         }

         List var7 = var6.dB(false);
         boolean var8 = true;
         int var9 = 0;

         for (String var11 : var7) {
            String var12 = WY.stripColorCodesIncludingInvalid(var11);
            if (!var12.startsWith("Requires") && !var12.startsWith("✗ ") && !var12.startsWith("Complete previous floor first!")) {
               if (bPR.matcher(var12.trim()).matches()) {
                  var9++;
               }
            } else {
               var8 = false;
            }
         }

         this.bPS.put(var5, new aqI.a(var8, var9));
      }
   }

   public void aqV() {
      this.bPS.clear();
   }

   public aqI.a gE(int var1) {
      return this.bPS.get(var1);
   }

   public static class a {
      private final boolean bPT;
      private final int bPU;

      public a(boolean var1, int var2) {
         this.bPT = var1;
         this.bPU = var2;
      }

      public boolean aXg() {
         return this.bPT;
      }

      public int aXh() {
         return this.bPU;
      }
   }
}
