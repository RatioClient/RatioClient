package net.badlion.a;
import mc.*;

import java.io.File;
import org.apache.commons.io.FileUtils;

class vl implements CY.a {
   vl(uT var1) {
      this.PZ = var1;
   }

   @Override
   public boolean onMove(Da var1, Da var2, CY var3) {
      WK var4 = ((HB)var1.BP()).FT();
      if (uT.b(this.PZ).equals(var3)) {
         if (var4.getResourcePackFile() != null) {
            File var5 = new File(this.PZ.PK, var4.getResourcePackFile().getName());
            if (!var5.equals(var4.getResourcePackFile())) {
               try {
                  if (var4.getResourcePackFile().isDirectory()) {
                     FileUtils.moveDirectory(var4.getResourcePackFile(), var5);
                  } else {
                     FileUtils.moveFile(var4.getResourcePackFile(), var5);
                  }

                  uT.c(this.PZ);
               } catch (Exception var7) {
                  uT.access$500().error("An error occurred while attempting to move a resource pack!", var7);
               }
            }
         }

         this.PZ.a(var4, -1);
      } else {
         uT.d(this.PZ).remove(var4.aix());
         int var8 = 0;
         if (var2 != null) {
            var8 = uT.d(this.PZ).indexOf(((HB)var2.BP()).FT().aix()) + 1;
         }

         uT.d(this.PZ).add(var8, var4.aix());
      }

      return true;
   }
}
