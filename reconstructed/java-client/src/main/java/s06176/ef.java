package mc;
import io.netty.buffer.ByteBuf;
import io.netty.channel.ChannelHandlerContext;
import javax.crypto.Cipher;
import javax.crypto.ShortBufferException;
import net.badlion.a.db;

public class ef {
   private final Cipher a;
   private byte[] b = new byte[0];
   private byte[] c = new byte[0];

   protected ef(Cipher var1) {
      this.a = var1;
   }

   private byte[] a(ByteBuf var1) {
      int var2 = var1.readableBytes();
      if (this.b.length < var2) {
         this.b = new byte[var2];
      }

      var1.readBytes(this.b, 0, var2);
      return this.b;
   }

   protected ByteBuf a(ChannelHandlerContext var1, ByteBuf var2) throws ShortBufferException {
      int var3 = var2.readableBytes();
      if (var2.hasArray() && db.iT) {
         ByteBuf var6 = var1.alloc().buffer(this.a.getOutputSize(var3));
         var6.writerIndex(this.a.update(var2.array(), var2.arrayOffset() + var2.readerIndex(), var3, var6.array(), var6.arrayOffset()));
         var2.readerIndex(var2.writerIndex());
         return var6;
      } else {
         byte[] var4 = this.a(var2);
         ByteBuf var5 = var1.alloc().heapBuffer(this.a.getOutputSize(var3));
         var5.writerIndex(this.a.update(var4, 0, var3, var5.array(), var5.arrayOffset()));
         return var5;
      }
   }

   protected void a(ByteBuf var1, ByteBuf var2) throws ShortBufferException {
      int var3 = var1.readableBytes();
      if (var1.hasArray() && var2.hasArray() && db.iT) {
         var2.writerIndex(
            var2.writerIndex()
               + this.a.update(var1.array(), var1.arrayOffset() + var1.readerIndex(), var3, var2.array(), var2.arrayOffset() + var2.writerIndex())
         );
         var1.readerIndex(var1.writerIndex());
      } else {
         byte[] var4 = this.a(var1);
         int var5 = this.a.getOutputSize(var3);
         if (this.c.length < var5) {
            this.c = new byte[var5];
         }

         var2.writeBytes(this.c, 0, this.a.update(var4, 0, var3, this.c));
      }
   }
}
