package net.badlion.a;
import mc.*;

class uF implements At.a {
   uF(uB var1) {
      this.Pq = var1;
   }

   @Override
   public void onClick() {
      this.Pq.close(true);
      if (!this.Pq.PU) {
         this.Pq.xa();
      }
   }
}
