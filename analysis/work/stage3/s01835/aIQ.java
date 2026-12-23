package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@aBN
public class aIQ {
   public boolean success = false;
   public aIQ.b data = new aIQ.b();

   @aBN
   public static class a {
      public String name = null;
      public List<String> lore = null;
   }

   @aBN
   public static class b {
      public boolean found = false;
      public int currentLevel = 0;
      public int totalSecrets = 0;
      public List<aIQ.a> currentArmor = new ArrayList<>();
      public boolean hasWitherSword = false;
      public String witherSword = "";
      public boolean hasJuju = false;
      public boolean hasTerminator = false;
      public List<String> witherSwordLore = new ArrayList<>();
      public List<String> jujuLore = new ArrayList<>();
      public List<String> terminatorLore = new ArrayList<>();
      public Map<String, Double> floorCompletions = new HashMap<>();
      public Map<String, Double> fastestTimes = new HashMap<>();
   }
}
