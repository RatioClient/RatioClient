package mc;
import mc.io.netty.buffer.ByteBuf;
import mc.io.netty.channel.ChannelHandlerContext;
import mc.io.netty.handler.codec.ByteToMessageDecoder;
import mc.io.netty.handler.codec.CorruptedFrameException;
import java.util.List;
import net.badlion.a.azU;

public class eq extends ByteToMessageDecoder {
   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      azU var4 = new azU();
      int var5 = var2.forEachByte(var4);
      if (var5 != -1) {
         if (var4.cpy == 0) {
            int var6 = var4.cpw;
            byte var7 = var4.cpx;
            if (var6 < 0) {
               var2.clear();
               return;
            }

            if (var6 == 0) {
               var2.readerIndex(var5 + 1);
            } else {
               int var8 = var7 + var6;
               if (var2.isReadable(var8)) {
                  var3.add(var2.slice(var5 + 1, var6).retain());
                  var2.skipBytes(var8);
               }
            }
         } else if (var4.cpy == 2) {
            var2.clear();
            throw new CorruptedFrameException("length wider than 21-bit");
         }
      }
   }
}
