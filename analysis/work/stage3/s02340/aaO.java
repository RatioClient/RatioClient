package net.badlion.a;
import mc.*;

import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

@aBX(
   bpW = "3.9"
)
public class aaO extends Ys {
   private static final String aTL = "/who";
   private static final String aTM = "/map";
   @aBP
   private final MutableBoolean runAutoMap = new MutableBoolean(false);

   public aaO() {
      super(LC.cW("AutoWho"), LC.cW("Automatically type /who when joining Bedwars"), false, Yv.HYPIXEL);
      this.forceNoLiteIcon = true;
      this.setSection(ayT.cor);
   }

   @Override
   public void init() {
      super.init();
      this.registerEvent(net.badlion.clientcommon.event.a.HYPIXEL_CHANGE_LOCATION);
   }

   @Override
   public void reset() {
      super.reset();
      this.runAutoMap.setValue(false);
      this.refreshSettingsPage();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled() && this.getActiveModProfile().getHypixelDetector().atA() && var1 instanceof fj) {
         fj var2 = (fj)var1;
         aKv.b var3 = var2.kQ();
         if (var3 != null && var3.bEk() != null) {
            UP var4 = db.minecraft.UP();
            if (var4 != null) {
               Vg var5 = var4.YF().cJ(8);
               if (!var5.isEmpty() && var5.kC() != null) {
                  if (var5.kC().aaz() && var3.bEk().equals("BEDWARS") && var3.beL() != null) {
                     this.fj("/who");
                     if (this.runAutoMap.isTrue()) {
                        this.fj("/map");
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL).a(new Zh(LC.b("Auto Map"), LC.b("Run the command {0} when the game starts.", "/map"), this.runAutoMap));
      return var3.r(this);
   }

   private void fj(String var1) {
      db.getInstance().fs().push(var1);
   }
}
