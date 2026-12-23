package net.badlion.a;
import mc.*;

public class zU<T extends zU<?>> extends Ah<T> {
   private final int Xh;
   private final int Xi;
   private final int Xj;
   private int Xk = 0;
   private int index = 0;
   private boolean enabled = false;
   private String Xl;
   private String Xm;

   public zU(int var1, int var2, int var3, String var4) {
      super(var4);
      this.Xh = var1;
      this.Xi = var2;
      this.Xj = var3;
      StringBuilder var5 = new StringBuilder(var4);

      for (int var6 = 0; var6 < this.Xj; var6++) {
         var5.append(" ");
      }

      this.Xl = var5.toString();
      this.Xm = WY.stripColorCodesIncludingInvalid(this.Xl);
      this.c(Kc.TICK);
   }

   @Override
   public void tick() {
      if (this.enabled) {
         this.Xk++;
         if (this.Xk % this.Xh == 0) {
            this.BK();
         }

         if (this.Xk == 20) {
            this.Xk = 0;
         }
      }
   }

   public String BJ() {
      int var1 = this.Xm.length();
      if (var1 < this.Xi) {
         return this.Xm;
      } else {
         return this.index + this.Xi > var1
            ? this.Xm.substring(this.index) + this.Xm.substring(0, Math.min(this.Xi - (var1 - this.index), var1))
            : this.Xm.substring(this.index, this.index + this.Xi);
      }
   }

   public void bX(String var1) {
      if (!this.enabled) {
         this.ca(var1);
      } else if (var1.length() < this.Xi) {
         this.enabled = false;
         this.ca(var1);
      } else {
         StringBuilder var2 = new StringBuilder(var1);

         for (int var3 = 0; var3 < this.Xj; var3++) {
            var2.append(" ");
         }

         this.Xl = var2.toString();
         this.Xm = WY.stripColorCodesIncludingInvalid(this.Xl);
      }
   }

   public void BK() {
      if (this.enabled) {
         this.index++;
         if (this.index >= this.Xm.length()) {
            this.index = 0;
         }

         WY var1 = WY.RESET;
         char[] var2 = this.Xl.toCharArray();

         for (int var3 = 0; var3 < var2.length; var3++) {
            if (var2[var3] == 167) {
               if (var3 + 1 > var2.length) {
                  break;
               }

               char var4 = var2[var3 + 1];
               WY var5 = WY.fromFormattingCode(var4);
               if (var5 != null) {
                  var1 = var5;
                  break;
               }
            }
         }

         this.ca(var1 + this.BJ());
      }
   }

   public void bw(boolean var1) {
      this.enabled = var1;
      if (!this.enabled) {
         this.ca(this.Xl);
      }
   }

   public String BL() {
      return !this.enabled ? this.text : this.Xl;
   }

   public int BM() {
      return this.Xi;
   }
}
