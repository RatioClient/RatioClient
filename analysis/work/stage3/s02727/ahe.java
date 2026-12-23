package net.badlion.a;
import mc.*;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.Iterables;

public final class ahe implements ahg {
   private final int bfi;
   private final long time;
   private int index;
   private boolean bfh;

   public static ahe d(ahE var0, long var1) {
      return new ahe(var0.aAW().getPaths().indexOf(var0), var1);
   }

   ahe(int var1, long var2) {
      this.bfi = var1;
      this.time = var2;
   }

   @Override
   public void a(ahH var1) {
      Preconditions.checkState(!this.bfh, "Already applied!");
      ahE var2 = var1.getPaths().get(this.bfi);
      ahD var3 = var2.A(this.time);
      this.index = Iterables.indexOf(var2.aAX(), Predicates.equalTo(var3));
      this.bfh = true;
   }

   @Override
   public void b(ahH var1) {
      Preconditions.checkState(this.bfh, "Not yet applied!");
      ahE var2 = var1.getPaths().get(this.bfi);
      var2.a((ahD)Iterables.get(var2.aAX(), this.index), true);
      this.bfh = false;
   }
}
