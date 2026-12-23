package net.badlion.a;
import mc.*;

import com.google.common.base.Preconditions;

public final class ahk implements ahg {
   private final int bfi;
   private volatile ahE bfm;
   private boolean bfh;

   public static ahk b(ahE var0) {
      return new ahk(var0.aAW().getPaths().indexOf(var0));
   }

   ahk(int var1) {
      this.bfi = var1;
   }

   @Override
   public void a(ahH var1) {
      Preconditions.checkState(!this.bfh, "Already applied!");
      this.bfm = var1.getPaths().remove(this.bfi);
      this.bfh = true;
   }

   @Override
   public void b(ahH var1) {
      Preconditions.checkState(this.bfh, "Not yet applied!");
      var1.getPaths().add(this.bfi, this.bfm);
      this.bfh = false;
   }
}
