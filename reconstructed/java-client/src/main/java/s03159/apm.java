package net.badlion.a;
import mc.*;


public class apm implements Comparable<apm> {
   private String Nb;
   private String effect;
   private int bFt;

   public apm(String var1, String var2) {
      this.effect = var1;
      this.Nb = var2;
      String[] var3 = var2.split(":");
      this.bFt = 0;

      for (int var4 = var3.length; var4 > 0; var4--) {
         this.bFt = (int)(this.bFt + Integer.parseInt(var3[var4 - 1]) * Math.pow(60.0, var3.length - var4));
      }
   }

   public void iH(String var1) {
      this.effect = var1;
   }

   public String aSM() {
      return this.effect;
   }

   public String aSN() {
      return "§r" + this.Nb;
   }

   public int aSO() {
      return this.bFt;
   }

   public int a(apm var1) {
      int var2 = var1.aSO() - this.aSO();
      return Math.abs(var2) <= 1 ? WY.getTextWithoutFormattingCodes(var1.aSM()).compareTo(WY.getTextWithoutFormattingCodes(this.aSM())) : var2;
   }

   @Override
   public int compareTo(apm var1) {
      return this.a(var1);
   }
}
