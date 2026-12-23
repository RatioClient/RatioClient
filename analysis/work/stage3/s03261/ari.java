package net.badlion.a;
import mc.*;

import java.util.Optional;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ari extends aiQ {
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(false);
   @aBP
   @aiM
   private aCN backgroundColor = new aCN(Integer.MIN_VALUE);
   @aBP
   @aiM
   private WY prefixColor = WY.WHITE;
   @aBP
   @aiM
   private WY valueColor = WY.WHITE;
   private transient int bSr = 0;
   private transient long bSs = -1L;
   private final transient Ky bHD = new KD(
         new KI(
               new KG(true)
                  .b(
                     new KG()
                        .b(new KI(new KJ().r(() -> LC.b("Visitors:{0}", " ")).t(() -> this.prefixColor)).by(2.0F))
                        .b(new KJ().r(() -> String.valueOf(this.bSr)).t(() -> this.valueColor))
                  )
                  .b(new KG().b(new KI(new KJ().r(() -> WY.STRIKETHROUGH + "---------------").t(() -> this.prefixColor)).by(2.0F)))
                  .b(new KG().b(new KK(new KI(new KJ().r(() -> LC.b("Next Visitor:")).t(() -> this.prefixColor)).by(2.0F)).v(this::aYR)))
                  .b(
                     new KG()
                        .b(
                           new KI(
                                 new KJ()
                                    .r(() -> this.bSs <= -1L ? LC.b("Queue Full!") : LC.b("Regular:{0}", " "))
                                    .t(() -> this.aYR() ? WY.RED : this.prefixColor)
                              )
                              .by(2.0F)
                        )
                        .b(
                           new KG(true)
                              .b(
                                 new KK(new KJ().r(() -> net.badlion.clientcommon.util.ct.a(this.bSs, true)).t(() -> this.aYR() ? WY.RED : this.valueColor))
                                    .v(() -> this.bSs <= -1L)
                              )
                        )
                  )
                  .b(
                     new KK(
                           new KG()
                              .b(new KI(new KJ().r(() -> LC.b("Active:{0}", " ")).t(() -> this.prefixColor)).by(2.0F))
                              .b(new KJ().r(() -> net.badlion.clientcommon.util.ct.a(this.bSs / 3L, true)).t(() -> this.valueColor))
                        )
                        .v(this::aYR)
                  )
            )
            .bx(4.0F)
      )
      .g(() -> this.backgroundColor);

   public ari() {
      super("GardenVisitorDisplay", aiO.FARMING);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new alo(new Zh(LC.b("Visitor Display"), this.enabled, var1x -> var1.run()), this.aDV(), var1)
         .b(
            this.enabled.isTrue(),
            new Zs(LC.b("Background Color"), this.backgroundColor),
            new Zi(LC.b("Prefix Color"), this.prefixColor, var1x -> this.prefixColor = var1x),
            new Zi(LC.b("Value Color"), this.valueColor, var1x -> this.valueColor = var1x)
         );
   }

   @aiG
   private void d(fX var1) {
      this.bSs = -1L;
   }

   @aiG
   private void c(fC var1) {
      this.e(this.bHD);
   }

   @aiK(
      aDT = 5
   )
   private void aXE() {
      Optional var1 = ais.bhA.iA("Visitors");
      if (var1.isPresent()) {
         apl var2 = (apl)var1.get();
         this.bSr = (int)var2.aSK().stream().filter(var0 -> !var0.trim().startsWith("Next Visitor: ")).count();
         Optional var3 = var2.iF("Next Visitor");
         if (!var3.isPresent()) {
            this.bSs = -1L;
         } else {
            String var4 = (String)var3.get();
            int var5 = asA.kf(var4);
            if (var5 == 0) {
               this.bSs = -1L;
            } else {
               this.bSs = var5 * 1000L;
            }
         }
      }
   }

   @Override
   protected f aDX() {
      return new d(l.TOP_RIGHT, 0.9953125F, 0.56666666F, 2.0F);
   }

   @Override
   public String aDP() {
      return LC.b("Visitor Display");
   }

   @Override
   public void disable() {
      this.enabled.setFalse();
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && asw.getCurrentLocation() == asw.THE_GARDEN && this.enabled.isTrue();
   }

   private boolean aYR() {
      return this.bSs == -1L;
   }
}
