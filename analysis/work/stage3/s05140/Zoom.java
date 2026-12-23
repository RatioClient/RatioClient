package net.badlion.clientcommon.mods.misc.replay.effects.impl;
import mc.*;

import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import net.badlion.a.LC;
import net.badlion.a.aBP;
import net.badlion.a.agS;
import net.badlion.a.ahU;
import net.badlion.a.ty;
import net.badlion.a.zt;
import net.badlion.a.zu;
import org.apache.commons.lang3.mutable.MutableDouble;

@aBP
public class Zoom extends agS {
   private final double initialFOV = ahU.aBE();
   @aBP
   private final MutableDouble cameraZoom = new MutableDouble(30.0);

   public Zoom(long var1, long var3) {
      super(var1, var3);
      this.effectFrameColor.setColor(-11678004);
   }

   @Override
   public zu<?> getSettings(boolean var1) {
      zu var2 = new zt().bT("replay-effects-effect-entry");
      ty var3 = new ty(this, LC.cW("Zoom Effect"));
      zt var4 = var3.a(LC.cW("Zoom"), this.cameraZoom, 30.0F, 110.0F, 0.01F);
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
         float var3 = (float)this.initialFOV;
         float var4 = this.cameraZoom.floatValue();
         long var5 = this.start.longValue();
         long var7 = this.end.longValue();
         float var9 = var3 + (var4 - var3) / (float)(var7 - var5) * (float)(var1 - var5);
         ahU.cT(var9);
      }
   }

   @Override
   public String getEffectSettings() {
      JsonObject var1 = new JsonObject();
      var1.addProperty("cameraZoom", this.cameraZoom.doubleValue());
      return var1.toString();
   }

   @Override
   public void deserialize(String var1) {
      JsonObject var2 = new JsonParser().parse(var1).getAsJsonObject();
      this.cameraZoom.setValue(var2.get("cameraZoom").getAsDouble());
   }
}
