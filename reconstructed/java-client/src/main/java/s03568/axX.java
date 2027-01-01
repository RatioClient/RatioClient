package net.badlion.a;
import mc.*;


import java.io.IOException;
import java.nio.ByteBuffer;
import java.nio.charset.StandardCharsets;
import java.util.Arrays;
import java.util.zip.DataFormatException;
import java.util.zip.Inflater;

public class axX {
   private final axU cnu;
   private final String string;

   public axX(axU var1) throws IOException, DataFormatException {
      this.cnu = var1;
      boolean var2 = var1.bmB();
      int var3 = var1.readInt();
      byte[] var4 = var1.hv(var3);
      if (!var2) {
         this.string = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(var4)).toString();
      } else {
         Inflater var5 = new Inflater();
         var5.setInput(var4);
         byte[] var6 = new byte[1024];
         byte[] var7 = new byte[0];

         int var8;
         do {
            var8 = var5.inflate(var6, 0, var6.length);
            var7 = Arrays.copyOf(var7, var7.length + var8);
            System.arraycopy(var6, 0, var7, var7.length - var8, var8);
         } while (var8 >= var6.length);

         this.string = StandardCharsets.UTF_8.decode(ByteBuffer.wrap(var7)).toString();
      }
   }

   public String readString() throws IOException {
      boolean var1 = this.cnu.bmB();
      long var2 = this.cnu.bmE();
      long var4 = this.cnu.bmE();
      return var1 ? net.badlion.a.ayr.cnG.substring((int)var2, (int)(var2 + var4)) : this.string.substring((int)var2, (int)(var2 + var4));
   }
}
