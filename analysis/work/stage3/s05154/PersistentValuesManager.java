package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.File;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.UUID;
import java.util.concurrent.Semaphore;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.ais;
import net.badlion.a.aoC;
import net.badlion.a.aoV;
import net.badlion.a.aqF;
import net.badlion.a.asl;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class PersistentValuesManager {
   private static final Logger LOGGER = LogManager.getLogger(PersistentValuesManager.class);
   private final File file;
   private PersistentValuesManager.a bls;
   private transient boolean blt;
   private transient Semaphore blu = new Semaphore(1);

   public PersistentValuesManager() {
      this.file = new File(db.minecraft.UE() + "/config", "skyblockaddons_persistent.cfg");
      this.load();
   }

   private void load() {
      if (this.file.isFile()) {
         PersistentValuesManager.a var1 = null;

         try (BufferedReader var2 = net.badlion.clientcommon.util.x.w(this.file)) {
            var1 = (PersistentValuesManager.a)db.iR.fromJson(var2, PersistentValuesManager.a.class);
         } catch (Exception var15) {
            LOGGER.error("Failed to load SkyblockAddons persistent values : " + var15.getMessage(), var15);
         }

         if (var1 == null) {
            var1 = new PersistentValuesManager.a();
         }

         this.bls = var1;
      } else {
         this.bls = new PersistentValuesManager.a();
      }
   }

   public void save() {
      if (!db.minecraft.isMainThread()) {
         db.jp.m(this::save);
      } else if (!this.blu.tryAcquire()) {
         this.blt = true;
      } else {
         this.blt = false;
         String var1 = db.iR.toJson(this.bls);
         db.jp.l(() -> {
            try {
               this.gK(var1);
            } finally {
               this.blu.release();
            }

            db.jp.m(() -> {
               if (this.blt) {
                  this.save();
               }
            });
         });
      }
   }

   public void aFd() {
      try {
         this.blu.acquire();
      } catch (InterruptedException var6) {
         return;
      }

      this.blt = false;

      try {
         this.gK(db.iR.toJson(this.bls));
      } finally {
         this.blu.release();
      }
   }

   private void gK(String var1) {
      File var2 = this.file.getParentFile();
      if (!var2.isDirectory() && !var2.mkdirs()) {
         LOGGER.error("Failed to create SkyblockAddons persistent values directory : " + this.file.getAbsolutePath());
      } else {
         try (BufferedWriter var3 = net.badlion.clientcommon.util.x.v(this.file)) {
            var3.write(var1);
         } catch (Exception var16) {
            LOGGER.error("Failed to save SkyblockAddons persistent values : " + var16.getMessage(), var16);
         }
      }
   }

   public PersistentValuesManager.a aFe() {
      return this.bls;
   }

   @aBP
   @aBN
   public static class SkyblockProfileKey {
      private final UUID playerUUID;
      private final String profileName;

      public SkyblockProfileKey(UUID var1, String var2) {
         this.playerUUID = var1;
         this.profileName = var2;
      }

      private static PersistentValuesManager.SkyblockProfileKey getCurrentKey() {
         UUID var0 = db.minecraft.lT().getPlayerUUID();
         String var1 = ais.bhA.getProfileName();
         return new PersistentValuesManager.SkyblockProfileKey(var0, var1);
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof PersistentValuesManager.SkyblockProfileKey)) {
            return false;
         } else {
            PersistentValuesManager.SkyblockProfileKey var2 = (PersistentValuesManager.SkyblockProfileKey)var1;
            return Objects.equals(this.playerUUID, var2.playerUUID) && Objects.equals(this.profileName, var2.profileName);
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(this.playerUUID, this.profileName);
      }
   }

   @aBN
   public static class a {
      public int kills;
      public int totalKills;
      public int summoningEyeCount;
      private Map<UUID, PersistentValuesManager.b> zealotKillsMap = new HashMap<>();
      private final Map<PersistentValuesManager.SkyblockProfileKey, PersistentValuesManager.b> zealotKillsMapNew = new HashMap<>();
      private Map<PersistentValuesManager.SkyblockProfileKey, Map<asl, Integer>> essenceCounts = new HashMap<>();
      public aoV slayerData = new aoV();
      public net.badlion.a.akw dragonTracker = new net.badlion.a.akw();
      public Map<UUID, aoC> skyblockSkillsToUUID = new HashMap<>();
      public Map<String, Integer> swordKillsTracker = new HashMap<>();
      public int oresMined = 0;
      public int seaCreaturesKilled = 0;
      public int greenJerryBoxes = 0;
      public int blueJerryBoxes = 0;
      public int purpleJerryBoxes = 0;
      public int goldenJerryBoxes = 0;
      public long lastJerryBoxTime = 0L;
      public Map<String, List<aqF>> storageGuiInventories = new HashMap<>();

      public aoC y(UUID var1) {
         aoC var2 = this.skyblockSkillsToUUID.get(var1);
         if (var2 == null) {
            this.skyblockSkillsToUUID.put(var1, var2 = new aoC());
         }

         return var2;
      }

      public aoC aFf() {
         return this.y(db.minecraft.lT().getPlayerUUID());
      }

      public PersistentValuesManager.b z(UUID var1) {
         PersistentValuesManager.b var2 = this.zealotKillsMap.get(var1);
         PersistentValuesManager.SkyblockProfileKey var3 = PersistentValuesManager.SkyblockProfileKey.getCurrentKey();
         if (var2 != null) {
            this.zealotKillsMapNew.put(var3, var2);
            this.zealotKillsMap.clear();
         }

         return this.zealotKillsMapNew.get(var3);
      }

      public void aFg() {
         this.zealotKillsMap.clear();
         this.zealotKillsMapNew.computeIfPresent(PersistentValuesManager.SkyblockProfileKey.getCurrentKey(), (var0, var1) -> new PersistentValuesManager.b());
      }

      public void a(PersistentValuesManager.b var1) {
         this.zealotKillsMapNew.put(PersistentValuesManager.SkyblockProfileKey.getCurrentKey(), var1);
      }

      public Map<asl, Integer> aFh() {
         PersistentValuesManager.SkyblockProfileKey var1 = PersistentValuesManager.SkyblockProfileKey.getCurrentKey();
         if (this.essenceCounts == null) {
            this.essenceCounts = new HashMap<>();
         }

         return this.essenceCounts.computeIfAbsent(var1, var0 -> new HashMap<>());
      }
   }

   @aBN
   public static class b {
      public int kills = 0;
      public int totalKills = 0;
      public int summoningEyeCount = 0;

      public b() {
      }

      public b(int var1, int var2, int var3) {
         this.kills = var1;
         this.totalKills = var2;
         this.summoningEyeCount = var3;
      }
   }
}
