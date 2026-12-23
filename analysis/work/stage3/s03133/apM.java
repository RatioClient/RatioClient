package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.StringUtils;

public class apM {
   private final String productId;
   private double bMy;
   private double bMz;
   private long bMA;
   private long bMB;
   private double bMC;
   private double bMD;

   public apM(String var1, double var2, double var4, long var6, long var8) {
      this.productId = var1;
      this.bMy = var2;
      this.bMz = var4;
      this.bMA = var6;
      this.bMB = var8;
   }

   public void ai(double var1) {
      this.bMy = var1;
   }

   public void ad(long var1) {
      this.bMA = var1;
   }

   public void aj(double var1) {
      this.bMD = var1;
   }

   public void ak(double var1) {
      this.bMC = var1;
   }

   public void al(double var1) {
      this.bMz = var1;
   }

   public void ae(long var1) {
      this.bMB = var1;
   }

   public String aVp() {
      if (this.productId.contains("_") || StringUtils.isAllUpperCase(this.productId)) {
         aoH var1 = ais.bhx.aFK().get(this.productId);
         if (var1 != null) {
            return var1.BB().getDisplayName();
         }
      }

      return this.productId;
   }

   public long aVq() {
      return this.bMA;
   }

   public long aVr() {
      return this.bMB;
   }

   public double aVs() {
      return this.bMy;
   }

   public double aVt() {
      return this.bMD;
   }

   public double aVu() {
      return this.bMC;
   }

   public double aVv() {
      return this.bMz;
   }
}
