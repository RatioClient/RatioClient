package net.badlion.clientcommon.mods.importer;
import mc.*;

import com.google.gson.JsonArray;
import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.file.Files;
import java.nio.file.Path;
import java.nio.file.Paths;
import java.util.List;
import java.util.Map;
import net.badlion.a.No;
import net.badlion.a.YB;
import net.badlion.a.YC;
import net.badlion.a.Yl;
import net.badlion.a.Yq;
import net.badlion.a.db;
import net.badlion.a.f;
import net.badlion.a.l;
import net.badlion.clientcommon.mods.render.bF;
import net.badlion.clientcommon.util.U;
import org.apache.commons.io.FilenameUtils;
import org.apache.commons.lang3.math.NumberUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;
import org.jetbrains.annotations.TestOnly;

public class a extends net.badlion.clientcommon.mods.importer.b {
   private static final Logger LOGGER = LogManager.getLogger(a.class);
   private int aSJ;

   @TestOnly
   public a(YC var1, String var2, String var3, String var4) {
      super(var1, Paths.get(var2), var3, var4);
   }

   public a(YC var1) {
      super(var1, Paths.get(System.getProperty("user.home", "."), ".lunarclient/settings/game/"), "mods.json", "lmapping.json");
   }

   @Override
   public void aoY() {
      if (db.getInstance().fu().gZ() <= 1) {
         MappingFile var1 = this.apa();
         if (var1 != null) {
            List var2 = this.aoZ();
            if (var2.isEmpty()) {
               LOGGER.debug("We didnt find any profiles to import");
            } else {
               int var3 = 0;
               YB var4 = null;

               for (Path var6 : var2) {
                  Yl var7 = this.aSN.aoc();
                  if (var7 != null) {
                     var7.registerMods();
                     if (this.a(var7, var6, var1)) {
                        var4 = var7.getModProfileInfo();
                        var3++;
                     }
                  }
               }

               this.aSN.anX();
               if (var4 != null) {
                  YB var8 = var4;
                  db.minecraft.q(() -> this.aSN.j(var8));
               }

               LOGGER.info("Successfully imported {}", var3);
               JsonObject var9 = new JsonObject();
               var9.addProperty("profiles_imported", var3);
               var9.addProperty("profile_version", this.aSJ);
               db.getInstance().fn().a(No.PROFILES_IMPORTED, var9);
            }
         }
      }
   }

   private boolean a(Yl var1, Path var2, MappingFile var3) {
      YB var4 = var1.getModProfileInfo();

      JsonObject var5;
      try (BufferedReader var6 = Files.newBufferedReader(var2)) {
         var5 = (JsonObject)db.iR.fromJson(var6, JsonObject.class);
      } catch (IOException var38) {
         LOGGER.error("Failed to deserialize their profile into JsonObject", var38);
         return false;
      }

      if (this.a(var3, var5)) {
         return false;
      } else {
         JsonObject var39 = this.aSN.aoq().toJsonTree(var1).getAsJsonObject();
         JsonArray var40 = var39.getAsJsonArray("boxes");
         Map var8 = var3.quadrantMap();
         MappingFile.BoxMapping var9 = var3.boxMapping();
         String var10 = var3.modEnabled();

         for (MappingFile.ModMapping var12 : var3.modMappings()) {
            String var13 = var12.modName().theirs;
            String var14 = var12.modName().ours;
            JsonElement var15 = var5.get(var13);
            JsonElement var16 = var39.get(var14);
            if (var15 != null && var16 != null) {
               JsonObject var17 = var15.getAsJsonObject();
               JsonObject var18 = var16.getAsJsonObject();
               JsonElement var19 = var17.get(var10);
               if (var19 != null) {
                  boolean var20 = var19.getAsBoolean();
                  var18.addProperty("enabled", var20);
               }

               b(var17, var18);
               JsonElement var41 = var17.get(var9.x());
               JsonElement var21 = var17.get(var9.y());
               JsonElement var22 = var17.get(var9.quadrant());
               if (var41 != null && var21 != null && var22 != null && var12.modName().actualName != null) {
                  String var23 = var22.getAsString();
                  l var24 = (l)var8.get(var23);
                  if (var24 == null) {
                     LOGGER.debug("box had an invalid quadrant type {}", var23);
                  }

                  double var25 = var41.getAsDouble();
                  double var27 = var21.getAsDouble();
                  Yq var29 = var1.getModFromName(var12.modName().actualName);
                  this.a(var29, var24, var25, var27, var40);
               }
            }
         }

         return this.a(var39, var4);
      }
   }

   private static void b(JsonObject var0, JsonObject var1) {
      JsonElement var2 = var0.get("options");
      JsonElement var3 = var1.get("graphicModeSettings");
      if (var2 != null && var3 != null) {
         JsonObject var4 = var2.getAsJsonObject();
         JsonObject var5 = var3.getAsJsonObject();
         a(var4, var5, "textColor");
         a(var4, var5, "backgroundColor");
      }
   }

   private static void a(JsonObject var0, JsonObject var1, String var2) {
      JsonElement var3 = var0.get(var2);
      JsonElement var4 = var1.get(var2);
      if (var3 != null && var4 != null) {
         int var5 = var3.getAsJsonObject().get("value").getAsInt();
         U var6 = new U(var5);
         JsonElement var7 = db.iR.toJsonTree(var6);
         JsonObject var8 = var4.getAsJsonObject();
         var8.add("color", var7);
         var8.addProperty("set", true);
      }
   }

   private void a(Yq var1, @Nullable l var2, double var3, double var5, JsonArray var7) {
      if (var1 instanceof bF) {
         f var8 = ((bF)var1).mz();
         if (var2 == null) {
            var2 = var8.getQuadrant();
         }

         var3 = (var3 - var2.getQuadrantX()) / var2.getWidth();
         var5 = (var5 - var2.getQuadrantY()) / var2.getHeight();
         var8.setPosition(var2, (float)var3, (float)var5);
         JsonElement var9 = this.aSN.aoq().toJsonTree(var8, f.class);
         var7.add(var9);
      } else {
         LOGGER.debug("Mod box not supported");
      }
   }

   private boolean a(JsonObject var1, YB var2) {
      String var3 = this.aSN.aoq().toJson(var1);

      try {
         this.aSN.a(new File(this.aSN.aoo(), FilenameUtils.getName(var2.getName() + ".zip")), this.aSN.aoq().toJson(var2), var3);
      } catch (Exception var5) {
         LOGGER.error("Failed to save imported profile {}", var2.getName(), var5);
         return false;
      }

      this.aSN.k(var2);
      LOGGER.info("Imported profile {}", var2.getName());
      return true;
   }

   private boolean a(MappingFile var1, @NotNull JsonObject var2) {
      JsonElement var3 = var2.get("version");
      if (var3 == null) {
         LOGGER.warn("Failed to get version from profile");
         return true;
      } else {
         int var4 = var3.getAsInt();
         if (var4 != NumberUtils.toInt(var1.supportedVersion(), -1)) {
            LOGGER.warn("Mod profile version does not match supported skipping {}", var4);
            return true;
         } else {
            this.aSJ = var4;
            return false;
         }
      }
   }
}
