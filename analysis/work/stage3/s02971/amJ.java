package net.badlion.a;
import mc.*;

public class amJ {
   private final String name;
   private final int count;

   public amJ(String var1, int var2) {
      this.name = var1;
      this.count = var2;
   }

   public String getName() {
      return this.name;
   }

   public int getCount() {
      return this.count;
   }

   public boolean aNS() {
      String var1 = this.name;
      switch (var1) {
         case "Jack o' Lantern":
         case "Golden Carrot":
            return false;
         default:
            return true;
      }
   }

   public int aNT() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return 0;
      } else {
         int var2 = 0;

         for (Vg var4 : var1.YF().getContents()) {
            if (!var4.isEmpty() && WY.getTextWithoutFormattingCodes(var4.getDisplayName()).startsWith(this.getName())) {
               var2 += var4.getStackSize();
            }
         }

         return var2 > this.getCount() ? 0 : this.getCount() - var2;
      }
   }
}
