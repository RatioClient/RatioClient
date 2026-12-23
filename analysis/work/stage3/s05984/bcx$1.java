package mc;
import mc.io.netty.util.concurrent.Future;
import mc.io.netty.util.concurrent.GenericFutureListener;
import javax.crypto.SecretKey;

class bcx$1 implements GenericFutureListener<Future<? super Void>> {
   bcx$1(bcx var1, SecretKey var2) {
      this.this$0 = var1;
      this.val$secretkey = var2;
   }

   public void operationComplete(Future<? super Void> var1) {
      bcx.a(this.this$0).a(this.val$secretkey);
   }
}
