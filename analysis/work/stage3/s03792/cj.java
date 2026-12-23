package net.badlion.a;
import mc.*;

public class cj<H extends ep> implements Runnable {
   private final ff<H> fd;
   private final H gW;

   public cj(ff<H> var1, H var2) {
      this.fd = var1;
      this.gW = (H)var2;
   }

   @Override
   public void run() {
      this.fd.a(this.gW);
   }
}
