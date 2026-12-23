package mc;
import com.google.common.base.Charsets;
import com.google.common.collect.Iterables;
import mc.io.netty.buffer.ByteBuf;
import mc.io.netty.buffer.Unpooled;
import mc.io.netty.channel.ChannelFutureListener;
import mc.io.netty.channel.ChannelHandlerContext;
import mc.io.netty.channel.SimpleChannelInboundHandler;

class bdg$2$1 extends SimpleChannelInboundHandler<ByteBuf> {
   bdg$2$1(bdg$2 var1) {
      this.this$1 = var1;
   }

   public void channelActive(ChannelHandlerContext var1) {
      super.channelActive(var1);
      ByteBuf var2 = Unpooled.buffer();

      try {
         var2.writeByte(254);
         var2.writeByte(1);
         var2.writeByte(250);
         char[] var3 = "MC|PingHost".toCharArray();
         var2.writeShort(var3.length);

         for (char var7 : var3) {
            var2.writeChar(var7);
         }

         var2.writeShort(7 + 2 * this.this$1.val$serveraddress.a().length());
         var2.writeByte(127);
         var3 = this.this$1.val$serveraddress.a().toCharArray();
         var2.writeShort(var3.length);

         for (char var15 : var3) {
            var2.writeChar(var15);
         }

         var2.writeInt(this.this$1.val$serveraddress.b());
         var1.channel().writeAndFlush(var2).addListener(ChannelFutureListener.CLOSE_ON_FAILURE);
      } finally {
         var2.release();
      }
   }

   protected void a(ChannelHandlerContext var1, ByteBuf var2) {
      short var3 = var2.readUnsignedByte();
      if (var3 == 255) {
         String var4 = new String(var2.readBytes(var2.readShort() * 2).array(), Charsets.UTF_16BE);
         String[] var5 = (String[])Iterables.toArray(bdg.d().split(var4), String.class);
         if ("§1".equals(var5[0])) {
            ns.a(var5[1], 0);
            String var6 = var5[2];
            String var7 = var5[3];
            int var8 = ns.a(var5[4], -1);
            int var9 = ns.a(var5[5], -1);
            this.this$1.val$server.f = -1;
            this.this$1.val$server.g = var6;
            this.this$1.val$server.d = var7;
            this.this$1.val$server.c = var8 + "/" + var9;
         }
      }

      var1.close();
   }

   public void exceptionCaught(ChannelHandlerContext var1, Throwable var2) {
      var1.close();
   }
}
