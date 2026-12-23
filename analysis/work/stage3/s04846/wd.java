package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.FileOutputStream;
import java.util.Formatter;
import java.util.List;
import org.apache.commons.io.IOUtils;

class wd implements At.a {
   wd(vY var1) {
      this.QJ = var1;
   }

   @Override
   public void onClick() {
      List var1 = vY.b(this.QJ);
      if (!var1.isEmpty()) {
         int var2 = 0;
         int var3 = 0;

         for (awO var5 : var1) {
            var2 = Math.max(var2, var5.bkO().length());
            var3 = Math.max(var2, var5.total);
         }

         int var24 = String.valueOf(var3).length();
         String var25 = "%-" + var2 + "s";
         String var6 = "%" + var24 + "d";
         StringBuilder var7 = new StringBuilder((var2 + 1 + var24) * var1.size());
         Formatter var8 = new Formatter(var7);

         for (awO var10 : var1) {
            var8.format(var25, var10.bkO());
            var7.append(" ");
            var8.format(var6, var10.total);
            var7.append(System.lineSeparator());
         }

         File var26 = new File(db.minecraft.UE(), "dumps");
         if (!var26.exists() && !var26.mkdirs()) {
            vY.vV().error("Could not create directory [{}]!", var26.getAbsolutePath());
         }

         try (FileOutputStream var27 = new FileOutputStream(new File(var26, vY.a(this.QJ) + ".txt"))) {
            IOUtils.write(var7.toString(), var27);
         } catch (Exception var23) {
            vY.vV().error("Could not dump the material list!", var23);
         }
      }
   }
}
