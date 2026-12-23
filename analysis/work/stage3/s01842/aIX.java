package net.badlion.a;
import mc.*;

import com.google.gson.JsonArray;
import java.util.ArrayList;
import java.util.List;

@aBN
public class aIX {
   public boolean success;
   public aIX.a data = new aIX.a();

   @aBN
   public static class a {
      public List<aIX.d> profiles = new ArrayList<>();
   }

   @aBN
   public static class b {
      public String effect;
      public Integer level;
      public JsonArray modifiers;
      public Integer ticksRemaining;
      public Boolean infinite;
   }

   @aBN
   public static class c {
      public List<aIX.b> activePotionEffects = new ArrayList<>();
      public List<aIX.b> disabledPotionEffects = new ArrayList<>();
      public List<aIX.b> pausedPotionEffects = new ArrayList<>();
   }

   @aBN
   public static class d {
      public String profileId;
      public String cuteName;
      public boolean selected;
      public aIX.c self;
   }
}
