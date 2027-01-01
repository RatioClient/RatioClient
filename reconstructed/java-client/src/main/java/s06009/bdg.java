package mc;
import com.google.common.base.Splitter;
import com.google.common.collect.Lists;
import io.netty.bootstrap.Bootstrap;
import io.netty.channel.EventLoopGroup;
import io.netty.channel.socket.nio.NioSocketChannel;
import java.net.InetAddress;
import java.net.UnknownHostException;
import java.util.Collections;
import java.util.Iterator;
import java.util.List;
import net.badlion.a.H;
import net.badlion.a.XP;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bdg {
   static org.apache.logging.log4j.Logger c() {
      return b;
   }

   static com.google.common.base.Splitter d() {
      return a;
   }


   private static final Splitter a = Splitter.on('\u0000').limit(6);
   private static final Logger b = LogManager.getLogger();
   private final List<ek> c = Collections.synchronizedList(Lists.newArrayList());

   public void a(bde var1) throws UnknownHostException {
      bdd var2 = bdd.a(var1.b);
      InetAddress var3 = InetAddress.getByName(var2.a());
      ek var4 = ek.a(var3, var2.b(), false);
      var1.d = "Pinging...";
      var1.i = null;
      var4.a(new bdg$1(this, var4, var1));
      this.c.add(var4);

      try {
         var4.a(new jc(47, var2.a(), var2.b(), el.c));
         var4.a(new jv());
      } catch (Throwable var6) {
         b.error(var6);
      }

      XP.a var5 = XP.eQ(var1.b);
      var1.bacEnabled = var5.isEnabled();
      var1.bacName = var5.getServerName();
      H.a(var1, var5);
   }

   static void a(bdg var0, bde var1) {
      var0.b(var1);
   }

   private void b(bde var1) {
      bdd var2 = bdd.a(var1.b);
      Bootstrap var3 = (Bootstrap)((Bootstrap)((Bootstrap)new Bootstrap().group((EventLoopGroup)ek.d.c())).handler(new bdg$2(this, var2, var1)))
         .channel(NioSocketChannel.class);

      try {
         var3.connect(var2.a(), var2.b());
      } catch (Exception var5) {
      }
   }

   public void a() {
      synchronized (this.c) {
         Iterator var2 = this.c.iterator();

         while (var2.hasNext()) {
            ek var3 = (ek)var2.next();
            if (var3.g()) {
               var3.a();
            } else {
               var2.remove();
               var3.l();
            }
         }
      }
   }

   public void b() {
      synchronized (this.c) {
         Iterator var2 = this.c.iterator();

         while (var2.hasNext()) {
            ek var3 = (ek)var2.next();
            if (var3.g()) {
               var2.remove();
               var3.a(new fa("Cancelled"));
            }
         }
      }
   }
}
