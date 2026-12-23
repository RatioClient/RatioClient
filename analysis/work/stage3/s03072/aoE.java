package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;

@aBN
public class aoE {
   private akG dungeonStats = new akG();
   private FishingData fishingStats = new FishingData();
   private anm mythologicalStats = new anm();
   private DwarvenMinesData dwarvenMinesData = new DwarvenMinesData();
   private transient akG sessionDungeonStats;
   private transient FishingData sessionFishingStats;
   private transient anm sessionMythologicalStats;
   private transient DwarvenMinesData sessionDwarvenMinesData;

   public akG aRO() {
      if (this.dungeonStats == null) {
         this.dungeonStats = new akG();
      }

      return this.dungeonStats;
   }

   public FishingData aRP() {
      if (this.fishingStats == null) {
         this.fishingStats = new FishingData();
      }

      return this.fishingStats;
   }

   public anm aRQ() {
      if (this.mythologicalStats == null) {
         this.mythologicalStats = new anm();
      }

      return this.mythologicalStats;
   }

   public DwarvenMinesData aRR() {
      if (this.dwarvenMinesData == null) {
         this.dwarvenMinesData = new DwarvenMinesData();
      }

      return this.dwarvenMinesData;
   }

   public akG fJ(boolean var1) {
      if (var1) {
         return this.sessionDungeonStats == null ? (this.sessionDungeonStats = new akG()) : this.sessionDungeonStats;
      } else {
         return this.aRO();
      }
   }

   public FishingData fK(boolean var1) {
      if (var1) {
         return this.sessionFishingStats == null ? (this.sessionFishingStats = new FishingData()) : this.sessionFishingStats;
      } else {
         return this.aRP();
      }
   }

   public anm fL(boolean var1) {
      if (var1) {
         return this.sessionMythologicalStats == null ? (this.sessionMythologicalStats = new anm()) : this.sessionMythologicalStats;
      } else {
         return this.aRQ();
      }
   }

   public DwarvenMinesData fM(boolean var1) {
      if (var1) {
         return this.sessionDwarvenMinesData == null ? (this.sessionDwarvenMinesData = new DwarvenMinesData()) : this.sessionDwarvenMinesData;
      } else {
         return this.aRR();
      }
   }

   public void aRS() {
      this.sessionMythologicalStats = new anm();
      this.sessionDungeonStats = new akG();
      this.sessionFishingStats = new FishingData();
      this.sessionDwarvenMinesData = new DwarvenMinesData();
   }

   public static aoE aRT() {
      return ais.bhq.aFe().aFf().ir(ais.bhA.getProfileName());
   }
}
