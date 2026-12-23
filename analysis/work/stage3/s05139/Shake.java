package net.badlion.clientcommon.mods.misc.replay.effects.impl;
import mc.*;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.util.Random;
import net.badlion.a.LC;
import net.badlion.a.aBP;
import net.badlion.a.agS;
import net.badlion.a.ahU;
import net.badlion.a.ty;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBP
public class Shake extends agS {
   private final Random random = new Random();
   @aBP
   private final MutableDouble intensity = new MutableDouble(1.0);

   public Shake(long var1, long var3) {
      super(var1, var3);
      this.effectFrameColor.setColor(-11114078);
   }

   @Override
   public zu<?> getSettings(boolean var1) {
      zu var2 = new zt().bT("replay-effects-effect-entry");
      ty var3 = new ty(this, LC.cW("Shake Effect"));
      zt var4 = var3.a(LC.cW("Intensity"), this.intensity, -2.5F, 2.5F, 0.01F);
      if (var1) {
         return var4;
      } else {
         var3.d(new zu[]{var4}).wF();
         var2.d(var3);
         return var2;
      }
   }

   @Override
   public void applyEffect(long var1) {
      if (!this.isNotInRange(var1)) {
         ahU.cS(ahU.aBC() + this.random.nextInt(2) - this.intensity.floatValue());
      }
   }

   @Override
   public String getEffectSettings() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("intensity", this.intensity.floatValue());
      return var1.toString();
   }

   @Override
   public void deserialize(String var1) {
      JsonObject var2 = new JsonParser().parse(var1).getAsJsonObject();
      this.intensity.setValue(var2.get("intensity").getAsDouble());
   }
}
