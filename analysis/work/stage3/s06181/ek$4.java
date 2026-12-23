package mc;
import mc.io.netty.channel.ChannelFuture;
import mc.io.netty.channel.ChannelFutureListener;
import mc.io.netty.util.concurrent.GenericFutureListener;

class ek$4 implements Runnable {
   ek$4(ek var1, el var2, el var3, ff var4, GenericFutureListener[] var5) {
      this.this$0 = var1;
      this.val$enumconnectionstate = var2;
      this.val$enumconnectionstate1 = var3;
      this.val$inPacket = var4;
      this.val$futureListeners = var5;
   }

   @Override
   public void run() {
      if (this.val$enumconnectionstate != this.val$enumconnectionstate1) {
         this.this$0.a(this.val$enumconnectionstate);
      }

      ChannelFuture var1 = this.this$0.k.writeAndFlush(this.val$inPacket);
      if (this.val$futureListeners != null) {
         var1.addListeners(this.val$futureListeners);
      }

      var1.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
   }
}
