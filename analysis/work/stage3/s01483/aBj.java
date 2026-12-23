package net.badlion.a;
import mc.*;

import com.google.common.collect.Collections2;
import com.google.common.collect.Lists;
import java.util.ArrayList;

class aBj implements net.badlion.clientcommon.util.aB<yk> {
   aBj(aBi var1) {
      this.crs = var1;
   }

   public void a(yk var1, Throwable var2) {
      if (var2 != null) {
         aBi.access$000().error("Failed to load image panels", var2);
      } else if (var1 == null) {
         aBi.access$000().error("Not setting panorama because image panels failed to load");
      } else {
         ArrayList var3 = Lists.newArrayList(Collections2.filter(var1.mainImagePanels, new aBk(this)));
         if (var3.size() != 6) {
            aBi.access$000().error("Not setting panorama because the image count is incorrect: {}", var3.size());
            return;
         }

         aBi.a(this.crs, new aBi.a(var3));
      }
   }
}
