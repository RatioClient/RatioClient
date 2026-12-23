package net.badlion.a;
import mc.*;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.Nullable;

public class anI {
   @SerializedName("pet_rarity_offset")
   public Map<asF, Integer> bBC = new HashMap<>();
   @SerializedName("pet_levels")
   public List<Integer> bBD = new ArrayList<>();
   @SerializedName("custom_pet_leveling")
   public Map<String, anI.a> bBE = new HashMap<>();
   @SerializedName("pet_types")
   public Map<String, String> bBF = new HashMap<>();
   @SerializedName("id_to_display_name")
   public Map<String, String> bBG = new HashMap<>();
   @SerializedName("pet_item_display_name_to_id")
   public Map<String, String> bBH = new HashMap<>();

   public static class a {
      @SerializedName("type")
      @Nullable
      public Integer bBI;
      @SerializedName("max_level")
      @Nullable
      public Integer bBJ;
      @SerializedName("xp_multiplier")
      @Nullable
      public Float bBK;
      @SerializedName("pet_levels")
      @Nullable
      public int[] bBL;
   }
}
