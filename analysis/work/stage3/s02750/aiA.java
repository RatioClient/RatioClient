package net.badlion.a;
import mc.*;

import com.google.gson.annotations.SerializedName;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@aBN
public class aiA {
   public boolean success;
   public Map<String, aiA.b> members;

   @aBN
   public static class a {
      @SerializedName("donated_time")
      public long donatedTime;
      @SerializedName("featured_slot")
      public String featuredSlot;
      public aIR.l items;
      public boolean borrowing;
   }

   @aBN
   public static class b {
      public long value;
      public boolean appraisal;
      public Map<String, aiA.a> items = new HashMap<>();
      public List<aiA.a> special = new ArrayList<>();
      public transient double skyhelperMuseumNw;
      public transient double averageMuseumNw;
      public transient double binMuseumNw;
   }
}
