package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class arj extends aiQ {
   private final transient Ky apf = new KD(
      new KI(new KG(KG.a.CENTER).b(new KF().cJ("PEST_REPELLENT").cV(true).j(1.5)).b(new KJ().r(() -> " " + this.bMN).t(() -> this.bMO))).bx(4.0F)
   );
   private transient String bMN = "";
   private transient WY bMO = WY.AQUA;
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(false);

   public arj() {
      super("PestRepellentDuration", aiO.HUD_OTHER);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Pest Repellent Duration"), this.enabled);
   }

   private long aZb() {
      return ais.bhA.iA("Pests").flatMap(var0 -> var0.iF("Repellent")).map(var0 -> {
         String[] var1 = var0.split(" ");
         if (var1.length < 2) {
            return 0;
         } else {
            String var2 = var1[1].replace("(", "").replace(")", "");
            return asA.kf(var2) * 1000;
         }
      }).orElse(0).intValue();
   }

   @aiG
   private void a(fC var1) {
      this.e(this.apf);
   }

   @aiK(
      aDT = 20
   )
   private void update() {
      long var1 = this.aZb();
      this.bMO = this.ag(var1);
      this.bMN = this.af(var1);
   }

   private String af(long var1) {
      return var1 <= 0L ? LC.b("Expired!") : var1 / 60000L + "m";
   }

   private WY ag(long var1) {
      if (var1 <= 0L) {
         return WY.RED;
      } else {
         return var1 <= 600000L ? WY.YELLOW : WY.GREEN;
      }
   }

   @Override
   protected f aDX() {
      return new d(l.TOP_RIGHT, 0.9953125F, 0.6F, 2.0F);
   }

   @Override
   public String aDP() {
      return LC.b("Pest Repellent Duration");
   }

   @Override
   public void disable() {
      this.enabled.setFalse();
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.isTrue();
   }
}
