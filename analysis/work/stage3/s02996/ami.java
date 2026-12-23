package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.FileInputStream;
import java.io.InputStream;
import java.net.URI;
import java.net.URL;
import java.nio.file.FileSystem;
import java.nio.file.FileSystems;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Enumeration;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.apache.commons.compress.utils.IOUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ami {
   private static final Logger LOGGER = LogManager.getLogger(amd.class);
   private static final String bxn = "blc/skyblock/dungeon-routes/";
   private final File bxo = new File(db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator);

   public Map<String, List<amb>> aMY() {
      HashMap var1 = new HashMap();

      try {
         for (Path var4 : this.aMZ()) {
            List var5 = var1.computeIfAbsent(var4.getParent().getFileName().toString(), var0 -> new ArrayList());
            String var6 = var4.getFileName().toString().replaceFirst("\\.blcroute$", "");

            try (InputStream var7 = net.badlion.clientcommon.util.x.getResourceAsStream(
                  "blc/skyblock/dungeon-routes/" + var4.getParent().getFileName() + "/" + var4.getFileName()
               )) {
               amb var9 = this.a(var7, var6);
               if (var9 != null) {
                  var5.add(var9);
               }
            }
         }
      } catch (Exception var20) {
         LOGGER.throwing(var20);
      }

      return var1;
   }

   private List<Path> aMZ() {
      ArrayList var1 = new ArrayList();
      akM.btz.lock();

      try {
         Enumeration var2 = this.getClass().getClassLoader().getResources("blc/skyblock/dungeon-routes/");

         while (var2.hasMoreElements()) {
            URL var3 = (URL)var2.nextElement();
            FileSystem var4 = null;

            try {
               URI var5 = var3.toURI();
               Path var6;
               if (var5.getScheme().equals("jar")) {
                  var4 = FileSystems.newFileSystem(var5, Collections.emptyMap());
                  var6 = var4.getPath("blc/skyblock/dungeon-routes/");
               } else {
                  var6 = Paths.get(var5);
               }

               Files.walkFileTree(var6, new amj(this, var1));
            } catch (Exception var17) {
               LOGGER.throwing(var17);
            } finally {
               IOUtils.closeQuietly(var4);
            }
         }
      } catch (Exception var19) {
         LOGGER.throwing(var19);
      } finally {
         akM.btz.unlock();
      }

      return var1;
   }

   public Map<String, List<amb>> aNa() {
      HashMap var1 = new HashMap();
      String[] var2 = this.bxo.list();
      if (var2 == null) {
         return var1;
      } else {
         for (String var6 : var2) {
            File var7 = new File(db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + var6 + File.separator);
            String[] var8 = var7.list();
            if (var8 != null) {
               ArrayList var9 = new ArrayList();

               for (String var13 : var8) {
                  File var14 = new File(
                     db.minecraft.UE(), "BLClient-Skyblock" + File.separator + "Dungeon-Routes" + File.separator + var6 + File.separator + var13
                  );
                  String var15 = var13.replaceFirst("\\.blcroute$", "");

                  try (FileInputStream var16 = new FileInputStream(var14)) {
                     amb var18 = this.a(var16, var15);
                     if (var18 != null) {
                        var9.add(var18);
                     }
                  } catch (Exception var29) {
                     LOGGER.error("An error occurred while trying to load the route file: " + var15, var29);
                  }
               }

               var1.put(var6, var9);
            }
         }

         return var1;
      }
   }

   private amb a(InputStream var1, String var2) {
      try (BufferedReader var3 = net.badlion.clientcommon.util.x.j(var1)) {
         amn var5 = (amn)db.iQ.fromJson(var3, new amk(this).getType());
         return var5.hM(var2);
      } catch (Exception var18) {
         LOGGER.error("An error occurred while trying to load the route file: " + var2, var18);
         return null;
      }
   }
}
