package net.badlion.a;
import mc.*;

import java.text.DecimalFormat;
import java.text.NumberFormat;
import java.util.Locale;

@aBN
public class ady implements Comparable<ady> {
   private static final DecimalFormat FORMAT = (DecimalFormat)NumberFormat.getInstance(Locale.US);
   private int coinsSent;
   private int coinsReceived;

   public ady(int var1, int var2) {
      this.coinsSent = var1;
      this.coinsReceived = var2;
   }

   public ady(ady var1) {
      this.coinsSent = var1.coinsSent;
      this.coinsReceived = var1.coinsReceived;
   }

   public String atQ() {
      return FORMAT.format(this.atR());
   }

   public int atR() {
      return this.coinsSent + this.coinsReceived;
   }

   public String atS() {
      return FORMAT.format(this.coinsSent);
   }

   public int atT() {
      return this.coinsSent;
   }

   public void ek(int var1) {
      this.coinsSent += var1;
   }

   public String atU() {
      return FORMAT.format(this.coinsReceived);
   }

   public int atV() {
      return this.coinsReceived;
   }

   public void el(int var1) {
      this.coinsReceived += var1;
   }

   public ady a(ady var1) {
      this.coinsSent = this.coinsSent + var1.coinsSent;
      this.coinsReceived = this.coinsReceived + var1.coinsReceived;
      return this;
   }

   public int b(ady var1) {
      return Integer.compare(this.atR(), var1.atR());
   }
}
