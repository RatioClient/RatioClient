package net.badlion.a;
import mc.*;

import java.util.Optional;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class apY extends aiQ {
   private final transient Ky apf = new KD(
      new KI(
            new KM()
               .d(new KJ(WY.BOLD + "Trophy Fish Exchange").c(WY.GOLD).l(1.1))
               .b(var0 -> var0.bq(2.0F).bu(0.0F))
               .a(
                  new KJ().cL("Inventory: ").c(WY.WHITE),
                  new KK(
                        new KG()
                           .b(new KF().cJ("MAGMA_FISH"))
                           .b(new KJ().cL("x").c(WY.GRAY))
                           .b(new KJ().r(() -> net.badlion.clientcommon.util.bv.aM(this.bNh)).c(WY.GOLD))
                     )
                     .v(() -> !this.bNg)
               )
               .a(
                  new KJ().cL("Sacks: ").c(WY.WHITE),
                  new KK(
                        new KG()
                           .b(new KF().cJ("MAGMA_FISH"))
                           .b(new KJ().cL("x").c(WY.GRAY))
                           .b(new KJ().r(() -> net.badlion.clientcommon.util.bv.aM(this.bNi)).c(WY.GOLD))
                     )
                     .v(() -> !this.bNg)
               )
         )
         .bx(2.0F)
   );
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);
   private transient boolean bNg;
   private transient int bNh;
   private transient int bNi;

   public apY() {
      super("TrophyFishExchange", aiO.FISHING_OTHER);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Show Trophy Fish Exchange Rate"), this.enabled);
   }

   @aiG
   private void d(fe var1) {
      this.a(this.apf, true);
   }

   @aiK(
      aDT = 10
   )
   private void aVI() {
      this.bNh = this.aVJ();
      this.bNi = this.aVK();
      this.bNg = true;
   }

   private int aVJ() {
      UP var1 = db.minecraft.UP();
      return var1 == null ? 0 : var1.YF().getContents().stream().mapToInt(var1x -> this.je(asA.ad(var1x)) * var1x.getStackSize()).sum();
   }

   private int aVK() {
      return ais.bhg.baD().entrySet().stream().mapToInt(var1 -> this.je(var1.getKey()) * var1.getValue()).sum();
   }

   private int je(String var1) {
      if (var1 == null) {
         return 0;
      } else {
         apZ var2 = this.jf(var1).orElse(null);
         if (var2 == null) {
            return 0;
         } else {
            String var3 = var1.replace("_" + var2, "");
            return aqa.ofId(var3).map(var1x -> var1x.getFillet(var2)).orElse(0);
         }
      }
   }

   private Optional<apZ> jf(String var1) {
      for (apZ var5 : apZ.values()) {
         if (var1.endsWith("_" + var5)) {
            return Optional.of(var5);
         }
      }

      return Optional.empty();
   }

   private boolean aVL() {
      if (!"Trophy Fishing".equals(asA.bbb().orElse(null))) {
         this.bNg = false;
         return false;
      } else {
         return true;
      }
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.aVL() && this.enabled.isTrue();
   }

   @Override
   protected f aDX() {
      return new d(l.MIDDLE_LEFT, 0.1F, 0.5F, 2.0F);
   }

   @Override
   public String aDP() {
      return LC.b("Show Trophy Fish Exchange Rate");
   }

   @Override
   public void disable() {
      this.enabled.setValue(false);
   }
}
