package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import net.badlion.clientcommon.util.Internals;

public abstract class aJJ extends aJu {
   protected aJJ(long var1, int var3) {
      super(var1, -1, 0, var3, var3);
   }

   protected aJJ(long var1, int var3, int var4, int var5, int var6) {
      super(var1, var3, var4, var5, var6);
   }

   protected abstract aJJ g(long var1, int var3);

   protected abstract aJJ b(long var1, int var3, int var4, int var5, int var6);

   @Override
   public Class<? extends aJA> bDv() {
      return aJK.class;
   }

   @Override
   public aJz bDw() {
      return this.g(this.cJF, this.remaining());
   }

   @Override
   public aJz cf(int var1, int var2) {
      return this.g(this.ath + var1, var2);
   }

   @Override
   public aJz bDx() {
      long var1 = Internals.UNSAFE.allocateMemory(this.capacity);
      Internals.UNSAFE.copyMemory(this.ath, var1, this.capacity);
      return this.b(var1, this.mark, this.position(), this.limit, this.capacity);
   }

   @Override
   public aJz bDy() {
      Internals.UNSAFE.copyMemory(this.cJF, this.ath, this.remaining());
      this.iG(this.remaining());
      this.limit = this.capacity;
      this.mark = -1;
      return this;
   }

   @Override
   public byte get() {
      return Internals.UNSAFE.getByte(this.cJF++);
   }

   @Override
   public aJz l(byte var1) {
      Internals.UNSAFE.putByte(this.cJF++, var1);
      return this;
   }

   @Override
   public byte get(int var1) {
      return Internals.UNSAFE.getByte(this.ath + var1);
   }

   @Override
   public aJz a(int var1, byte var2) {
      Internals.UNSAFE.putByte(this.ath + var1, var2);
      return this;
   }

   @Override
   public aJz i(ByteBuffer var1) {
      int var2 = var1.position();
      int var3 = var1.remaining();
      long var4 = aJv.getAddress0(var1);
      Internals.UNSAFE.copyMemory(var4 + var2, this.address(), var3);
      int var6 = this.position();
      this.iG(var6 + var3);
      ((Buffer)var1).position(var2 + var3);
      return this;
   }

   @Override
   public aJz a(aJz var1) {
      int var2 = var1.position();
      int var3 = var1.remaining();
      long var4 = var1.address();
      Internals.UNSAFE.copyMemory(var4, this.address(), var3);
      int var6 = this.position();
      this.iG(var6 + var3);
      var1.iG(var2 + var3);
      return this;
   }

   @Override
   public aJz a(int var1, ByteBuffer var2, int var3, int var4) {
      long var5 = aJv.getAddress0(var2) + var3;
      long var7 = this.ath + var1;
      Internals.UNSAFE.copyMemory(var5, var7, var4);
      return this;
   }

   @Override
   public aJz a(int var1, aJz var2, int var3, int var4) {
      long var5 = var2.bDn() + var3;
      long var7 = this.ath + var1;
      Internals.UNSAFE.copyMemory(var5, var7, var4);
      return this;
   }

   @Override
   public ByteBuffer bDz() {
      ByteBuffer var1 = aJv.e(this.bDn(), this.capacity());
      ((Buffer)var1).position(this.position());
      ((Buffer)var1).limit(this.limit());
      return var1;
   }

   @Override
   public ByteBuffer bDA() {
      return aJv.e(this.bDn(), this.capacity());
   }

   @Override
   public ShortBuffer asShortBuffer() {
      return this.bDA().asShortBuffer();
   }

   @Override
   public IntBuffer asIntBuffer() {
      return this.bDA().asIntBuffer();
   }

   @Override
   public FloatBuffer asFloatBuffer() {
      return this.bDA().asFloatBuffer();
   }

   @Override
   public DoubleBuffer asDoubleBuffer() {
      return this.bDA().asDoubleBuffer();
   }

   @Override
   public LongBuffer asLongBuffer() {
      return this.bDA().asLongBuffer();
   }

   public static boolean isSupported() {
      return Internals.UNSAFE != null;
   }
}
