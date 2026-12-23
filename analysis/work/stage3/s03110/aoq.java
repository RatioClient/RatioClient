package net.badlion.a;
import mc.*;

import java.util.Optional;
import java.util.stream.Stream;

public abstract class aoq extends aiP {
   protected Optional<UI> aGR() {
      return ais.bhF.aGQ() && ais.bhF.aGJ() == aoU.RIFTSTALKER_BLOODFIEND ? ais.bhF.aGR() : Optional.empty();
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && asw.isInTheRift() && asw.getCurrentRiftArea() == asw.a.STILLGORE_CHATEAU;
   }

   protected Stream<String> aRr() {
      return this.P(0.2, 2.0, 1.0).map(UI::WN);
   }

   protected Stream<UI> P(double var1, double var3, double var5) {
      return this.Q(var1, var3, var5).filter(var0 -> var0.WL() && var0.WM() && var0.WN() != null);
   }

   protected Stream<UI> Q(double var1, double var3, double var5) {
      if (ais.bhF.aGQ() && ais.bhF.aGJ() == aoU.RIFTSTALKER_BLOODFIEND) {
         UI var7 = ais.bhF.aGS().orElse(null);
         if (var7 == null) {
            return Stream.empty();
         } else {
            double var8 = var7.lO() - var1 / 2.0;
            double var10 = var7.lP() - var3;
            double var12 = var7.lQ() - var1 / 2.0;
            double var14 = var3 + var5;
            return db.minecraft.kA().e(var8, var10, var12, var8 + var1, var10 + var14, var12 + var1).stream();
         }
      } else {
         return Stream.empty();
      }
   }
}
