package mc;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.netty.channel.nio.NioEventLoopGroup;
import net.badlion.clientcommon.util.ax;

final class ek$1 extends no<NioEventLoopGroup> {
   protected NioEventLoopGroup a() {
      return new NioEventLoopGroup(1, new ThreadFactoryBuilder().setThreadFactory(new ax()).setNameFormat("Netty Client IO #%d").setDaemon(true).build());
   }

   protected NioEventLoopGroup b() {
      return this.a();
   }
}
