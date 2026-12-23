package net.badlion.a;
import mc.*;

import com.google.common.collect.Lists;
import java.util.List;

public abstract class bN extends bfh {
   protected List<bS> gD = Lists.newArrayListWithCapacity(17424);

   @Override
   public void a(double var1, double var3, double var5) {
      super.a(var1, var3, var5);
      this.gD.clear();
   }

   public void a(bS var1) {
      this.gD.add(var1);
   }

   public abstract void ee();
}
