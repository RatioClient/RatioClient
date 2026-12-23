package net.badlion.clientcommon.emotes.emotes.spring;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class WateringCanEmote extends PropEmote {
   public WateringCanEmote() {
      this.props(new String[]{"prop_flower_dirt", "prop_watering_can", "prop_flowers"});
   }

   @Override
   public void startAnimation(eH var1) {
      super.startAnimation(var1);
      var1.q("prop_flower_dirt").texture = db.jd.dY(this.version().is1_14AndUp() ? "textures/block/dirt.png" : "textures/blocks/dirt.png");
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 > 10 && var3 < 50 && var3 % 5 == 0) {
         Vector4f var5 = this.position(var1, var2, "misc_bone_2", 0.0F, 0.0F, 0.0F, var4);
         var1.a(aOk.WATER_DROP, (double)var5.x, var5.y + 0.2, (double)var5.z, 0.0, 0.0, 0.0);
      }
   }
}
