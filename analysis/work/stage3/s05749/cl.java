package net.badlion.clientcommon.util;
import mc.*;

public final class cl {
   public String input;
   public int startIndex;
   public int endIndex;

   public cl(String var1, int var2, int var3) {
      this.input = var1;
      this.startIndex = var2;
      this.endIndex = var3;
   }

   public cl(String var1) {
      this(var1, 0, var1.length());
   }

   public cl() {
   }

   public int parseInt() {
      return bx.parseInt(this.input, this.startIndex, this.endIndex);
   }

   public float bDg() {
      return bx.i(this.input, this.startIndex, this.endIndex);
   }

   @Override
   public String toString() {
      return this.input.substring(this.startIndex, this.endIndex);
   }

   public cl mG(String var1) {
      this.input = var1;
      this.startIndex = 0;
      this.endIndex = var1.length();
      return this;
   }

   public cl bDh() {
      return new cl(this.input, this.startIndex, this.endIndex);
   }
}
