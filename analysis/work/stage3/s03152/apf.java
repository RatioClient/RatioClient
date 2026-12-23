package net.badlion.a;
import mc.*;

import java.util.LinkedList;
import java.util.List;

public class apf {
   private final List<apg> dH = new LinkedList<>();

   public int size() {
      return this.dH.size();
   }

   public void a(apg var1) {
      this.dH.add(var1);
   }

   public List<apg> aSy() {
      return this.dH;
   }

   public int getMaxWidth() {
      int var1 = 0;
      boolean var2 = false;

      for (apg var4 : this.dH) {
         if (!var2 && var4.aSA() == apk.PLAYER && db.getInstance().eY().bse()) {
            aph.a var5 = aph.iB(WY.getTextWithoutFormattingCodes(var4.getText()));
            if (var5 != null && var5.getPlayerName() != null) {
               VH var6 = db.minecraft.UY().eb(var5.getPlayerName());
               if (var6 != null && db.getInstance().eY().I(var6.getId())) {
                  var2 = true;
               }
            }
         }

         var1 = Math.max(var1, var4.getWidth());
      }

      if (var2) {
         var1 += 10;
      }

      return var1;
   }
}
