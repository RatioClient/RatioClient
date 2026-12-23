package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.regex.Pattern;
import net.badlion.clientcommon.util.Pair;

public class aMj {
   private static final Pattern cQl = Pattern.compile("(\\d|\\))-(\\d|\\()");
   public static final aMo<aMj> cNx = new aMk();
   public final List<Pair<Integer, Integer>> ranges = new ArrayList<>();

   public aMj() {
   }

   public aMj(int var1, int var2) {
      this.ranges.add(Pair.of(var1, var2));
   }

   public boolean aa(int var1) {
      for (Pair var3 : this.ranges) {
         if (var1 >= (Integer)var3.getA() && var1 <= (Integer)var3.getB()) {
            return true;
         }
      }

      return false;
   }

   public boolean ch(int var1, int var2) {
      for (Pair var4 : this.ranges) {
         if (var1 >= (Integer)var4.getA() && var1 <= (Integer)var4.getB()) {
            return true;
         }

         if (var2 >= (Integer)var4.getA() && var2 <= (Integer)var4.getB()) {
            return true;
         }

         if (var1 < (Integer)var4.getA() && var2 > (Integer)var4.getB()) {
            return true;
         }
      }

      return false;
   }
}
