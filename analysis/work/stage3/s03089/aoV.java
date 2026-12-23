package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.Map;

public class aoV {
   @aBP
   private Map<aoU, Integer> slayerKills = new EnumMap<>(aoU.class);
   @aBP
   private Map<ast, Integer> slayerDrops = new EnumMap<>(ast.class);
   @aBP
   private aoU lastKilledBoss;

   public Map<aoU, Integer> aSp() {
      return this.slayerKills;
   }

   public Map<ast, Integer> aSq() {
      return this.slayerDrops;
   }

   public aoU aSr() {
      return this.lastKilledBoss;
   }

   public void a(aoU var1) {
      this.lastKilledBoss = var1;
   }
}
