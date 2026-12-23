package mc;
import mc.io.netty.util.concurrent.Future;
import mc.io.netty.util.concurrent.GenericFutureListener;

class ll$7 implements GenericFutureListener<Future<? super Void>> {
   ll$7(ll var1, ek var2, ff var3, fa var4) {
      this.this$0 = var1;
      this.val$networkmanager = var2;
      this.val$packet = var3;
      this.val$chatcomponenttext = var4;
   }

   public void operationComplete(Future<? super Void> var1) {
      this.val$networkmanager.closeChannel(this.val$packet, this.val$chatcomponenttext);
   }
}
