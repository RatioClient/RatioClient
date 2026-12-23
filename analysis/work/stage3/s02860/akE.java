package net.badlion.a;
import mc.*;

public class akE {
   private String name;
   private akA btj;
   private WY btl;
   private int bjT;

   public akE(String var1) {
      this.name = var1;
   }

   public akE(String var1, akA var2, WY var3, int var4) {
      this.name = var1;
      this.btj = var2;
      this.btl = var3;
      this.bjT = var4;
   }

   public boolean aJE() {
      return this.btl == WY.YELLOW;
   }

   public boolean isCritical() {
      return this.btl == WY.RED && this.bjT > 0;
   }

   public boolean aJF() {
      return this.bjT == 0;
   }

   public String getName() {
      return this.name;
   }

   public akA aJD() {
      return this.btj;
   }

   public void I(WY var1) {
      this.btl = var1;
   }

   public int aEw() {
      return this.bjT;
   }

   public void fv(int var1) {
      this.bjT = var1;
   }
}
