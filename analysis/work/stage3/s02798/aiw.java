package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;

@aBN
public class aiw {
   public boolean success = false;
   public aiw.b data = new aiw.b();

   public static class a {
      public List<Xl> lore = null;
      public float width = 0.0F;
   }

   @aBN
   public static class b {
      public int id = 0;
      public boolean isBingoActive = false;
      public int points = 0;
      public List<aiw.c> goals = new ArrayList<>();
   }

   @aBN
   public static class c {
      public String name = "";
      public String lore = "";
      public List<Double> tiers = new ArrayList<>();
      public double progress = 0.0;
      public boolean unlocked = false;
      public transient aiw.a cached = new aiw.a();
   }
}
