package net.badlion.a;
import mc.*;

final class S implements Runnable {
   S(axh var1) {
      this.dW = var1;
   }

   @Override
   public void run() {
      while (this.dW.reconnectCounter.get() > 0) {
         if (this.dW.cancelled) {
            return;
         }

         this.dW.reconnectButton.j = this.dW.getButtonText();
         this.dW.reconnectCounter.decrementAndGet();

         try {
            Thread.sleep(1000L);
         } catch (InterruptedException var2) {
            this.dW.cancelled = true;
            var2.printStackTrace();
         }
      }

      if (!this.dW.cancelled) {
         db.minecraft.q(new T(this));
      }
   }
}
