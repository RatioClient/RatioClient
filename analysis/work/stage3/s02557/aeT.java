package net.badlion.a;
import mc.*;

public class aeT extends aeU {
   public String get() {
      Xl var1 = db.minecraft.UP().YU();
      if (var1 == null) {
         return null;
      } else {
         try {
            String var2 = WY.getTextWithoutFormattingCodes(var1.ajo().split(" ")[0]);
            return var2.replaceAll("/\\[.*?]", "");
         } catch (Exception var3) {
            var3.printStackTrace();
            return null;
         }
      }
   }
}
