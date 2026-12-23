package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.mods.misc.replay.effects.impl.Shake;
import net.badlion.clientcommon.mods.misc.replay.effects.impl.Zoom;

public class tL extends tN {
   public tL() {
      this.p(this.wH());
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   @Override
   protected zu<?> wH() {
      Ab var1 = (Ab)new Ab().bT("replay-effects-menu-center-container");
      Shake var2 = new Shake(0L, 500L);
      Zoom var3 = new Zoom(0L, 500L);
      var1.d(new zu[]{var2.getSettings(false)});
      var1.d(new zu[]{var3.getSettings(false)});
      return new zt().bT("replay-effects-menu-container").d(new zu[]{new Aa(LC.b("Effects")).d(new tM(this)), var1});
   }
}
