package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import org.apache.commons.lang3.StringUtils;

public class aeV extends aeU {
   public String get() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return null;
      } else {
         ArrayList var2 = new ArrayList();
         var2.add(WY.getTextWithoutFormattingCodes(var1.YU().ajo()));
         Wz var3 = var1.YW();
         if (var3 == null) {
            return null;
         } else {
            for (UP var5 : db.minecraft.kA().ang()) {
               if (!var5.lb() && var5.YW() != null && var5.YW().a(var3)) {
                  var2.add(WY.getTextWithoutFormattingCodes(var5.YU().ajo()));
               }
            }

            Collections.sort(var2);
            return StringUtils.join(var2, ",");
         }
      }
   }
}
