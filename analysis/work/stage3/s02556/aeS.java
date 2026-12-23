package net.badlion.a;
import mc.*;

public class aeS extends aeU {
   public String get() {
      Wz var1 = db.minecraft.UP().YW();
      if (var1 == null) {
         return null;
      } else {
         String var2 = var1.bd(db.minecraft.UP().getName());
         if (var2 == null) {
            return null;
         } else {
            try {
               String var3 = var2.split(" ")[0];
               WY var4 = WY.fromFormattingCode(var3.charAt(1));
               return var4 == null ? null : var4.name();
            } catch (Exception var5) {
               var5.printStackTrace();
               return null;
            }
         }
      }
   }
}
