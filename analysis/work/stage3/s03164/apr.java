package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.regex.Pattern;

public class apr {
   private static final Pattern bFB = Pattern.compile("/warp (?<warpName>[a-z_]*)");
   private static final String bFC = "Click to warp!";
   private static final String bFD = "Warp not unlocked!";
   private static final String bFE = "You're in combat!";
   private static final String bFF = "You are here!";
   public static boolean bFG = false;
   private oE bFH;

   public boolean aSW() {
      if (aqf.aWb()) {
         return false;
      } else if (this.bFH != null && !this.bFH.isClosed() && this.bFH.If) {
         return true;
      } else {
         ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (db.minecraft.US() != null && db.minecraft.US().afN() && var1.isEnabled() && var1.fancyWarpMenu.isTrue()) {
            UZ var2 = db.minecraft.US().afP();
            if (var2.ZQ() != null && WY.getTextWithoutFormattingCodes(var2.ZQ()).equals("Fast Travel")) {
               EnumMap var3 = new EnumMap<>(apt.class);

               for (apt var7 : apt.values()) {
                  var3.put(var7, apu.UNLOCKED);
               }

               bFG = true;
               if (var3.size() == 0) {
                  return true;
               }

               for (apt var11 : apt.values()) {
                  if (!var3.containsKey(var11)) {
                     var3.put(var11, apu.UNLOCKED);
                  }
               }

               if (this.bFH != null && db.getInstance().fI().r(oE.class) != null) {
                  this.bFH = new oE(var3);
                  db.getInstance().fI().e(this.bFH);
                  return true;
               }

               this.bFH = (oE)db.getInstance().fI().f(new oE(var3));
               return true;
            }
         }

         return false;
      }
   }

   public boolean aSX() {
      return this.bFH != null && !this.bFH.isClosed();
   }

   public void aIn() {
      if (this.bFH != null && !this.bFH.isClosed() && !this.bFH.tw()) {
         this.bFH.If = false;
         db.getInstance().fI().o(oE.class);
         this.bFH = null;
      }
   }
}
