package mc;
import com.google.common.util.concurrent.ThreadFactoryBuilder;
import io.netty.channel.local.LocalEventLoopGroup;
import net.badlion.clientcommon.util.ax;

final class ek$3 extends no<LocalEventLoopGroup> {
   protected LocalEventLoopGroup a() {
      return new LocalEventLoopGroup(
         1, new ThreadFactoryBuilder().setThreadFactory(new ax()).setNameFormat("Netty Local Client IO #%d").setDaemon(true).build()
      );
   }

   protected LocalEventLoopGroup b() {
      return this.a();
   }
}
