package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.FileSystems;
import java.nio.file.Path;
import java.nio.file.StandardWatchEventKinds;
import java.nio.file.WatchEvent;
import java.nio.file.WatchKey;
import java.nio.file.WatchService;
import java.nio.file.WatchEvent.Kind;
import java.util.Locale;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

class aML {
   private static final Logger LOGGER = LogManager.getLogger(aML.class);
   private WatchService cRr = null;
   private WatchKey PO = null;
   private final aMJ cRs;

   aML(aMJ var1) {
      this.cRs = var1;
   }

   public void setup() {
      if (this.PO != null) {
         try {
            this.PO.cancel();
         } finally {
            this.PO = null;
         }
      }

      if (this.cRr != null) {
         try {
            this.cRr.close();
         } catch (IOException var15) {
            LOGGER.error("Unable to close watch service", var15);
         } finally {
            this.cRr = null;
         }
      }

      try {
         this.cRr = FileSystems.getDefault().newWatchService();
      } catch (IOException var14) {
         LOGGER.error("Unable to open watch service", var14);
      }

      if (this.cRr != null) {
         try {
            this.PO = this.cRs
               .bGB()
               .toPath()
               .register(this.cRr, StandardWatchEventKinds.ENTRY_CREATE, StandardWatchEventKinds.ENTRY_DELETE, StandardWatchEventKinds.ENTRY_MODIFY);
         } catch (IOException var13) {
            LOGGER.error("Unable to register watch service key {}", this.cRs.bGB().getAbsolutePath(), var13);
         }
      }
   }

   public void tick() {
      if (this.cRr != null && this.PO != null) {
         boolean var1 = false;

         for (WatchEvent var3 : this.PO.pollEvents()) {
            Kind var4 = var3.kind();
            File var5 = ((Path)var3.context()).toFile();
            File var6 = new File(this.cRs.bGB(), var5.getName());
            if ((var6.getName().toLowerCase(Locale.ROOT).endsWith(".zip") || var6.isDirectory()) && (!var6.isDirectory() || !var6.getName().equals("dump"))) {
               if (var4 == StandardWatchEventKinds.ENTRY_CREATE) {
                  this.cRs.E(var6);
                  var1 = true;
               } else {
                  aMQ var7 = this.cRs.nc(var6.getName());
                  if (var7 == null) {
                     LOGGER.warn("Shaderpack {} change detected, but info not found", var6.getName());
                  } else if (var4 == StandardWatchEventKinds.ENTRY_DELETE) {
                     var1 = true;
                     this.cRs.a(var7);
                  } else if (var4 == StandardWatchEventKinds.ENTRY_MODIFY && this.cRs.b(var7)) {
                     try {
                        var1 = true;
                        var7.bGF();
                     } catch (Exception var9) {
                        LOGGER.error("Reload shaderpack {}", var7.cRw, var9);
                     }
                  }
               }
            }
         }

         if (var1) {
            this.cRs.bGy();
            Wr var10 = db.minecraft.US();
            if (var10 != null && var10.afY() instanceof PO) {
               PO var11 = (PO)var10.afY();
               if ("shaders".equals(var11.getId()) || "shaderOptions".equals(var11.getId())) {
                  new Tr(null);
               }
            }
         }
      }
   }
}
