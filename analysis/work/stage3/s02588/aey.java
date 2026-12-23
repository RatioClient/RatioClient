package net.badlion.a;
import mc.*;

public class aey {
   private final aeD aZA = new aeD();
   private final aeD aZB = new aeD();
   private final adV aZC;
   private boolean aZD;

   public aey(adV var1) {
      this.aZC = var1;
   }

   public aeD avr() {
      this.aZD = true;
      return this.aZA;
   }

   public aeD avs() {
      this.aZD = true;
      return this.aZB;
   }

   public boolean avt() {
      boolean var1 = this.aZD;
      this.aZD = false;
      return var1;
   }

   public adV auV() {
      return this.aZC;
   }

   public void a(int var1, aev var2) {
      var2.a(this.aZC.auT() * 63 * 16 * 8, this.aZC.auU() * 63 * 16 * 8, 1.0F, () -> this.aZA.eQ(var1));
   }

   public void b(int var1, aev var2) {
      var2.a(this.aZC.auT() * 63 * 16 * 8, this.aZC.auU() * 63 * 16 * 8, aeq.ava() / 255.0F, () -> this.aZB.eQ(var1));
   }

   public void eO(boolean var1) {
      this.aZA.eO(var1);
      this.aZB.eO(var1);
   }

   public void avu() {
      this.aZB.avH();
      this.aZA.flip();
      this.aZB.flip();
   }

   public void delete() {
      this.aZA.delete();
      this.aZB.delete();
   }
}
