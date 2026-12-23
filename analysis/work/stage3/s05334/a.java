package net.badlion.clientcommon.mods.render;
import mc.*;

import net.badlion.a.aBP;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.mutable.MutableDouble;

public abstract class a {
   @aBP
   protected MutableDouble opacity = new MutableDouble(0.0);
   @aBP
   protected MutableBoolean enabled = new MutableBoolean(false);

   public boolean isEnabled() {
      boolean var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getPackTweaks().isEnabled();
      return var1 && this.enabled.getValue();
   }

   public void reset() {
      this.enabled.setValue(false);
      this.opacity.setValue(0.0);
   }

   @aBP
   public abstract void setupWaterFog(Object var1);

   public MutableBoolean getEnabled() {
      return this.enabled;
   }

   public MutableDouble getOpacity() {
      return this.opacity;
   }
}
