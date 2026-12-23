package net.badlion.a;
import mc.*;

import java.util.Collections;
import net.badlion.clientcommon.main.Launch;

public class EY extends Ay<EY> {
   private final aCU Cf;
   private final Ab<?> aft;

   public EY(aCU var1) {
      this.Cf = var1;
      this.aft = new Ab();
      BW var2 = new BW(0.0F, true).bQ(false).bP(true).ay(15.0F);
      var2.o(Collections.singletonList(var1));
      var2.h(db.getInstance().fo().Q(Launch.BADLION_UUID));
      this.bU("button default-outline default-rounding");
      this.d(
         new zu[]{
            ((Ab)new Ab().bT("premium-cloak-selection-container-element"))
               .d(
                  new zu[]{
                     var2.bT("cloak-reward-selection-player-element"),
                     this.aft
                        .bT("cloak-reward-selection-bottom-part")
                        .d(new zu[]{new zy(var1.getName()).g(new aCN(-741078)).bT("cloak-reward-selection-bottom-text")})
                  }
               )
         }
      );
   }

   public aCU Eq() {
      return this.Cf;
   }

   public void Er() {
      this.bT("premium-cloak-selection-container-element-selected");
      this.aft.bT("cloak-reward-selection-bottom-part-color");
   }

   public void Es() {
      this.bU("premium-cloak-selection-container-element-selected");
      this.aft.bU("cloak-reward-selection-bottom-part-color");
   }
}
