package net.badlion.a;
import mc.*;

import java.util.Arrays;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class arf extends aiQ {
   @aBP
   @aiM
   private MutableBoolean timerEnabled = new MutableBoolean(false);
   @aBP
   @aiM
   private MutableBoolean iconOnly = new MutableBoolean(false);
   @aBP
   @aiM
   private aCN backgroundColor = new aCN(Integer.MIN_VALUE);
   @aBP
   @aiM
   private WY prefixColor = WY.WHITE;
   @aBP
   @aiM
   private WY timerColor = WY.WHITE;
   private transient long bSd = 0L;
   private final transient Ky bHD = new KD(
         new KI(
               new KG(KG.a.CENTER)
                  .b(new KF().cJ("SPRAYONATOR").j(() -> this.iconOnly.isTrue() ? 3.0 : 1.25).cV(true))
                  .b(new KK(new KI(new KJ().r(() -> LC.b("Last Pest:")).t(() -> this.prefixColor)).by(2.0F)).v(() -> this.iconOnly.isTrue()))
                  .b(new KI(new KJ().r(() -> {
                     long var1 = this.bSd == 0L ? 0L : System.currentTimeMillis() - this.bSd;
                     return " " + net.badlion.clientcommon.util.ct.formatTime(var1);
                  }).t(() -> this.bSd == 0L ? WY.RED : this.timerColor)).o(() -> this.iconOnly.isTrue() ? 1.0F : 0.0F))
            )
            .bx(4.0F)
      )
      .g(() -> this.backgroundColor);
   @aiG
   private transient ajZ.a bSe = new ajZ.a().aHW().a(ake.STARTS_WITH).ab(Arrays.asList("GROSS! ", "EWW! ", "YUCK! ")).aHU().a((var1, var2) -> {
      String var3 = var1.bqz;
      if (var3.contains("Pest") && !var3.contains("While you were offline")) {
         this.bSd = System.currentTimeMillis();
      }
   });

   public arf() {
      super("PestTimer", aiO.FARMING);
   }

   @aiG
   private void d(fX var1) {
      this.bSd = 0L;
   }

   @aiG
   private void c(fC var1) {
      this.e(this.bHD);
   }

   @Override
   protected f aDX() {
      return new d(l.TOP_RIGHT, 0.9953125F, 0.56666666F, 2.0F);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new alo(new Zh(LC.b("Pest Spawn Timer"), this.timerEnabled, var1x -> var1.run()), this.aDV(), var1)
         .b(
            this.timerEnabled.isTrue(),
            new Zh(LC.b("Compact Mode"), this.iconOnly, var1x -> var1.run()),
            new Zs(LC.b("Background Color"), this.backgroundColor)
         )
         .b(this.iconOnly.isFalse(), new Zi(LC.b("Prefix Color"), this.prefixColor, var1x -> this.prefixColor = var1x))
         .b(new Zi(LC.b("Timer Color"), this.timerColor, var1x -> this.timerColor = var1x));
   }

   @Override
   public String aDP() {
      return LC.b("Pest Spawn Timer");
   }

   @Override
   public void disable() {
      this.timerEnabled.setFalse();
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && asw.getCurrentLocation() == asw.THE_GARDEN && this.timerEnabled.isTrue();
   }
}
