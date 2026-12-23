package net.badlion.a;
import mc.*;

import java.util.EnumSet;

public class WR {
   private final EnumSet<WY> aNp;

   public WR() {
      this.aNp = EnumSet.noneOf(WY.class);
   }

   private WR(WR var1) {
      this.aNp = EnumSet.copyOf(var1.aNp);
   }

   public void j(char var1) {
      WY var2 = WY.getValueByCode(var1);
      if (var2 != null) {
         if (!var2.isFancyStyling()) {
            this.aNp.clear();
            if (var2 == WY.RESET) {
               return;
            }
         }

         this.aNp.add(var2);
      }
   }

   @Override
   public String toString() {
      StringBuilder var1 = new StringBuilder();

      for (WY var3 : this.aNp) {
         if (var3 == WY.RESET) {
            var1.insert(0, '§').insert(1, var3.getCode());
         } else {
            var1.append('§').append(var3.getCode());
         }
      }

      return var1.toString();
   }

   public WR aiG() {
      return new WR(this);
   }
}
