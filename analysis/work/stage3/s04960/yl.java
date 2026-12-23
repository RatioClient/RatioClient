package net.badlion.a;
import mc.*;

import java.util.Iterator;
import java.util.concurrent.Callable;

final class yl implements Callable<yk> {
   public yk zb() {
      String var1 = db.getInstance().getWrapper().getMenu();
      yk.access$000().info(var1);
      if (!var1.contains("error")) {
         yk var2 = (yk)db.iR.fromJson(var1, yk.class);
         Iterator var3 = var2.mainImagePanels.iterator();

         while (var3.hasNext()) {
            ye var4 = (ye)var3.next();
            if (var4 == null) {
               var3.remove();
            } else {
               var4.init();
            }
         }

         var3 = var2.subImagePanels.iterator();

         while (var3.hasNext()) {
            ye var7 = (ye)var3.next();
            if (var7 == null) {
               var3.remove();
            } else {
               var7.init();
            }
         }

         var3 = var2.bottomRightPanels.iterator();

         while (var3.hasNext()) {
            ye var8 = (ye)var3.next();
            if (var8 == null) {
               var3.remove();
            } else {
               var8.init();
            }
         }

         yk.imagePanels = var2;
         return var2;
      } else {
         return null;
      }
   }
}
