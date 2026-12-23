package net.badlion.a;
import mc.*;

import com.google.common.collect.BiMap;
import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@aBN
public class ajG {
   public List<String> weapons = new ArrayList<>();
   public List<String> armor = new ArrayList<>();
   public List<String> rarities = new ArrayList<>();
   public List<String> special = new ArrayList<>();
   @SerializedName("armor_to_id")
   public Map<String, String> armorToId = new HashMap<>();
   public Map<String, String> children = new HashMap<>();
   public transient BiMap<String, String> parent = null;
   @SerializedName("max_values")
   public ajG.a maxValues = new ajG.a();

   @aBN
   public static class a {
      public int total;
      public int weapons;
      public int armor;
      public int rarities;
      public int special;
   }
}
