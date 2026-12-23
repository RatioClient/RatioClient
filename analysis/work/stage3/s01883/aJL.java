package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.util.Internals;

public class aJL extends aJJ {
   aJL(long var1, int var3) {
      super(var1, -1, 0, var3, var3);
   }

   aJL(long var1, int var3, int var4, int var5, int var6) {
      super(var1, var3, var4, var5, var6);
   }

   @Override
   protected aJJ g(long var1, int var3) {
      return new aJL(var1, var3);
   }

   @Override
   protected aJJ b(long var1, int var3, int var4, int var5, int var6) {
      return new aJL(var1, var3, var4, var5, var6);
   }

   @Override
   public char getChar() {
      long var1 = this.cJF;
      this.cJF += 2L;
      return (char)Internals.UNSAFE.getShort(var1);
   }

   @Override
   public aJz m(char var1) {
      long var2 = this.cJF;
      this.cJF += 2L;
      Internals.UNSAFE.putShort(var2, (short)var1);
      return this;
   }

   @Override
   public short getShort() {
      long var1 = this.cJF;
      this.cJF += 2L;
      return Internals.UNSAFE.getShort(var1);
   }

   @Override
   public aJz d(short var1) {
      long var2 = this.cJF;
      this.cJF += 2L;
      Internals.UNSAFE.putShort(var2, var1);
      return this;
   }

   @Override
   public int getInt() {
      long var1 = this.cJF;
      this.cJF += 4L;
      return Internals.UNSAFE.getInt(var1);
   }

   @Override
   public aJz iK(int var1) {
      long var2 = this.cJF;
      this.cJF += 4L;
      Internals.UNSAFE.putInt(var2, var1);
      return this;
   }

   @Override
   public float getFloat() {
      long var1 = this.cJF;
      this.cJF += 4L;
      return Internals.UNSAFE.getFloat(var1);
   }

   @Override
   public aJz ef(float var1) {
      long var2 = this.cJF;
      this.cJF += 4L;
      Internals.UNSAFE.putFloat(var2, var1);
      return this;
   }

   @Override
   public double getDouble() {
      long var1 = this.cJF;
      this.cJF += 8L;
      return Internals.UNSAFE.getDouble(var1);
   }

   @Override
   public aJz az(double var1) {
      long var3 = this.cJF;
      this.cJF += 8L;
      Internals.UNSAFE.putDouble(var3, var1);
      return this;
   }

   @Override
   public long getLong() {
      long var1 = this.cJF;
      this.cJF += 8L;
      return Internals.UNSAFE.getLong(var1);
   }

   @Override
   public aJz aQ(long var1) {
      long var3 = this.cJF;
      this.cJF += 8L;
      Internals.UNSAFE.putLong(var3, var1);
      return this;
   }

   @Override
   public char getChar(int var1) {
      return (char)Internals.UNSAFE.getShort(this.ath + var1);
   }

   @Override
   public aJz a(int var1, char var2) {
      Internals.UNSAFE.putShort(this.ath + var1, (short)var2);
      return this;
   }

   @Override
   public short getShort(int var1) {
      return Internals.UNSAFE.getShort(this.ath + var1);
   }

   @Override
   public aJz b(int var1, short var2) {
      Internals.UNSAFE.putShort(this.ath + var1, var2);
      return this;
   }

   @Override
   public int getInt(int var1) {
      return Internals.UNSAFE.getInt(this.ath + var1);
   }

   @Override
   public aJz cg(int var1, int var2) {
      Internals.UNSAFE.putInt(this.ath + var1, var2);
      return this;
   }

   @Override
   public float getFloat(int var1) {
      return Internals.UNSAFE.getFloat(this.ath + var1);
   }

   @Override
   public aJz p(int var1, float var2) {
      Internals.UNSAFE.putFloat(this.ath + var1, var2);
      return this;
   }

   @Override
   public double getDouble(int var1) {
      return Internals.UNSAFE.getDouble(this.ath + var1);
   }

   @Override
   public aJz a(int var1, double var2) {
      Internals.UNSAFE.putDouble(this.ath + var1, var2);
      return this;
   }

   @Override
   public long getLong(int var1) {
      return Internals.UNSAFE.getLong(this.ath + var1);
   }

   @Override
   public aJz a(int var1, long var2) {
      Internals.UNSAFE.putLong(this.ath + var1, var2);
      return this;
   }
}
