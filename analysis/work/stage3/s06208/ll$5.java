package mc;
import mc.io.netty.channel.Channel;
import mc.io.netty.channel.ChannelInitializer;
import net.badlion.a.aM;

class ll$5 extends ChannelInitializer<Channel> {
   ll$5(ll var1) {
      this.this$0 = var1;
   }

   protected void initChannel(Channel var1) {
      ek var2 = new ek(fg.a);
      var2.a(new lk(ll.b(this.this$0), var2));
      ll.a(this.this$0).add(var2);
      var1.pipeline().addLast("replay_server_reader", new aM("server")).addLast("packet_handler", var2);
   }
}
