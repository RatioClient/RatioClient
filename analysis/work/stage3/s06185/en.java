package mc;
import mc.io.netty.buffer.ByteBuf;
import mc.io.netty.channel.ChannelHandlerContext;
import mc.io.netty.handler.codec.ByteToMessageDecoder;
import java.io.IOException;
import java.net.InetAddress;
import java.util.List;
import net.badlion.a.aN;
import net.badlion.a.afR;
import net.badlion.a.db;
import net.badlion.client.Wrapper;
import net.jpountz.xxhash.XXHashFactory;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.apache.logging.log4j.Marker;
import org.apache.logging.log4j.MarkerManager;

public class en extends ByteToMessageDecoder {
   private static final Logger a = LogManager.getLogger();
   private static final Marker b = MarkerManager.getMarker("PACKET_RECEIVED", ek.b);
   private final fg c;
   private final StringBuilder packetHash = new StringBuilder();
   private int packet;
   private final XXHashFactory factory = XXHashFactory.fastestInstance();
   private int currentIndex;

   public en(fg var1) {
      this.c = var1;
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      if (var2.readableBytes() != 0) {
         em var4 = new em(var2);
         boolean var5 = true;
         afR var6 = db.getInstance().fC();
         boolean var7 = var5 && Wrapper.getInstance().currentPremiumConnection != null && Wrapper.getInstance().isPremium();
         boolean var8 = var6.isRecording();
         boolean var9 = var7 || var8;
         ByteBuf var10 = null;
         if (var9) {
            var10 = var2.slice();
         }

         String var11 = "";
         if (var7) {
            int var12 = this.factory.hash32().hash(var10.nioBuffer(), 0);
            var11 = String.valueOf(var12);
         }

         int var15 = var4.e();
         ff var13 = ((el)var1.channel().attr(ek.c).get()).a(this.c, var15);
         if (var5 && Wrapper.getInstance().currentPremiumConnection != null && Wrapper.getInstance().isPremium()) {
            String var14 = InetAddress.getByName(Wrapper.getInstance().currentPremiumConnection.split(":")[0]).getHostAddress()
               + ":"
               + Wrapper.getInstance().currentPremiumConnection.split(":")[1];
            if (var1.channel().remoteAddress().toString().split("/")[1].equalsIgnoreCase(var14) && this.isPlayPacket(var13)) {
               this.packetHash.append(var11);
               if (++this.packet >= 2000) {
                  this.packet = 0;
                  Wrapper.getInstance().sendServerToClient(this.packetHash.toString(), this.currentIndex);
                  this.currentIndex++;
                  this.packetHash.setLength(0);
               }
            }
         }

         if (var13 == null) {
            throw new IOException("Bad packet id " + var15);
         }

         var13.a(var4);
         if (var4.readableBytes() > 0) {
            throw new IOException(
               "Packet "
                  + ((el)var1.channel().attr(ek.c).get()).a()
                  + "/"
                  + var15
                  + " ("
                  + var13.getClass().getSimpleName()
                  + ") was larger than I expected, found "
                  + var4.readableBytes()
                  + " bytes extra whilst reading packet "
                  + var15
            );
         }

         var3.add(var13);
         if (a.isDebugEnabled()) {
            a.debug(b, " IN: [{}:{}] {}", new Object[]{var1.channel().attr(ek.c).get(), var15, var13.getClass().getName()});
         }

         if (var8 && (this.isPlayPacket(var13) || this.isLoginPacket(var13))) {
            byte[] var16 = new byte[var10.readableBytes()];
            var10.readBytes(var16);
            var6.b(new aN(var13), var16);
         }
      }
   }

   public boolean isPlayPacket(ff var1) {
      return var1 instanceof gn
         || var1 instanceof gt
         || var1 instanceof fy
         || var1 instanceof hu
         || var1 instanceof hn
         || var1 instanceof ht
         || var1 instanceof hp
         || var1 instanceof he
         || var1 instanceof fi
         || var1 instanceof hi
         || var1 instanceof ha
         || var1 instanceof fq
         || var1 instanceof fp
         || var1 instanceof hy
         || var1 instanceof fk
         || var1 instanceof fn
         || var1 instanceof fo
         || var1 instanceof fl
         || var1 instanceof hm
         || var1 instanceof hb
         || var1 instanceof gv
         || var1 instanceof hz
         || var1 instanceof hf
         || var1 instanceof gi
         || var1 instanceof hl
         || var1 instanceof hk
         || var1 instanceof ib
         || var1 instanceof hc
         || var1 instanceof ho
         || var1 instanceof ia
         || var1 instanceof go
         || var1 instanceof fz
         || var1 instanceof fv
         || var1 instanceof fu
         || var1 instanceof fs
         || var1 instanceof gp
         || var1 instanceof gk
         || var1 instanceof gq
         || var1 instanceof gs
         || var1 instanceof gr
         || var1 instanceof gm
         || var1 instanceof fm
         || var1 instanceof gc
         || var1 instanceof gb
         || var1 instanceof gf
         || var1 instanceof gd
         || var1 instanceof ge
         || var1 instanceof ga
         || var1 instanceof hw
         || var1 instanceof gu
         || var1 instanceof ft
         || var1 instanceof gw
         || var1 instanceof fr
         || var1 instanceof gz
         || var1 instanceof gx
         || var1 instanceof fx
         || var1 instanceof hq
         || var1 instanceof hs
         || var1 instanceof hj
         || var1 instanceof hr
         || var1 instanceof gg
         || var1 instanceof gh
         || var1 instanceof fw
         || var1 instanceof gy
         || var1 instanceof hh
         || var1 instanceof hg
         || var1 instanceof hv
         || var1 instanceof hx
         || var1 instanceof hd
         || var1 instanceof gj;
   }

   public boolean isLoginPacket(ff var1) {
      return var1 instanceof gn || var1 instanceof jh || var1 instanceof jg || var1 instanceof ji;
   }
}
