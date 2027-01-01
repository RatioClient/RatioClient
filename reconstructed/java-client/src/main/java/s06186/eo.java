package mc;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import io.netty.handler.codec.MessageToByteEncoder;
import java.io.IOException;
import java.net.InetAddress;
import java.net.UnknownHostException;
import net.badlion.a.aN;
import net.badlion.a.afR;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.jpountz.xxhash.XXHashFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class eo extends MessageToByteEncoder<ff> {
   private static final Logger a = LogManager.getLogger();
   private static final Marker b = MarkerManager.getMarker("PACKET_SENT", ek.b);
   private final fg c;
   private int packet = 0;
   private final StringBuilder packetHash = new StringBuilder();
   private final XXHashFactory factory = XXHashFactory.fastestInstance();
   private int currentIndex;

   public eo(fg var1) {
      this.c = var1;
   }

   protected void encode(ChannelHandlerContext var1, ff var2, ByteBuf var3) throws IOException, UnknownHostException {
      this.a(var1, var2, var3);
   }

   protected void a(ChannelHandlerContext var1, ff var2, ByteBuf var3) throws IOException, UnknownHostException {
      Integer var4 = ((el)var1.channel().attr(ek.c).get()).a(this.c, var2);
      if (a.isDebugEnabled()) {
         a.debug(b, "OUT: [{}:{}] {}", new Object[]{var1.channel().attr(ek.c).get(), var4, var2.getClass().getName()});
      }

      if (var4 == null) {
         throw new IOException("Can't serialize unregistered packet");
      } else {
         em var5 = new em(var3);
         var5.b(var4);

         try {
            var2.b(var5);
         } catch (Throwable var9) {
            a.error(var9);
         }

         try {
            afR var6 = db.getInstance().fC();
            if (var6.isRecording() && (this.isPlayPacket(var2) || this.isLoginPacket(var2))) {
               var6.a(new aN(var2));
            }
         } catch (Exception var10) {
            LogManager.getLogger().catching(var10);
         }

         boolean var11 = true;
         if (var11 && Wrapper.getInstance().currentPremiumConnection != null && Wrapper.getInstance().isPremium()) {
            String var12 = InetAddress.getByName(Wrapper.getInstance().currentPremiumConnection.split(":")[0]).getHostAddress()
               + ":"
               + Wrapper.getInstance().currentPremiumConnection.split(":")[1];
            if (var1.channel().remoteAddress().toString().split("/")[1].equalsIgnoreCase(var12) && this.isPlayPacket(var2)) {
               int var8 = this.factory.hash32().hash(var3.nioBuffer(), 0);
               this.packetHash.append(var8);
               if (++this.packet >= 2000) {
                  Wrapper.getInstance().sendClientToServer(this.packetHash.toString(), this.currentIndex);
                  this.currentIndex++;
                  this.packetHash.setLength(0);
                  this.packet = 0;
               }
            }
         }
      }
   }

   public boolean isPlayPacket(ff var1) {
      return var1 instanceof io
         || var1 instanceof ie
         || var1 instanceof in
         || var1 instanceof ip
         || var1 instanceof ir
         || var1 instanceof ja
         || var1 instanceof iv
         || var1 instanceof iy
         || var1 instanceof is
         || var1 instanceof it
         || var1 instanceof il
         || var1 instanceof ik
         || var1 instanceof ii
         || var1 instanceof iw
         || var1 instanceof ij
         || var1 instanceof ix
         || var1 instanceof iq
         || var1 instanceof id
         || var1 instanceof ih
         || var1 instanceof ig
         || var1 instanceof im
         || var1 instanceof iz
         || var1 instanceof iu;
   }

   public boolean isLoginPacket(ff var1) {
      return var1 instanceof jl || var1 instanceof jm;
   }
}
