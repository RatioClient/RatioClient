package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class aon extends aiP {
   @aBP
   @aiR
   private final aom effigyWaypoints = new aom();
   @aBP
   @aiR
   private final aop vampireSlayerBox = new aop();
   @aBP
   @aiR
   private final aos vampireSlayerSteakStakeAlert = new aos();
   @aBP
   @aiR
   private final aot vampireSlayerTwinclawsAlert = new aot();
   @aBP
   @aiR
   private final aor vampireSlayerKillerSpringHighlight = new aor();
   @aBP
   @aiR
   private final aoo vampireSlayerBloodIchorHighlight = new aoo();

   public aon() {
      super(aiO.RIFT);
   }

   @Override
   public List<YN<?, ?>> D(Runnable var1) {
      return Collections.singletonList(this.B(var1));
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      ArrayList var2 = new ArrayList();
      this.aDW().forEach(var2x -> var2.addAll(var2x.D(var1)));
      return new alo(LC.b("Vampire Slayer"), this.aDV(), var1).ae(var2);
   }
}
