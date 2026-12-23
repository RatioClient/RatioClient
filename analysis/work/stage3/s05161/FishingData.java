package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.aBN;
import net.badlion.a.aBP;
import net.badlion.a.aoz;

@aBN
public class FishingData {
   private final Map<FishingData.Event, FishingData.a> detailedFishingData = new HashMap<>();
   private double lastSessionXpGain = 0.0;

   public FishingData.a a(FishingData.Event var1) {
      FishingData.a var2 = this.detailedFishingData.get(var1);
      if (var2 == null) {
         this.detailedFishingData.put(var1, var2 = new FishingData.a(var1));
      }

      return var2;
   }

   public double aNV() {
      return this.lastSessionXpGain;
   }

   public void P(double var1) {
      if (var1 > 0.0) {
         this.lastSessionXpGain = var1;
      }
   }

   @aBP
   public static enum Event {
      NORMAL(LC.cW("Normal"), WY.AQUA),
      OASIS(LC.cW("Oasis"), WY.AQUA),
      FESTIVAL(LC.cW("Festival"), WY.GOLD),
      SPOOKY(LC.cW("Spooky"), WY.DARK_GRAY),
      WINTER(LC.cW("Winter"), WY.AQUA),
      CRYSTAL_HOLLOWS(LC.cW("Crystal Hollows"), WY.RED),
      CRIMSON_ISLE(LC.cW("Crimson Isle"), WY.RED);

      private final String name;
      private final WY color;
      private final List<aoz> seaCreatures = new ArrayList<>();

      private Event(String var3, WY var4) {
         this.name = var3;
         this.color = var4;
      }

      public final String getName() {
         return LC.translate(this.name);
      }

      public WY getColor() {
         return this.color;
      }

      public List<aoz> getSeaCreatures() {
         return this.seaCreatures;
      }
   }

   @aBN
   public static class a {
      private final FishingData.Event type;
      private final Map<String, Integer> seaCreaturesCaught = new HashMap<>();
      private int creaturesCaught = 0;
      private int fishingMilestones = 0;
      private int goodCatches = 0;
      private int greatCatches = 0;
      private long timeSinceLastBoss = 0L;
      private int creaturesSinceLastBoss = 0;

      public a(FishingData.Event var1) {
         this.type = var1;
      }

      public int aNW() {
         return this.creaturesCaught;
      }

      public void fD(int var1) {
         this.creaturesCaught = var1;
         this.creaturesSinceLastBoss++;
      }

      public int aNX() {
         return this.fishingMilestones;
      }

      public void fE(int var1) {
         this.fishingMilestones = var1;
      }

      public int aNY() {
         return this.goodCatches;
      }

      public void fF(int var1) {
         this.goodCatches = var1;
      }

      public int aNZ() {
         return this.greatCatches;
      }

      public void fG(int var1) {
         this.greatCatches = var1;
      }

      public Integer a(aoz var1) {
         Integer var2 = this.seaCreaturesCaught.get(var1.getName());
         if (var2 == null) {
            this.seaCreaturesCaught.put(var1.getName(), var2 = 0);
         }

         return var2;
      }

      public void b(aoz var1) {
         Integer var2 = this.seaCreaturesCaught.get(var1.getName());
         if (var2 == null) {
            this.seaCreaturesCaught.put(var1.getName(), 1);
         } else {
            this.seaCreaturesCaught.put(var1.getName(), this.seaCreaturesCaught.get(var1.getName()) + 1);
         }
      }

      public long aOa() {
         return this.timeSinceLastBoss;
      }

      public void Q(long var1) {
         this.timeSinceLastBoss = var1;
      }

      public int aOb() {
         return this.creaturesSinceLastBoss;
      }

      public void fH(int var1) {
         this.creaturesSinceLastBoss = var1;
      }
   }
}
