package net.badlion.a;
import mc.*;

import mc.io.netty.buffer.ByteBuf;
import mc.io.netty.buffer.Unpooled;

public class aN implements afZ {
   private ff fd;

   public aN(ff var1) {
      this.fd = var1;
   }

   @Override
   public byte[] ds() {
      ByteBuf var1 = null;

      try {
         var1 = Unpooled.buffer();
         em var2 = new em(var1);
         el var3 = el.a(this.fd);
         int var4 = var3.a(fg.b, this.fd);
         var2.b(var4);
         this.fd.b(var2);
         var1.readerIndex(0);
         byte[] var5 = new byte[var1.readableBytes()];
         var1.readBytes(var5);
         return var5;
      } catch (Exception var10) {
         var10.printStackTrace();
      } finally {
         if (var1 != null) {
            var1.release();
         }
      }

      return null;
   }

   @Override
   public boolean dt() {
      return this.fd instanceof gl;
   }

   @Override
   public int getCompressionThreshold() {
      return this.fd instanceof gl ? ((gl)this.fd).a() : 0;
   }

   @Override
   public boolean du() {
      return this.fd instanceof ji;
   }

   @Override
   public boolean dv() {
      return this.fd instanceof jg;
   }

   @Override
   public boolean dw() {
      return this.fd instanceof gn || this.fd instanceof io;
   }

   @Override
   public boolean dx() {
      return this.fd instanceof fp;
   }

   @Override
   public String dy() {
      return this.fd instanceof fp ? ((fp)this.fd).c().toString() : "";
   }

   @Override
   public boolean dz() {
      return this.fd instanceof jj || this.fd instanceof jh || this.fd instanceof jg || this.fd instanceof ji || this.fd instanceof jl || this.fd instanceof jm;
   }

   @Override
   public boolean dA() {
      return this.fd instanceof fi;
   }

   @Override
   public boolean dB() {
      return this.fd instanceof gt;
   }

   @Override
   public boolean dC() {
      return this.fd instanceof he;
   }

   public ff dD() {
      return this.fd;
   }
}
