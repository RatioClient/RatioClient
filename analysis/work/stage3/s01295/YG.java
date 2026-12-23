package net.badlion.a;
import mc.*;

import java.io.File;
import org.apache.commons.io.FilenameUtils;

class YG implements Runnable {
   YG(YC var1, YB var2, Yl var3, net.badlion.clientcommon.util.ac var4) {
      this.aRP = var1;
      this.aRR = var2;
      this.aRS = var3;
      this.aRT = var4;
   }

   @Override
   public void run() {
      try {
         if (!YC.c(this.aRP).add(this.aRR.randomUUID())) {
            return;
         }

         if (net.badlion.clientcommon.util.x.x(YC.d(this.aRP)) >= 1024L) {
            YC.vV().info("Saving mod profile to config: {}", this.aRR.getName());
            String var1 = null;
            if (this.aRS != null) {
               var1 = YC.a(this.aRP, this.aRS);
            }

            this.aRP.a(new File(YC.d(this.aRP), FilenameUtils.getName(this.aRR.getName() + ".zip")), YC.e(this.aRP).toJson(this.aRR), var1);
            return;
         }

         if (!db.kK && db.jl != null) {
            db.getInstance()
               .fJ()
               .a(new aHI().lM(LC.b("Mod Profile")).lN(LC.b("You are low on disk space, Badlion Client did not save your settings.")).a(aHH.a.WARNING).byS());
         } else {
            YC.vV().warn("You are low on disk space, Badlion Client did not save your settings");
         }
      } catch (Exception var5) {
         YC.vV().info("Failed to save mod profile: {}", this.aRR.getName());
         YC.vV().catching(var5);
         if (!db.kK && db.jl != null) {
            db.getInstance().fJ().a(new aHI().a(aHH.a.ERROR).lM(LC.b("Mod Profiles")).lN(LC.b("Failed to save profile {0}", this.aRR.getName())).byS());
         }

         return;
      } finally {
         YC.c(this.aRP).remove(this.aRR.randomUUID());
         if (this.aRT != null) {
            this.aRT.accept(this.aRS);
         }
      }
   }
}
