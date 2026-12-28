package net.badlion.clientcommon.mods.importer;
import mc.*;


import java.io.BufferedReader;
import java.io.IOException;
import java.io.InputStream;
import java.nio.file.Files;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.List;
import net.badlion.a.YC;
import net.badlion.a.db;
import net.badlion.clientcommon.util.x;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.util.EntityUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public abstract class b {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.clientcommon.mods.importer.b.class);

   static org.apache.logging.log4j.Logger access$000() {
      return LOGGER;
   }

   static String a(net.badlion.clientcommon.mods.importer.b var0) {
      return var0.aSL;
   }

   private final Path aSK;
   private final String aSL;
   private final String aSM;
   protected final YC aSN;

   protected b(YC var1, Path var2, String var3, String var4) {
      this.aSN = var1;
      this.aSK = var2;
      this.aSL = var3;
      this.aSM = var4;
   }

   public abstract void aoY();

   protected List<Path> aoZ() {
      ArrayList var1 = new ArrayList();
      if (!Files.exists(this.aSK)) {
         LOGGER.debug("Failed to find profile directory {}", this.aSK);
         return var1;
      } else {
         try {
            Files.walkFileTree(this.aSK, new c(this, var1));
         } catch (IOException var3) {
            LOGGER.error("Failed to walk profile directory {}", this.aSK);
         }

         var1.sort((var0, var1x) -> {
            try {
               return Files.getLastModifiedTime((Path)(var0)).compareTo(Files.getLastModifiedTime((Path)(var1x)));
            } catch (IOException var3x) {
               return -1;
            }
         });
         return var1;
      }
   }

   @Nullable
   protected MappingFile apa() {
      LOGGER.info("Loading mapping files from asset {}", this.aSM);

      try {
         label209: {
            CloseableHttpResponse var1 = x.bAs().execute(new HttpGet("https://assets.badlion.net/mappings/" + this.aSM));
            Throwable var2 = null;

            MappingFile var4;
            try {
               int var3 = var1.getStatusLine().getStatusCode();
               if (var3 != 200 || var1.getEntity().getContentType() == null) {
                  break label209;
               }

               var4 = (MappingFile)db.iR.fromJson(EntityUtils.toString(var1.getEntity()), MappingFile.class);
            } catch (Throwable var36) {
               var2 = var36;
               throw var36;
            } finally {
               if (var1 != null) {
                  if (var2 != null) {
                     try {
                        var1.close();
                     } catch (Throwable var33) {
                        var2.addSuppressed(var33);
                     }
                  } else {
                     var1.close();
                  }
               }
            }

            return var4;
         }
      } catch (IOException var38) {
         LOGGER.info("Failed to download mapping for {}", this.aSM, var38);
      }

      LOGGER.info("Falling back to local mapping file");
      InputStream var39 = x.getResourceAsStream("blc/mapping/" + this.aSM);
      if (var39 != null) {
         try (BufferedReader var40 = x.j(var39)) {
            return (MappingFile)db.iR.fromJson(var40, MappingFile.class);
         } catch (IOException var35) {
            LOGGER.info("Failed to load local mappings", var35);
         }
      }

      return null;
   }
}
