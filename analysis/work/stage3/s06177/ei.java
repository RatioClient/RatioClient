package mc;
import mc.io.netty.buffer.ByteBuf;
import mc.io.netty.channel.ChannelHandlerContext;
import mc.io.netty.handler.codec.ByteToMessageDecoder;
import mc.io.netty.handler.codec.DecoderException;
import java.util.List;
import java.util.zip.Inflater;
import net.badlion.clientcommon.util.bt;

public class ei extends ByteToMessageDecoder {
   private final Inflater a;
   private int b;
   private byte[] buffer = new byte[0];

   public ei(int var1) {
      this.b = var1;
      this.a = new Inflater();
   }

   protected void decode(ChannelHandlerContext var1, ByteBuf var2, List<Object> var3) {
      if (var2.readableBytes() != 0) {
         int var4 = bt.b(var2);
         if (var4 == 0) {
            var3.add(var2.slice().retain());
            var2.readerIndex(var2.writerIndex());
         } else {
            if (var4 < this.b) {
               throw new DecoderException("Badly compressed packet - size of " + var4 + " is below server threshold of " + this.b);
            }

            if (var4 > 2097152) {
               throw new DecoderException("Badly compressed packet - size of " + var4 + " is larger than protocol maximum of " + 2097152);
            }

            int var5 = var2.readableBytes();
            if (var2.hasArray()) {
               this.a.setInput(var2.array(), var2.arrayOffset() + var2.readerIndex(), var5);
               var2.skipBytes(var5);
            } else {
               byte[] var6 = this.buffer;
               if (var6.length < var5) {
                  this.buffer = var6 = new byte[var5];
               }

               var2.readBytes(var6, 0, var5);
               this.a.setInput(var6, 0, var5);
            }

            ByteBuf var8 = var1.alloc().buffer(var4);
            int var7 = this.a.inflate(var8.array(), var8.arrayOffset(), var4);
            var8.writerIndex(var7);
            var3.add(var8);
            this.a.reset();
         }
      }
   }

   public void a(int var1) {
      this.b = var1;
   }
}
