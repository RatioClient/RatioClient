package mc;
import mc.io.netty.channel.Channel;
import mc.io.netty.channel.ChannelInitializer;
import net.badlion.a.aM;

final class ek$6 extends ChannelInitializer<Channel> {
   ek$6(ek var1) {
      this.val$networkmanager = var1;
   }

   protected void initChannel(Channel var1) {
      var1.pipeline().addLast("replay_client_reader", new aM("client")).addLast("packet_handler", this.val$networkmanager);
   }
}
