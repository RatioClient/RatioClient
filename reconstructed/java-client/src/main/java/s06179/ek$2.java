package mc;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.netty.channel.epoll.EpollEventLoopGroup;
import net.badlion.clientcommon.util.ax;

final class ek$2 extends no<EpollEventLoopGroup> {
   protected EpollEventLoopGroup a() {
      return new EpollEventLoopGroup(
         1, new ThreadFactoryBuilder().setThreadFactory(new ax()).setNameFormat("Netty Epoll Client IO #%d").setDaemon(true).build()
      );
   }

   protected EpollEventLoopGroup b() {
      return this.a();
   }
}
