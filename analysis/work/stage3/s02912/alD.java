package net.badlion.a;
import mc.*;

import java.util.List;

public class alD {
   private final List<alB> players;
   private final alH bwe;

   public alD(List<alB> var1, alH var2) {
      this.players = var1;
      this.bwe = var2;
   }

   public String c(alB var1) {
      Object var2 = this.bwe.fu(false);
      WY var3 = this.bwe.aLA().getChatColor();
      String var4 = var3 + var2 + " (" + this.bwe.aLA() + ")";
      if (!this.aLz()) {
         StringBuilder var5 = new StringBuilder(" Stacked with ");
         boolean var6 = true;

         for (alB var8 : this.players) {
            if (var8 != var1) {
               if (!var6) {
                  var5.append(", ");
               }

               var5.append(var8.fs(true));
               var6 = false;
            }
         }

         var4 = var4 + var5.toString();
      }

      return var4;
   }

   public boolean aLz() {
      return this.players.size() == 1;
   }
}
