package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;

@aBN
public class akG {
   private int witherDoorsOpened = 0;
   private int bloodRoomsOpened = 0;
   private int deaths = 0;
   private int puzzleFails = 0;
   private final Map<akB, akG.a> floorData = new HashMap<>();
   private Map<akI, akH> timers = new HashMap<>();

   public int aJn() {
      return this.witherDoorsOpened;
   }

   public void aJG() {
      this.witherDoorsOpened++;
   }

   public int aJH() {
      return this.bloodRoomsOpened;
   }

   public void aJI() {
      this.bloodRoomsOpened++;
   }

   public int aJJ() {
      return this.deaths;
   }

   public void aJK() {
      this.deaths++;
   }

   public int aJo() {
      return this.puzzleFails;
   }

   public void aJL() {
      this.puzzleFails++;
   }

   public akG.a a(akB var1) {
      akG.a var2 = this.floorData.get(var1);
      if (var2 == null) {
         this.floorData.put(var1, var2 = new akG.a());
      }

      return var2;
   }

   public akH c(akI var1) {
      if (this.timers == null) {
         this.timers = new HashMap<>();
      }

      akH var2 = this.timers.get(var1);
      if (var2 == null) {
         this.timers.put(var1, var2 = new akH());
      }

      return var2;
   }

   @aBN
   public static class a {
      private final Map<ast, Integer> dropCount = new HashMap<>();
      private double coinsSpent;
      private long timeSpent;

      public double aJr() {
         return this.coinsSpent;
      }

      public void I(double var1) {
         this.coinsSpent = var1;
      }

      public long aJM() {
         return this.timeSpent;
      }

      public void K(long var1) {
         this.timeSpent = var1;
      }

      public int a(ast var1) {
         Integer var2 = this.dropCount.get(var1);
         if (var2 == null) {
            this.dropCount.put(var1, var2 = 0);
         }

         return var2;
      }

      public void b(ast var1) {
         Integer var2 = this.dropCount.get(var1);
         if (var2 == null) {
            this.dropCount.put(var1, 1);
         } else {
            this.dropCount.put(var1, var2 + 1);
         }
      }
   }
}
