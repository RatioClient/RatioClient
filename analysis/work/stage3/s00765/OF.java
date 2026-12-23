package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.UUID;

public class OF {
   private static final String[] aDO = new String[]{"_DOUBLES", "_THREES", "_FOUR", "_2V2V2V2"};
   private final OG kq;
   private boolean aDP = false;

   public OF(OG var1) {
      this.kq = var1;
   }

   public void a(fj var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         if (var1.kQ() == null) {
            this.aDP = false;
         } else {
            boolean var3 = false;
            String var4 = var1.kQ().getMode();
            if (var4 != null && var4.startsWith("DUELS_")) {
               for (String var8 : aDO) {
                  if (var4.endsWith(var8)) {
                     var3 = true;
                     break;
                  }
               }
            }

            this.aDP = var3;
         }
      }
   }

   public void dn(String var1) {
      if (var1.contains("Opponents:")) {
         this.Rq();
      }
   }

   private void Rq() {
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         String var2 = null;
         Xl var3 = var1.YU();

         for (Xl var5 : var3.er(true)) {
            if (!var5.getString().isEmpty()) {
               Xu var6 = var5.ajw();
               if (var6.hasColor()) {
                  WY var7 = WY.getValueByColor(var6.getColor());
                  if (var7 != null) {
                     var2 = var7.name();
                  }
               }
               break;
            }
         }

         if (var2 != null) {
            this.kq.Rx().dm("PF|" + var2);
            JsonObject var8 = new JsonObject();
            var8.addProperty("teamName", var2);
            this.kq.Rx().a("", new aHY("party-fights", var8.toString()));
         }
      }
   }

   public void a(UUID var1, aHY var2) {
      if (this.aDP) {
         ;
      }
   }

   public boolean Rr() {
      return this.aDP;
   }
}
