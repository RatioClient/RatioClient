package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.ArrayList;
import java.util.List;

public abstract class acC implements Vq.a {
   @Override
   public void i(String[] var1) {
      aaN.aTA.atL().execute(() -> this.k(var1));
   }

   public abstract void k(String[] var1);

   private boolean w(String var1, String var2) {
      return var2.regionMatches(true, 0, var1, 0, var1.length());
   }

   public List<String> a(String[] var1, String... var2) {
      String var3 = var1[var1.length - 1];
      ArrayList var4 = Lists.newArrayList();

      for (String var8 : var2) {
         if (this.w(var3, var8)) {
            var4.add(var8);
         }
      }

      return var4;
   }
}
