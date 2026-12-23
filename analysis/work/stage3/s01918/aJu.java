package net.badlion.a;
import mc.*;

import java.nio.ByteOrder;

public abstract class aJu implements aJz {
   protected final long ath;
   protected long cJF;
   protected int mark;
   protected int limit;
   protected int capacity;

   protected aJu(long var1, int var3, int var4, int var5, int var6) {
      this.ath = var1;
      this.cJF = var1 + var4;
      this.mark = var3;
      this.limit = var5;
      this.capacity = var6;
   }

   @Override
   public ByteOrder order() {
      return ByteOrder.nativeOrder();
   }

   @Override
   public long address() {
      return this.cJF;
   }

   @Override
   public long bDn() {
      return this.ath;
   }

   @Override
   public long iF(int var1) {
      return this.ath + var1;
   }

   @Override
   public int bDo() {
      return this.mark;
   }

   @Override
   public int limit() {
      return this.limit;
   }

   @Override
   public int position() {
      return (int)(this.cJF - this.ath);
   }

   @Override
   public int capacity() {
      return this.capacity;
   }

   @Override
   public int remaining() {
      return this.limit - this.position();
   }

   @Override
   public boolean hasRemaining() {
      return this.position() < this.limit;
   }

   @Override
   public aJz bDp() {
      this.mark = this.position();
      return this;
   }

   @Override
   public aJz iG(int var1) {
      this.cJF = this.ath + var1;
      return this;
   }

   @Override
   public aJz iH(int var1) {
      this.limit = var1;
      return this;
   }

   @Override
   public aJz iI(int var1) {
      this.capacity = var1;
      return this;
   }

   @Override
   public aJz bDq() {
      this.iG(this.mark);
      return this;
   }

   @Override
   public aJz bDr() {
      this.iG(0);
      this.limit = this.capacity;
      this.mark = -1;
      return this;
   }

   @Override
   public aJz bDs() {
      this.limit = this.position();
      this.iG(0);
      this.mark = -1;
      return this;
   }

   @Override
   public aJz bDt() {
      this.iG(0);
      this.mark = -1;
      return this;
   }

   @Override
   public aJz k(byte[] var1) {
      for (int var2 = 0; var2 < var1.length; var2++) {
         var1[var2] = this.get();
      }

      return this;
   }

   @Override
   public aJz l(byte[] var1) {
      for (byte var5 : var1) {
         this.l(var5);
      }

      return this;
   }
}
