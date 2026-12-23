package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.nio.DoubleBuffer;
import java.nio.FloatBuffer;
import java.nio.IntBuffer;
import java.nio.LongBuffer;
import java.nio.ShortBuffer;
import net.badlion.clientcommon.util.Internals;

public class aJD implements aJz {
   private final ByteBuffer cJV;

   public aJD(ByteBuffer var1) {
      this.cJV = var1;
   }

   @Override
   public Class<? extends aJA> bDv() {
      return aJE.class;
   }

   @Override
   public long address() {
      return aJv.getAddress(this.cJV);
   }

   @Override
   public ByteOrder order() {
      return this.cJV.order();
   }

   @Override
   public long bDn() {
      return aJv.getAddress0(this.cJV);
   }

   @Override
   public long iF(int var1) {
      return this.bDn() + var1;
   }

   @Override
   public int bDo() {
      return aJv.a(this.cJV);
   }

   @Override
   public int limit() {
      return this.cJV.limit();
   }

   @Override
   public int position() {
      return this.cJV.position();
   }

   @Override
   public int capacity() {
      return this.cJV.capacity();
   }

   @Override
   public int remaining() {
      return this.cJV.remaining();
   }

   @Override
   public boolean hasRemaining() {
      return this.cJV.hasRemaining();
   }

   @Override
   public aJz bDp() {
      ((Buffer)this.cJV).mark();
      return this;
   }

   @Override
   public aJz iG(int var1) {
      ((Buffer)this.cJV).position(var1);
      return this;
   }

   @Override
   public aJz iH(int var1) {
      ((Buffer)this.cJV).limit(var1);
      return this;
   }

   @Override
   public aJz iI(int var1) {
      aJv.b(this.cJV, var1);
      return this;
   }

   @Override
   public aJz bDq() {
      ((Buffer)this.cJV).reset();
      return this;
   }

   @Override
   public aJz bDr() {
      ((Buffer)this.cJV).clear();
      return this;
   }

   @Override
   public aJz bDs() {
      ((Buffer)this.cJV).flip();
      return this;
   }

   @Override
   public aJz bDt() {
      ((Buffer)this.cJV).rewind();
      return this;
   }

   @Override
   public aJz bDw() {
      ByteBuffer var1 = this.cJV.slice();
      return new aJD(var1);
   }

   @Override
   public aJz cf(int var1, int var2) {
      ByteBuffer var3 = aJv.e(this.bDn() + var1, var2);
      return new aJD(var3);
   }

   @Override
   public aJz bDx() {
      int var1 = this.capacity();
      long var2 = Internals.UNSAFE.allocateMemory(var1);
      Internals.UNSAFE.copyMemory(this.bDn(), var2, var1);
      return new aJD(aJv.a(var2, this.bDo(), this.position(), this.limit(), var1));
   }

   @Override
   public aJz bDy() {
      int var1 = this.capacity();
      Internals.UNSAFE.copyMemory(this.address(), this.bDn(), var1);
      this.iG(this.remaining());
      this.iH(var1);
      aJv.a(this.cJV, -1);
      return this;
   }

   @Override
   public byte get() {
      return this.cJV.get();
   }

   @Override
   public aJz l(byte var1) {
      this.cJV.put(var1);
      return this;
   }

   @Override
   public char getChar() {
      return this.cJV.getChar();
   }

   @Override
   public aJz m(char var1) {
      this.cJV.putChar(var1);
      return this;
   }

   @Override
   public short getShort() {
      return this.cJV.getShort();
   }

   @Override
   public aJz d(short var1) {
      this.cJV.putShort(var1);
      return this;
   }

   @Override
   public int getInt() {
      return this.cJV.getInt();
   }

   @Override
   public aJz iK(int var1) {
      this.cJV.putInt(var1);
      return this;
   }

   @Override
   public float getFloat() {
      return this.cJV.getFloat();
   }

   @Override
   public aJz ef(float var1) {
      this.cJV.putFloat(var1);
      return this;
   }

   @Override
   public double getDouble() {
      return this.cJV.getDouble();
   }

   @Override
   public aJz az(double var1) {
      this.cJV.putDouble(var1);
      return this;
   }

   @Override
   public long getLong() {
      return this.cJV.getLong();
   }

   @Override
   public aJz aQ(long var1) {
      this.cJV.putLong(var1);
      return this;
   }

   @Override
   public byte get(int var1) {
      return this.cJV.get(var1);
   }

   @Override
   public aJz a(int var1, byte var2) {
      this.cJV.put(var1, var2);
      return this;
   }

   @Override
   public char getChar(int var1) {
      return this.cJV.getChar(var1);
   }

   @Override
   public aJz a(int var1, char var2) {
      this.cJV.putChar(var1, var2);
      return this;
   }

   @Override
   public short getShort(int var1) {
      return this.cJV.getShort(var1);
   }

   @Override
   public aJz b(int var1, short var2) {
      this.cJV.putShort(var1, var2);
      return this;
   }

   @Override
   public int getInt(int var1) {
      return this.cJV.getInt(var1);
   }

   @Override
   public aJz cg(int var1, int var2) {
      this.cJV.putInt(var1, var2);
      return this;
   }

   @Override
   public float getFloat(int var1) {
      return this.cJV.getFloat(var1);
   }

   @Override
   public aJz p(int var1, float var2) {
      this.cJV.putFloat(var1, var2);
      return this;
   }

   @Override
   public double getDouble(int var1) {
      return this.cJV.getDouble();
   }

   @Override
   public aJz a(int var1, double var2) {
      this.cJV.putDouble(var1, var2);
      return this;
   }

   @Override
   public long getLong(int var1) {
      return this.cJV.getLong(var1);
   }

   @Override
   public aJz k(byte[] var1) {
      this.cJV.get(var1);
      return this;
   }

   @Override
   public aJz l(byte[] var1) {
      this.cJV.put(var1);
      return this;
   }

   @Override
   public aJz a(int var1, long var2) {
      this.cJV.putLong(var1, var2);
      return this;
   }

   @Override
   public aJz i(ByteBuffer var1) {
      this.cJV.put(var1);
      return this;
   }

   @Override
   public aJz a(aJz var1) {
      this.cJV.put(var1.bDz());
      return this;
   }

   @Override
   public aJz a(int var1, ByteBuffer var2, int var3, int var4) {
      long var5 = aJv.getAddress0(var2) + var3;
      long var7 = this.bDn() + var1;
      Internals.UNSAFE.copyMemory(var5, var7, var4);
      return this;
   }

   @Override
   public aJz a(int var1, aJz var2, int var3, int var4) {
      long var5 = var2.bDn() + var3;
      long var7 = this.bDn() + var1;
      Internals.UNSAFE.copyMemory(var5, var7, var4);
      return this;
   }

   @Override
   public ByteBuffer bDz() {
      return this.cJV;
   }

   @Override
   public ByteBuffer bDA() {
      return aJv.e(this.address(), this.remaining());
   }

   @Override
   public ShortBuffer asShortBuffer() {
      return this.cJV.asShortBuffer();
   }

   @Override
   public IntBuffer asIntBuffer() {
      return this.cJV.asIntBuffer();
   }

   @Override
   public FloatBuffer asFloatBuffer() {
      return this.cJV.asFloatBuffer();
   }

   @Override
   public DoubleBuffer asDoubleBuffer() {
      return this.cJV.asDoubleBuffer();
   }

   @Override
   public LongBuffer asLongBuffer() {
      return this.cJV.asLongBuffer();
   }
}
