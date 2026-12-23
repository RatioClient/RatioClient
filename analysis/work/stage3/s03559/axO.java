package net.badlion.a;
import mc.*;

import java.math.RoundingMode;
import java.text.DecimalFormat;
import java.util.Locale;

public class axO {
   public static final double cnd = Double.MIN_VALUE;
   public static final double cne = Double.MAX_VALUE;
   private static final DecimalFormat cnf = new DecimalFormat("###.##");
   private double x = Double.MIN_VALUE;
   private double y = Double.MIN_VALUE;
   private double z = Double.MIN_VALUE;
   private final int start;
   private int cng = -1;

   axO(int var1) {
      this.start = var1;
   }

   axO(int var1, int var2) {
      this.start = var1;
      this.cng = var2;
   }

   boolean aa(String var1, String var2) {
      double var3;
      try {
         var3 = Double.parseDouble(var2);
      } catch (Exception var7) {
         var3 = Double.MAX_VALUE;
      }

      String var5 = var1.toLowerCase(Locale.ROOT);
      switch (var5) {
         case "x":
            if (this.x != Double.MIN_VALUE) {
               return false;
            }

            this.x = var3;
            break;
         case "y":
            if (this.y != Double.MIN_VALUE) {
               return false;
            }

            this.y = var3;
            break;
         case "z":
            if (this.z != Double.MIN_VALUE) {
               return false;
            }

            this.z = var3;
      }

      return true;
   }

   boolean isComplete() {
      return this.x != Double.MIN_VALUE && this.y != Double.MIN_VALUE && this.z != Double.MIN_VALUE;
   }

   boolean validate() {
      if (this.y == Double.MIN_VALUE) {
         this.y = (int)db.minecraft.UP().lP();
      }

      return this.x != Double.MAX_VALUE && this.y != Double.MAX_VALUE && this.z != Double.MAX_VALUE && this.x != Double.MIN_VALUE && this.z != Double.MIN_VALUE;
   }

   @Override
   public String toString() {
      String var1 = this.x != Double.MIN_VALUE && this.x != Double.MAX_VALUE ? "x: " + cnf.format(this.x) + ", " : "";
      String var2 = this.y != Double.MIN_VALUE && this.y != Double.MAX_VALUE ? "y: " + cnf.format(this.y) + ", " : "";
      String var3 = this.z != Double.MIN_VALUE && this.z != Double.MAX_VALUE ? "z: " + cnf.format(this.z) + ", " : "";
      String var4 = var1 + var2 + var3;
      return var4.substring(0, var4.length() - 2);
   }

   public double getX() {
      return this.x;
   }

   public double getY() {
      return this.y;
   }

   public double lg() {
      return this.z;
   }

   int blW() {
      return this.start;
   }

   int blX() {
      return this.cng;
   }

   void hu(int var1) {
      this.cng = var1;
   }

   static {
      cnf.setRoundingMode(RoundingMode.HALF_UP);
   }
}
