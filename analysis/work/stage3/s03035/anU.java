package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.List;
import java.util.Map;

@aBN
public class anU {
   public List<anU.a> allProfiles;

   @aBN
   public static class a {
      public String profileId;
      public JsonObject communityUpgrades;
      public JsonObject thePlayer;
      public Map<String, anU.b> members;
      public String gameMode;
      public JsonObject banking;
      public String cuteName;
      public boolean selected;
   }

   @aBN
   public static class b {
      public String playerId;
      public boolean exMember;
   }
}
