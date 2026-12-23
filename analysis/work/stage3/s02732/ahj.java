package net.badlion.a;
import mc.*;

import com.google.common.base.Preconditions;
import com.google.common.base.Predicates;
import com.google.common.collect.Iterables;

public final class ahj implements ahg {
   private final int bfi;
   private final int index;
   private volatile ahD bfk;
   private volatile ahy bfl;
   private boolean bfh;

   public static ahj c(ahE var0, ahD var1) {
      return new ahj(var0.aAW().getPaths().indexOf(var0), Iterables.indexOf(var0.aAX(), Predicates.equalTo(var1)));
   }

   ahj(int var1, int var2) {
      this.bfi = var1;
      this.index = var2;
   }

   @Override
   public void a(ahH var1) {
      Preconditions.checkState(!this.bfh, "Already applied!");
      ahE var2 = var1.getPaths().get(this.bfi);
      if (!var2.aAY().isEmpty()) {
         if (this.index == var2.aAY().size()) {
            this.bfl = ((ahG)Iterables.get(var2.aAY(), this.index - 1)).aBd();
         } else {
            this.bfl = ((ahG)Iterables.get(var2.aAY(), this.index)).aBd();
         }
      }

      var2.a(this.bfk = (ahD)Iterables.get(var2.aAX(), this.index), true);
      this.bfh = true;
   }

   @Override
   public void b(ahH var1) {
      Preconditions.checkState(this.bfh, "Not yet applied!");
      ahE var2 = var1.getPaths().get(this.bfi);
      var2.b(this.bfk);
      if (this.bfl != null) {
         if (this.index == var2.aAY().size()) {
            ((ahG)Iterables.get(var2.aAY(), this.index - 1)).b(this.bfl);
         } else {
            ((ahG)Iterables.get(var2.aAY(), this.index)).b(this.bfl);
         }
      }

      this.bfh = false;
   }

   public int getIndex() {
      return this.index;
   }
}
