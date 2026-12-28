package mc;
import com.google.common.collect.Lists;
import io.netty.bootstrap.ServerBootstrap;
import io.netty.channel.ServerChannel;
import io.netty.channel.ChannelFuture;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.epoll.Epoll;
import io.netty.channel.epoll.EpollEventLoopGroup;
import io.netty.channel.epoll.EpollServerSocketChannel;
import io.netty.channel.local.LocalAddress;
import io.netty.channel.local.LocalEventLoopGroup;
import io.netty.channel.local.LocalServerChannel;
import io.netty.channel.nio.NioEventLoopGroup;
import io.netty.channel.socket.nio.NioServerSocketChannel;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.minecraft.server.MinecraftServer;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ll {
   private static final Logger e = LogManager.getLogger();
   public static final no<NioEventLoopGroup> a = new ll$1();
   public static final no<EpollEventLoopGroup> b = new ll$2();
   public static final no<LocalEventLoopGroup> c = new ll$3();
   private final MinecraftServer f;
   public volatile boolean d;
   private final List<ChannelFuture> g = Collections.synchronizedList(Lists.newArrayList());
   private final List<ek> h = Collections.synchronizedList(Lists.newArrayList());

   static List a(ll var0) {
      return var0.h;
   }

   static MinecraftServer b(ll var0) {
      return var0.f;
   }

   public ll(MinecraftServer var1) {
      this.f = var1;
      this.d = true;
   }

   public void a(InetAddress var1, int var2) {
      synchronized (this.g) {
         Class<? extends ServerChannel> var4;
         no var5;
         if (Epoll.isAvailable() && this.f.ai()) {
            var4 = EpollServerSocketChannel.class;
            var5 = b;
            e.info("Using epoll channel type");
         } else {
            var4 = NioServerSocketChannel.class;
            var5 = a;
            e.info("Using default channel type");
         }

         this.g
            .add(
               ((ServerBootstrap)((ServerBootstrap)new ServerBootstrap().channel(var4))
                     .childHandler(new ll$4(this))
                     .group((EventLoopGroup)var5.c())
                     .localAddress(var1, var2))
                  .bind()
                  .syncUninterruptibly()
            );
      }
   }

   public SocketAddress a() {
      ChannelFuture var1;
      synchronized (this.g) {
         var1 = ((ServerBootstrap)((ServerBootstrap)new ServerBootstrap().channel(LocalServerChannel.class))
               .childHandler(new ll$5(this))
               .group((EventLoopGroup)a.c())
               .localAddress(LocalAddress.ANY))
            .bind()
            .syncUninterruptibly();
         this.g.add(var1);
      }

      return var1.channel().localAddress();
   }

   public void b() {
      this.d = false;

      for (ChannelFuture var2 : this.g) {
         try {
            var2.channel().close().sync();
         } catch (InterruptedException var4) {
            e.error("Interrupted whilst closing channel");
         }
      }
   }

   public void c() {
      synchronized (this.h) {
         Iterator var2 = this.h.iterator();

         while (var2.hasNext()) {
            ek var3 = (ek)var2.next();
            if (!var3.h()) {
               if (!var3.g()) {
                  var2.remove();
                  var3.l();
               } else {
                  try {
                     var3.a();
                  } catch (Exception var8) {
                     if (var3.c()) {
                        Object var10 = net.badlion.clientcommon.mods.misc.CrashRef.make(var8, "Ticking memory connection");
                        Object var11 = net.badlion.clientcommon.mods.misc.CrashRef.category(var10, "Ticking connection");
                        net.badlion.clientcommon.mods.misc.CrashRef.put(var11, "Connection", new ll$6(this, var3));
                        throw net.badlion.clientcommon.mods.misc.CrashRef.asThrow(var10);
                     }

                     e.warn("Failed to handle packet for " + var3.b(), var8);
                     fa var5 = new fa("Internal server error");
                     gh var6;
                     var3.a(var6 = new gh(var5), new ll$7(this, var3, var6, var5));
                     var3.k();
                  }
               }
            }
         }
      }
   }

   public MinecraftServer d() {
      return this.f;
   }
}
