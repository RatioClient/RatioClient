package net.badlion.clientcommon.emotes.emotes.autumn;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class RainEmote extends PropEmote {
   public RainEmote() {
      this.props(new String[]{"prop_umbrella_2"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 > 20 && var3 < 105) {
         Vector4f var5 = this.position(var1, var2, "anchor", 0.0F, 0.0F, 0.0F, var4);
         var5.add(0.0F, 4.0F, 0.0F, 0.0F);
         int var6 = Emote.rand.nextInt(12);

         for (int var7 = 0; var7 < var6; var7++) {
            var1.a(
               aOk.WATER_DROP,
               var5.x + Math.max(Emote.rand.nextDouble(), 0.25) * (Emote.rand.nextBoolean() ? -1 : 1) * 2.5,
               (double)var5.y,
               var5.z + Math.max(Emote.rand.nextDouble(), 0.25) * (Emote.rand.nextBoolean() ? -1 : 1) * 2.5,
               0.0,
               0.0,
               0.0
            );
         }
      }
   }
}
