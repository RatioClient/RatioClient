package net.badlion.a;
import mc.*;

import com.google.gson.annotations.SerializedName;
import java.util.HashMap;
import java.util.Map;

@aBN
public class aIV {
   public boolean success = true;
   public aIV.b data = new aIV.b();

   @aBN
   public static class a {
      public String state = "NOT_FOUND";
      @SerializedName("total_placed")
      public int totalPlaced = 0;
   }

   @aBN
   public static class b {
      public boolean found = false;
      public int currentLevel = 0;
      public double expPercent = 0.0;
      public double currentExperience = 0.0;
      public double requiredExperience = 3000.0;
      public Map<String, Object> treePerks = new HashMap<>();
      public Map<String, aIV.a> crystals = new HashMap<>();
      public aIV.c powder = new aIV.c();
   }

   @aBN
   public static class c {
      public int mithril = 0;
      public int totalMithril = 0;
      public int gemstones = 0;
      public int totalGemstones = 0;
   }
}
