package net.badlion.a;
import mc.*;

import com.google.common.util.concurrent.ThreadFactoryBuilder;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.io.IOException;
import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import java.util.concurrent.Executor;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aDu {
   private static final Logger LOGGER = LogManager.getLogger(aDu.class);
   private final Executor alZ = aBu.newSingleThreadExecutor(new ThreadFactoryBuilder().setNameFormat("Cosmetic Outfit Saving Thread").build());
   private final File cuY;
   private final List<aDt> cuZ = new ArrayList<>();

   public aDu() {
      this.cuY = new File(db.minecraft.UE(), "BLClient-Cosmetic-Outfits/");
      this.buL();
   }

   private void buL() {
      if (!this.cuY.isDirectory()) {
         this.cuY.mkdir();
      }

      File[] var1 = this.cuY.listFiles(new aDv(this));
      if (var1 != null) {
         for (File var5 : var1) {
            if (this.h(var5)) {
               LOGGER.info("Loaded cosmetic outfit: " + var5.getName());
            } else {
               LOGGER.warn("Failed to load cosmetic outfit: " + var5.getName());
            }
         }
      }
   }

   public void a(aDt var1) {
      this.alZ.execute(new aDw(this, var1));
   }

   public void b(aDt var1) {
      this.alZ.execute(new aDx(this, var1));
   }

   private boolean h(File var1) {
      try (BufferedReader var3 = net.badlion.clientcommon.util.x.w(var1)) {
         aDt var2 = (aDt)db.iQ.fromJson(var3, aDt.class);
         Iterator var5 = var2.buK().iterator();

         while (var5.hasNext()) {
            aCU var6 = (aCU)var5.next();
            if (var6.brv() == null) {
               var5.remove();
            }
         }

         this.cuZ.add(var2);
         return true;
      } catch (Exception var17) {
         LOGGER.error("Failed to load Badlion Client Cosmetic Outfit: " + var1.getName());
         LOGGER.catching(var17);
         return false;
      }
   }

   private boolean a(aDt var1, File var2) {
      try {
         if (net.badlion.clientcommon.util.x.x(var2) < 1024L) {
            db.getInstance()
               .fJ()
               .a(
                  new aHI()
                     .lM(LC.b("Cosmetic Outfit"))
                     .lN(LC.b("You are low on disk space, Badlion Client did not save your settings."))
                     .a(aHH.a.WARNING)
                     .byS()
               );
            return false;
         } else {
            LOGGER.info("Saving cosmetic outfit to config: " + var2.getName());

            try (BufferedWriter var3 = net.badlion.clientcommon.util.x.v(var2)) {
               db.iQ.toJson(var1, var3);
               return true;
            } catch (Exception var18) {
               LOGGER.error("Failed to save Badlion Client Cosmetic Outfit: " + var2.getName());
               LOGGER.catching(var18);
               return false;
            }
         }
      } catch (IOException var19) {
         LOGGER.info("Failed to save cosmetic outfit: " + var2.getName());
         LOGGER.catching(var19);
         return false;
      }
   }

   public List<aDt> buM() {
      return this.cuZ;
   }
}
