package mc;
import com.google.common.collect.Queues;
import mc.io.netty.bootstrap.Bootstrap;
import mc.io.netty.channel.Channel;
import mc.io.netty.channel.ChannelFuture;
import mc.io.netty.channel.ChannelFutureListener;
import mc.io.netty.channel.ChannelHandlerContext;
import mc.io.netty.channel.EventLoopGroup;
import mc.io.netty.channel.SimpleChannelInboundHandler;
import mc.io.netty.channel.epoll.Epoll;
import mc.io.netty.channel.epoll.EpollEventLoopGroup;
import mc.io.netty.channel.epoll.EpollSocketChannel;
import mc.io.netty.channel.local.LocalChannel;
import mc.io.netty.channel.local.LocalEventLoopGroup;
import mc.io.netty.channel.local.LocalServerChannel;
import mc.io.netty.channel.nio.NioEventLoopGroup;
import mc.io.netty.channel.socket.nio.NioSocketChannel;
import mc.io.netty.handler.timeout.TimeoutException;
import mc.io.netty.util.AttributeKey;
import mc.io.netty.util.concurrent.Future;
import mc.io.netty.util.concurrent.GenericFutureListener;
import java.net.InetAddress;
import java.net.SocketAddress;
import java.util.Queue;
import java.util.concurrent.locks.ReentrantReadWriteLock;
import javax.crypto.SecretKey;
import net.badlion.a.db;
import org.apache.commons.lang3.ArrayUtils;
import org.apache.commons.lang3.Validate;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class ek extends SimpleChannelInboundHandler<ff> {
   private static final Logger g = LogManager.getLogger();
   public static final Marker a = MarkerManager.getMarker("NETWORK");
   public static final Marker b = MarkerManager.getMarker("NETWORK_PACKETS", a);
   public static final AttributeKey<el> c = AttributeKey.valueOf("protocol");
   public static final no<NioEventLoopGroup> d = new ek$1();
   public static final no<EpollEventLoopGroup> e = new ek$2();
   public static final no<LocalEventLoopGroup> f = new ek$3();
   private final fg h;
   private final Queue<ek.a> i = Queues.newConcurrentLinkedQueue();
   private final ReentrantReadWriteLock j = new ReentrantReadWriteLock();
   public Channel k;
   private SocketAddress l;
   private ep m;
   private eu n;
   private boolean o;
   private boolean p;
   public int compressionThreshold;
   public Runnable closeRunnable;

   public ek(fg var1) {
      this.h = var1;
   }

   public void channelActive(ChannelHandlerContext var1) {
      super.channelActive(var1);
      this.k = var1.channel();
      this.l = this.k.remoteAddress();

      try {
         this.a(el.a);
      } catch (Throwable var3) {
         g.fatal(var3);
      }
   }

   public void a(el var1) {
      this.k.attr(c).set(var1);
      this.k.config().setAutoRead(true);
      g.debug("Enabled auto read");
   }

   public void channelInactive(ChannelHandlerContext var1) {
      this.a(new fb("disconnect.endOfStream"));
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      fb var3;
      if (var2 instanceof TimeoutException) {
         var3 = new fb("disconnect.timeout");
      } else {
         var3 = new fb("disconnect.genericReason", "Internal Exception: " + var2);
         g.debug("Caught exception from network manager", var2);
      }

      this.a(var3);
   }

   protected void a(ChannelHandlerContext var1, ff var2) {
      if (this.k.isOpen()) {
         ep var3 = this.m;
         if (var3 instanceof bcy) {
            ((bcy)var3).executePacket(var2);
            return;
         }

         try {
            var2.a(this.m);
         } catch (ki var5) {
         }
      }
   }

   public void a(ep var1) {
      Validate.notNull(var1, "packetListener", new Object[0]);
      g.debug("Set listener of {} to {}", new Object[]{this, var1});
      this.m = var1;
   }

   public void a(ff var1) {
      if (this.g()) {
         this.m();
         this.a(var1, (GenericFutureListener<? extends Future<? super Void>>[])null);
      } else {
         this.j.writeLock().lock();

         try {
            this.i.add(new ek.a(var1, (GenericFutureListener<? extends Future<? super Void>>[])null));
         } finally {
            this.j.writeLock().unlock();
         }
      }
   }

   public void a(ff var1, GenericFutureListener<? extends Future<? super Void>> var2, GenericFutureListener<? extends Future<? super Void>>... var3) {
      if (this.g()) {
         this.m();
         this.a(var1, (GenericFutureListener<? extends Future<? super Void>>[])ArrayUtils.add(var3, 0, var2));
      } else {
         this.j.writeLock().lock();

         try {
            this.i.add(new ek.a(var1, (GenericFutureListener<? extends Future<? super Void>>[])ArrayUtils.add(var3, 0, var2)));
         } finally {
            this.j.writeLock().unlock();
         }
      }
   }

   private void a(ff var1, GenericFutureListener<? extends Future<? super Void>>[] var2) {
      el var3 = el.a(var1);
      el var4 = (el)this.k.attr(c).get();
      if (var4 != var3) {
         g.debug("Disabled auto read");
         this.k.config().setAutoRead(false);
      }

      if (this.k.eventLoop().inEventLoop()) {
         if (var3 != var4) {
            this.a(var3);
         }

         ChannelFuture var5 = this.k.writeAndFlush(var1);
         if (var2 != null) {
            var5.addListeners(var2);
         }

         var5.addListener(ChannelFutureListener.FIRE_EXCEPTION_ON_FAILURE);
      } else {
         this.k.eventLoop().execute(new ek$4(this, var3, var4, var1, var2));
      }
   }

   private void m() {
      if (this.k != null && this.k.isOpen()) {
         this.j.readLock().lock();

         try {
            while (!this.i.isEmpty()) {
               ek.a var1 = this.i.poll();
               if (var1 != null) {
                  this.a(var1.a, var1.b);
               }
            }
         } finally {
            this.j.readLock().unlock();
         }
      }
   }

   public void a() {
      this.m();
      if (this.m instanceof km) {
         ((km)this.m).c();
      }

      this.k.flush();
   }

   public SocketAddress b() {
      return this.l;
   }

   public void a(eu var1) {
      this.closeChannel(null, var1);
   }

   public void closeChannel(ff<?> var1, eu var2) {
      if (this.k.isOpen()) {
         this.k.close().awaitUninterruptibly();
         this.n = var2;
         Runnable var3 = this.closeRunnable;
         if (var3 != null) {
            var3.run();
         }

         if (var1 == null && "Quitting".equals(var2.c())) {
            db.getInstance().fC().ayx();
            return;
         }

         if (var1 instanceof gh) {
            db.getInstance().fC().ayx();
         }
      }
   }

   public boolean c() {
      return this.k instanceof LocalChannel || this.k instanceof LocalServerChannel;
   }

   public static ek a(InetAddress var0, int var1, boolean var2) {
      ek var3 = new ek(fg.b);
      Class<EpollSocketChannel> var4;
      no var5;
      if (Epoll.isAvailable() && var2) {
         var4 = EpollSocketChannel.class;
         var5 = e;
      } else {
         var4 = NioSocketChannel.class;
         var5 = d;
      }

      ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)var5.c())).handler(new ek$5(var3))).channel(var4))
         .connect(var0, var1)
         .syncUninterruptibly();
      return var3;
   }

   public static ek a(SocketAddress var0) {
      ek var1 = new ek(fg.b);
      ((Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)f.c())).handler(new ek$6(var1))).channel(LocalChannel.class))
         .connect(var0)
         .syncUninterruptibly();
      return var1;
   }

   public void a(SecretKey var1) {
      this.o = true;
      this.k.pipeline().addBefore("splitter", "decrypt", new eg(ng.a(2, var1)));
      this.k.pipeline().addBefore("prepender", "encrypt", new eh(ng.a(1, var1)));
   }

   public boolean f() {
      return this.o;
   }

   public boolean g() {
      return this.k != null && this.k.isOpen();
   }

   public boolean h() {
      return this.k == null;
   }

   public ep i() {
      return this.m;
   }

   public eu j() {
      return this.n;
   }

   public void k() {
      this.k.config().setAutoRead(false);
   }

   public void a(int var1) {
      this.compressionThreshold = var1;
      if (var1 >= 0) {
         if (this.k.pipeline().get("decompress") instanceof ei) {
            ((ei)this.k.pipeline().get("decompress")).a(var1);
         } else {
            this.k.pipeline().addBefore("decoder", "decompress", new ei(var1));
         }

         if (this.k.pipeline().get("compress") instanceof ej) {
            ((ej)this.k.pipeline().get("decompress")).a(var1);
         } else {
            this.k.pipeline().addBefore("encoder", "compress", new ej(var1));
         }
      } else {
         if (this.k.pipeline().get("decompress") instanceof ei) {
            this.k.pipeline().remove("decompress");
         }

         if (this.k.pipeline().get("compress") instanceof ej) {
            this.k.pipeline().remove("compress");
         }
      }
   }

   public void l() {
      if (this.k != null && !this.k.isOpen()) {
         if (!this.p) {
            this.p = true;
            if (this.j() != null) {
               this.i().a(this.j());
            } else if (this.i() != null) {
               this.i().a(new fa("Disconnected"));
            }
         } else {
            g.warn("handleDisconnection() called twice");
         }
      }
   }

   static class a {
      private final ff a;
      private final GenericFutureListener<? extends Future<? super Void>>[] b;

      public a(ff var1, GenericFutureListener<? extends Future<? super Void>>... var2) {
         this.a = var1;
         this.b = var2;
      }
   }
}
