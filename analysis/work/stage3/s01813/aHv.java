package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.io.File;
import java.io.IOException;
import java.io.OutputStream;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.UUID;
import java.util.zip.ZipFile;
import org.apache.commons.codec.binary.Base64;
import org.apache.commons.io.FileUtils;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.io.IOUtils;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aHv {
   private static final Logger LOGGER = LogManager.getLogger(aHv.class);

   public void a(aJa var1) {
      aJd var2 = (aJd)db.iR.fromJson(var1.bqI(), aJd.class);
      String var3 = var2.getType();
      switch (var3) {
         case "BROWSE_MOD_PROFILES_RESPONSE":
            this.a((aHC)db.iR.fromJson(var2.bqI(), aHC.class));
            break;
         case "CREATE_MOD_PROFILE_RESPONSE":
            this.a((aHD)db.iR.fromJson(var2.bqI(), aHD.class));
            break;
         case "DELETE_MOD_PROFILE_RESPONSE":
            this.b((aHD)db.iR.fromJson(var2.bqI(), aHD.class));
            break;
         case "DOWNLOAD_MOD_PROFILE_RESPONSE":
            this.c((aHD)db.iR.fromJson(var2.bqI(), aHD.class));
            break;
         case "UPDATE_MOD_PROFILES_RESPONSE":
            this.d((aHD)db.iR.fromJson(var2.bqI(), aHD.class));
      }
   }

   public void a(String var1, List<String> var2, UUID var3, aHx.a var4, int var5, int var6) {
      aHx var7 = new aHx();
      var7.name = var1;
      var7.tags = var2;
      var7.playerId = var3;
      var7.sortOrder = var4;
      var7.offset = var5;
      var7.limit = var6;
      this.g("BROWSE_MOD_PROFILES_REQUEST", var7);
   }

   public void p(YB var1) {
      aHy var2 = new aHy();
      var2.name = var1.getName();
      var2.description = var1.getDescription();
      var2.tags = var1.anF();
      var2.mcVersion = var1.anK() != null ? var1.anK().toFormattedString() : null;
      var2.badlionVersion = var1.anL();
      var2.guiScale = var1.anT();
      var2.imageUrl = var1.anR();

      try {
         File var3 = new File(db.getInstance().getModProfileManager().aoo(), FilenameUtils.getName(var1.getName() + ".zip"));
         byte[] var4 = FileUtils.readFileToByteArray(var3);
         var2.modProfileZipData = new String(Base64.encodeBase64(var4), StandardCharsets.UTF_8);
      } catch (IOException var5) {
         LOGGER.error("Could not encode mod profile zip!", var5);
         return;
      }

      this.g("CREATE_MOD_PROFILE_REQUEST", var2);
   }

   public void q(YB var1) {
      aHB var2 = new aHB();
      var2.profileUuid = var1.anH();
      var2.name = var1.getName();
      var2.description = var1.getDescription();
      var2.tags = var1.anF();
      var2.mcVersion = var1.anK() != null ? var1.anK().toFormattedString() : null;
      var2.badlionVersion = var1.anL();
      var2.guiScale = var1.anT();
      var2.imageUrl = var1.anR();

      try {
         File var3 = new File(db.getInstance().getModProfileManager().aoo(), FilenameUtils.getName(var1.getName() + ".zip"));
         byte[] var4 = FileUtils.readFileToByteArray(var3);
         var2.modProfileZipData = new String(Base64.encodeBase64(var4), StandardCharsets.UTF_8);
      } catch (IOException var5) {
         LOGGER.error("Could not encode mod profile zip!", var5);
         return;
      }

      this.g("UPDATE_MOD_PROFILE_REQUEST", var2);
   }

   public void L(UUID var1) {
      aHz var2 = new aHz();
      var2.profileUuid = var1;
      this.g("DELETE_MOD_PROFILE_REQUEST", var2);
   }

   public void M(UUID var1) {
      aHA var2 = new aHA();
      var2.profileUuid = var1;
      this.g("DOWNLOAD_MOD_PROFILE_REQUEST", var2);
   }

   public void a(YB var1, net.badlion.clientcommon.util.cx<Yl> var2) {
      db.jp.l(() -> {
         YC var2x = db.getInstance().getModProfileManager();
         Path var3 = Paths.get(var2x.aoo().toURI()).resolve(FilenameUtils.getName(var2x.m(var1) + ".zip"));

         try (AutoCloseable var4 = Lr.cR(var3.toFile().getName())) {
            HttpGet var6 = new HttpGet(var1.anQ());
            var6.addHeader("User-Agent", "Badlion Client");
            CloseableHttpResponse var7 = net.badlion.clientcommon.util.x.bAs().execute(var6);
            Throwable var8 = null;

            try (OutputStream var9 = Files.newOutputStream(var3)) {
               IOUtils.copy(var7.getEntity().getContent(), var9);
            } catch (Throwable var90) {
               var8 = var90;
               throw var90;
            } finally {
               if (var7 != null) {
                  if (var8 != null) {
                     try {
                        var7.close();
                     } catch (Throwable var84) {
                        var8.addSuppressed(var84);
                     }
                  } else {
                     var7.close();
                  }
               }
            }

            File var95 = var3.toFile();

            try (ZipFile var96 = new ZipFile(var95)) {
               YB var98 = var2x.a(var95, var96);
               Yl var11 = var2x.a(var96, var98);
               var11.setModProfileInfo(var98);
               var2.update(var11);
            }
         } catch (Exception var94) {
            LOGGER.error("Failed to download mod profile zip!", var94);
            var2.update(null);
         }
      });
   }

   private void a(aHC var1) {
      db.minecraft.q(() -> {
         yQ var2 = db.getInstance().fI();
         yM var3 = var2.r(rM.class);
         if (var3 == null) {
            var3 = var2.r(rP.class);
         }

         if (var3 instanceof rM) {
            rM var4 = (rM)var3;
            var4.vZ().clear();
            var1.modProfileDataList.stream().map(this::a).forEach(var4.vZ()::add);
            var4.qG();
         } else if (var3 instanceof rP) {
            rP var5 = (rP)var3;
            var5.vZ().clear();
            var1.modProfileDataList.stream().map(this::a).forEach(var5.vZ()::add);
            var5.wb();
         }
      });
   }

   private void a(aHD var1) {
      aHH.a var2 = aHH.a.SUCCESS;
      String var3 = LC.b("Successfully uploaded mod profile!");
      if (!var1.success) {
         var2 = aHH.a.ERROR;
         String var4 = var1.error;
         switch (var4) {
            case "PREMIUM_ONLY":
               var3 = LC.b("Only premium users can upload mod profiles!");
               break;
            case "INVALID_PROFILE":
               var3 = LC.b("Rejected mod profile because of invalid name!");
               break;
            case "CENSORED":
               var3 = LC.b("Rejected mod profile because of censored content!");
               break;
            case "INTERNAL_ERROR":
               var3 = LC.b("An internal error occurred uploading this mod profile!");
         }
      }

      db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profiles")).lN(var3).a(var2).byS());
   }

   private void b(aHD var1) {
      aHH.a var2 = aHH.a.SUCCESS;
      String var3 = LC.b("Successfully deleted mod profile!");
      if (!var1.success) {
         var2 = aHH.a.ERROR;
         String var4 = var1.error;
         switch (var4) {
            case "INVALID_USER":
               var3 = LC.b("You can only delete mod profiles created by yourself!");
               break;
            case "INTERNAL_ERROR":
               var3 = LC.b("An internal error occurred uploading this mod profile!");
         }
      }

      db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profiles")).lN(var3).a(var2).byS());
   }

   private void c(aHD var1) {
      if (!var1.success) {
         db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profiles")).lN(LC.b("An internal error occurred uploading this mod profile!")).a(aHH.a.ERROR).byS());
      }
   }

   private void d(aHD var1) {
      aHH.a var2 = aHH.a.SUCCESS;
      String var3 = LC.b("Successfully updated mod profile!");
      if (!var1.success) {
         var2 = aHH.a.ERROR;
         String var4 = var1.error;
         switch (var4) {
            case "PREMIUM_ONLY":
               var3 = LC.b("Only premium users can upload mod profiles!");
               break;
            case "INVALID_PROFILE":
               var3 = LC.b("Rejected mod profile because of invalid name!");
               break;
            case "CENSORED":
               var3 = LC.b("Rejected mod profile because of censored content!");
               break;
            case "INTERNAL_ERROR":
               var3 = LC.b("An internal error occurred uploading this mod profile!");
         }
      }

      db.getInstance().fJ().a(new aHI().lM(LC.b("Mod Profiles")).lN(var3).a(var2).byS());
   }

   private void g(String var1, Object var2) {
      JsonObject var3 = db.iR.toJsonTree(var2).getAsJsonObject();
      aJb var4 = new aJb(db.minecraft.lT().getPlayerUUID(), "mod-profile-service", db.iR.toJsonTree(new aJd(var1, var3)).getAsJsonObject());
      String var5 = db.iR.toJson(var4);
      LOGGER.info("Sending mod profile request: {} - {}", var1, var2);
      db.jp.b(() -> db.getInstance().getWrapper().sendStreamsMessage(var5));
   }

   private YB a(aHw var1) {
      YB var2 = new YB();
      var2.eV(var1.profileUuid.toString());
      var2.setName(var1.name);
      var2.I(var1.tags);
      var2.eT(var1.playerName);
      var2.eX(var1.playerUuid.toString());
      var2.setDescription(var1.description);
      var2.d(var1.createdAt);
      var2.ec(var1.numberOfDownloads);
      var2.fa(var1.imageUrl);
      var2.eZ(var1.modProfileZipUrl);
      var2.a(aBS.fromFormattedString(var1.mcVersion));
      var2.eW(var1.badlionVersion);
      var2.fc(var1.guiScale);
      return var2;
   }
}
