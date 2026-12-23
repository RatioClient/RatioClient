package net.badlion.a;
import mc.*;

public class aeg {
   protected aej aYu;
   private byte[] aYv;
   private short[] aYw;
   private int[] aYx;
   protected int len;

   public aeg() {
      this(8);
   }

   public aeg(int var1) {
      this(var1, aej.BYTE);
   }

   public aeg(aej var1) {
      this(8, var1);
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public aeg(int var1, aej var2) {
      this.aYu = var2;
      switch (var2) {
         case BYTE:
            this.aYv = new byte[var1];
            break;
         case SHORT:
            this.aYw = new short[var1];
            break;
         case INTEGER:
            this.aYx = new int[var1];
      }
   }

   public void put(int var1, int var2) {
      int var3 = this.getCapacity();
      if (var1 >= var3) {
         this.resize(Math.max(var1 + 1, Math.max(var3 << 1, 8)));
      }

      aej var4 = aej.minContaining(var2);
      if (var4.ordinal() > this.aYu.ordinal()) {
         this.a(var4, this.getCapacity());
      }

      switch (this.aYu) {
         case BYTE:
            this.aYv[var1] = (byte)var2;
            break;
         case SHORT:
            this.aYw[var1] = (short)var2;
            break;
         case INTEGER:
            this.aYx[var1] = var2;
      }

      if (var1 + 1 > this.len) {
         this.len = var1 + 1;
      }
   }

   public void push(int var1) {
      this.put(this.len, var1);
   }

   protected void resize(int var1) {
      this.a(this.aYu, var1);
   }

   public void a(aej var1, int var2) {
      switch (var1) {
         case BYTE:
            this.ev(var2);
            return;
         case SHORT:
            this.ew(var2);
            return;
         case INTEGER:
            this.ex(var2);
            return;
         default:
            throw new IllegalStateException();
      }
   }

   private void ev(int var1) {
      byte[] var2 = new byte[var1];
      switch (this.aYu) {
         case BYTE:
            System.arraycopy(this.aYv, 0, var2, 0, this.aYv.length);
            break;
         case SHORT:
            for (int var4 = 0; var4 < this.aYw.length; var4++) {
               var2[var4] = this.a(this.aYw[var4]);
            }

            this.aYw = null;
            break;
         case INTEGER:
            for (int var3 = 0; var3 < this.aYx.length; var3++) {
               var2[var3] = this.ey(this.aYx[var3]);
            }

            this.aYx = null;
      }

      this.aYv = var2;
      this.aYu = aej.BYTE;
   }

   private void ew(int var1) {
      short[] var2 = new short[var1];
      switch (this.aYu) {
         case BYTE:
            for (int var4 = 0; var4 < this.aYv.length; var4++) {
               var2[var4] = this.d(this.aYv[var4]);
            }

            this.aYv = null;
            break;
         case SHORT:
            System.arraycopy(this.aYw, 0, var2, 0, this.aYw.length);
            break;
         case INTEGER:
            for (int var3 = 0; var3 < this.aYx.length; var3++) {
               var2[var3] = this.ez(this.aYx[var3]);
            }

            this.aYx = null;
      }

      this.aYw = var2;
      this.aYu = aej.SHORT;
   }

   private void ex(int var1) {
      int[] var2 = new int[var1];
      switch (this.aYu) {
         case BYTE:
            for (int var4 = 0; var4 < this.aYv.length; var4++) {
               var2[var4] = this.toInt(this.aYv[var4]);
            }

            this.aYv = null;
            break;
         case SHORT:
            for (int var3 = 0; var3 < this.aYw.length; var3++) {
               var2[var3] = this.b(this.aYw[var3]);
            }

            this.aYw = null;
            break;
         case INTEGER:
            System.arraycopy(this.aYx, 0, var2, 0, this.aYx.length);
      }

      this.aYx = var2;
      this.aYu = aej.INTEGER;
   }

   protected int getCapacity() {
      switch (this.aYu) {
         case BYTE:
            return this.aYv.length;
         case SHORT:
            return this.aYw.length;
         case INTEGER:
            return this.aYx.length;
         default:
            throw new IllegalStateException();
      }
   }

   public int get(int var1) {
      switch (this.aYu) {
         case BYTE:
            return this.aYv[var1];
         case SHORT:
            return this.aYw[var1];
         case INTEGER:
            return this.aYx[var1];
         default:
            throw new IllegalStateException();
      }
   }

   protected byte a(short var1) {
      return (byte)var1;
   }

   protected byte ey(int var1) {
      return (byte)var1;
   }

   protected short d(byte var1) {
      return var1;
   }

   protected short ez(int var1) {
      return (short)var1;
   }

   protected int toInt(byte var1) {
      return var1;
   }

   protected int b(short var1) {
      return var1;
   }

   public aej auX() {
      return this.aYu;
   }

   public int size() {
      return this.len;
   }
}
