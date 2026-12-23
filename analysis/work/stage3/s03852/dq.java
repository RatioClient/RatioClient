package net.badlion.a;
import mc.*;

import java.util.List;

@aBN
public class dq {
   private String serverId = null;
   private String gamemode = null;

   public dq() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         Wy var2 = var1.YV();
         List var3 = var2.agj();
         if (!var3.isEmpty() && var3.contains("www.hypixel.net")) {
            Xl var4 = db.minecraft.UT().afv().afA();
            String var5 = var4 == null ? "" : var4.ajo();
            if (var5.contains("You are playing on MC.HYPIXEL.NET")) {
               this.serverId = "HYPIXEL";
               this.gamemode = "UNKNOWN";
               Wx var6 = var2.dr(1);
               if (var6 != null) {
                  this.gamemode = WY.getTextWithoutFormattingCodes(var6.getDisplayName());
               }
            }
         }
      }
   }
}
