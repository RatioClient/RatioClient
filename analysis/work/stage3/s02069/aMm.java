package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Iterator;
import java.util.List;
import net.badlion.clientcommon.util.Pair;

public class aMm {
   public static final aMo<aMm> cNx = new aMn();
   private final List<Pair<aMj, Boolean>> ranges = new ArrayList<>();

   public boolean ai(float var1, float var2) {
      Iterator var3 = this.ranges.iterator();
      if (var3.hasNext()) {
         Pair var4 = (Pair)var3.next();
         aMj var5 = (aMj)var4.getA();
         boolean var6 = (Boolean)var4.getB();
         int var7 = (int)var1;
         if (var6 && var2 != 0.0F) {
            var7 = (int)(var1 / var2 * 100.0F);
         }

         return var5.aa(var7);
      } else {
         return false;
      }
   }
}
