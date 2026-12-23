package net.badlion.a;
import mc.*;

import java.util.Comparator;

class ajP implements Comparator<String> {
   ajP(ajI var1, ok var2) {
      this.bpY = var1;
      this.bqh = var2;
   }

   public int compare(String var1, String var2) {
      ajH var3 = (ajH)ajI.a(this.bpY).get(var1);
      ajH var4 = (ajH)ajI.a(this.bpY).get(var2);
      if (var3 == null) {
         return 1;
      } else if (var4 == null) {
         return -1;
      } else {
         if (this.bqh == ok.HIGHEST_BID) {
            double var5 = Math.max(var3.highest_bid_amount, var3.starting_bid);
            double var7 = Math.max(var4.highest_bid_amount, var4.starting_bid);
            double var9 = var7 - var5;
            if (var9 != 0.0) {
               return (int)var9;
            }
         } else if (this.bqh == ok.LOWEST_BID) {
            double var11 = Math.max(var3.highest_bid_amount, var3.starting_bid);
            double var13 = Math.max(var4.highest_bid_amount, var4.starting_bid);
            double var15 = var11 - var13;
            if (var15 != 0.0) {
               return (int)var15;
            }
         } else {
            long var12 = var3.end;
            long var14 = var4.end;
            if (var12 < System.currentTimeMillis()) {
               return 999999;
            }

            if (var14 < System.currentTimeMillis()) {
               return -999999;
            }

            int var16 = Long.compare(var14, var12);
            if (var16 != 0) {
               return var16;
            }
         }

         return var1.compareTo(var2);
      }
   }
}
