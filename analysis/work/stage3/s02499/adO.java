package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.text.SimpleDateFormat;
import java.util.Date;
import org.apache.commons.io.FilenameUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class adO {
   private static final Logger LOGGER = LogManager.getLogger(adO.class);
   private static final SimpleDateFormat aWp = new SimpleDateFormat("dd-MM-yyyy");
   private static final SimpleDateFormat aWX = new SimpleDateFormat("yyyy-MM-dd");
   private final Path aWY;
   private final Path aWZ;
   private Date aXa;

   public adO() {
      String var1;
      try {
         var1 = db.minecraft.lT().getPlayerUUID().toString();
      } catch (NullPointerException | NumberFormatException var3) {
         LOGGER.info("Failed to load player's AutoTip configuration.");
         if (!(var3 instanceof NullPointerException)) {
            LOGGER.catching(var3);
         }

         var1 = "generic";
      }

      this.aWY = this.fD(db.minecraft.UE().getAbsolutePath() + "/mods/autotip/" + var1);
      this.aWZ = this.fC("stats");
   }

   public void auq() {
      if (!Files.exists(this.aWZ)) {
         Files.createDirectories(this.aWZ);
      }
   }

   public Path aur() {
      return this.aWZ;
   }

   public boolean exists(String var1) {
      return Files.exists(this.fC(var1));
   }

   public void delete(String var1) {
      this.delete(this.fC(var1));
   }

   public void delete(File var1) {
      this.delete(var1.toPath());
   }

   public void delete(Path var1) {
      try {
         Files.delete(var1);
      } catch (IOException var3) {
         aaN.LOGGER.error("Could not delete file " + var1);
      }
   }

   public File j(Date var1) {
      return this.a(this.aWZ, aWp.format(var1) + ".at");
   }

   public File k(Date var1) {
      return this.a(this.aWZ, aWX.format(var1) + ".at");
   }

   public Date aus() {
      if (this.aXa != null) {
         return this.aXa;
      } else {
         File[] var1 = this.aur().toFile().listFiles();
         if (var1 != null) {
            for (File var5 : var1) {
               Path var6 = var5.toPath();
               Date var7 = this.a(var6);
               if (var7 != null) {
                  return this.aXa = var7;
               }
            }
         }

         return this.aXa = adN.aup();
      }
   }

   private Date a(Path var1) {
      String var2 = FilenameUtils.getBaseName(var1.getFileName().toString());

      try {
         return new Date(var2);
      } catch (IllegalArgumentException var4) {
         return null;
      }
   }

   public File fB(String var1) {
      return this.fC(var1).toFile();
   }

   public Path fC(String var1) {
      return this.b(this.aWY, var1);
   }

   private File a(Path var1, String var2) {
      return this.b(var1, var2).toFile();
   }

   private Path b(Path var1, String var2) {
      return var1.resolve(this.fE(var2));
   }

   private Path fD(String var1) {
      return Paths.get(this.fE(var1));
   }

   private String fE(String var1) {
      return var1.replaceAll("///", File.separator);
   }
}
