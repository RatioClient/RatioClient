package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;

@aBN
public class akw {
   private List<aky> recentDragons = new LinkedList<>();
   private Map<akz, Integer> dragonsSince = new EnumMap<>(akz.class);
   private int eyesPlaced = 0;

   public List<aky> aIA() {
      return this.recentDragons;
   }

   public Map<akz, Integer> aIB() {
      return this.dragonsSince;
   }

   public int aIC() {
      return this.eyesPlaced;
   }

   public void fu(int var1) {
      this.eyesPlaced = var1;
   }
}
