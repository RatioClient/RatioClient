package net.badlion.a;
import mc.*;

import java.io.InputStream;

final class aiq extends InputStream {
   boolean closed;

   aiq(InputStream var1) {
      this.bgN = var1;
   }

   @Override
   public void close() {
      this.closed = true;
   }

   @Override
   public int read() {
      return this.closed ? -1 : this.bgN.read();
   }

   @Override
   public int read(byte[] var1, int var2, int var3) {
      return this.closed ? -1 : this.bgN.read(var1, var2, var3);
   }

   @Override
   public int available() {
      return this.bgN.available();
   }

   @Override
   public long skip(long var1) {
      return this.closed ? 0L : this.bgN.skip(var1);
   }

   @Override
   public synchronized void mark(int var1) {
      this.bgN.mark(var1);
   }

   @Override
   public synchronized void reset() {
      this.bgN.reset();
   }

   @Override
   public boolean markSupported() {
      return this.bgN.markSupported();
   }

   @Override
   public int read(byte[] var1) {
      return this.closed ? -1 : this.bgN.read(var1);
   }
}
