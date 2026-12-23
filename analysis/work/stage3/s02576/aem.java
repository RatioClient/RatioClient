package net.badlion.a;
import mc.*;

public class aem extends aeg {
   public aem() {
   }

   public aem(int var1) {
      super(var1);
   }

   public aem(aej var1) {
      super(var1);
   }

   public aem(int var1, aej var2) {
      super(var1, var2);
   }

   public aem auY() {
      int var1 = this.getCapacity();

      for (int var2 = 0; var2 < var1; var2++) {
         this.put(var2, 0);
      }

      return this;
   }

   @Override
   public void put(int var1, int var2) {
      aej var3 = aej.minUnsignedContaining(var2);
      if (var3.ordinal() > this.aYu.ordinal()) {
         this.a(var3, this.getCapacity());
      }

      int var4 = this.aYu == aej.INTEGER ? 0 : this.aYu.unsignedOffset();
      super.put(var1, var2 + var4);
   }

   @Override
   public int get(int var1) {
      int var2 = this.aYu == aej.INTEGER ? 0 : this.aYu.unsignedOffset();
      return super.get(var1) - var2;
   }

   @Override
   protected byte a(short var1) {
      return (byte)(var1 - aej.SHORT.unsignedOffset() + aej.BYTE.unsignedOffset());
   }

   @Override
   protected byte ey(int var1) {
      return (byte)(var1 + aej.BYTE.unsignedOffset());
   }

   @Override
   protected short d(byte var1) {
      return (short)(var1 - aej.BYTE.unsignedOffset() + aej.SHORT.unsignedOffset());
   }

   @Override
   protected short ez(int var1) {
      return (short)(var1 + aej.SHORT.unsignedOffset());
   }

   @Override
   protected int toInt(byte var1) {
      return var1 - aej.BYTE.unsignedOffset();
   }

   @Override
   protected int b(short var1) {
      return var1 - aej.SHORT.unsignedOffset();
   }

   public int eA(int var1) {
      return super.get(var1);
   }

   public void bi(int var1, int var2) {
      super.put(var1, var2);
   }
}
