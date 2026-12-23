package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Map;

@aBN
public class aiC {
   public boolean success;
   public Map<String, aiC.b> data;

   @aBN
   public static class a {
      public double runeCraftingExp;
      public double combatExp;
      public double miningExp;
      public double alchemyExp;
      public double farmingExp;
      public double tamingExp;
      public double enchantingExp;
      public double fishingExp;
      public double foragingExp;
      public double carpentryExp;
   }

   @aBN
   public static class b {
      public double petMilestoneOresMined;
      public double petMilestoneSeaCreaturesKilled;
      public List<aiC.c> slayerBosses;
      public aiC.a skillProgress;
   }

   @aBN
   public static class c {
      public String name;
      public List<aiC.d> stats;
   }

   @aBN
   public static class d {
      public int tier;
      public double value;
   }
}
