package net.badlion.a;
import mc.*;

import com.google.common.base.Preconditions;
import java.util.Arrays;
import java.util.List;
import java.util.ListIterator;

public class ahh implements ahg {
   private final List<ahg> bfj;
   private boolean bfh;

   public static ahh a(ahg... var0) {
      return new ahh(Arrays.asList(var0), false);
   }

   public static ahh b(ahg... var0) {
      return new ahh(Arrays.asList(var0), true);
   }

   ahh(List<ahg> var1, boolean var2) {
      this.bfj = var1;
      this.bfh = var2;
   }

   @Override
   public void a(ahH var1) {
      Preconditions.checkState(!this.bfh, "Already applied!");

      for (ahg var3 : this.bfj) {
         var3.a(var1);
      }

      this.bfh = true;
   }

   @Override
   public void b(ahH var1) {
      Preconditions.checkState(this.bfh, "Not yet applied!");
      ListIterator var2 = this.bfj.listIterator(this.bfj.size());

      while (var2.hasPrevious()) {
         ((ahg)var2.previous()).b(var1);
      }

      this.bfh = false;
   }
}
