package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Yv;
import net.badlion.a.Zl;
import net.badlion.a.aBP;
import net.badlion.a.fC;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableDouble;

public abstract class c extends Ys {
   protected transient long tick = System.nanoTime();
   @aBP
   protected MutableDouble rotateSpeed = new MutableDouble(1.0);

   public c() {
      super(LC.cW("Item Physics"), LC.cW("Better item physics"), false, Yv.VISUAL);
      this.iconDimension = new net.badlion.clientcommon.util.aU(83, 78);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013991299-Item-Physics-Mod");
      this.names.add("3D Items");
      this.forceAddMod = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.RENDER_GAME);
      super.init();
   }

   @Override
   public void reset() {
      this.rotateSpeed.setValue(1.0);
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && !((fC)var1).lw()) {
         this.tick = System.nanoTime();
      }

      super.onEvent(var1);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL).a(new Zl(LC.b("Rotate Speed"), this.rotateSpeed, 0.0F, 5.0F, 0.1F));
      return var3.r(this);
   }
}
