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
public class PuddleEmote extends PropEmote {
   public PuddleEmote() {
      this.props(new String[]{"prop_umbrella"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 == 18 || var3 == 24 || var3 == 30 || var3 == 36) {
         Vector4f var5 = this.position(var1, var2, "anchor", 0.0F, 0.0F, 0.0F, var4);
         var5.sub(0.0F, 0.5F, 0.0F, 0.0F);
         byte var6 = 10;

         for (int var7 = 0; var7 < var6; var7++) {
            var1.a(
               aOk.WATER_DROP,
               var5.x + (Emote.rand.nextDouble() - 0.5),
               (double)var5.y,
               var5.z + (Emote.rand.nextDouble() - 0.5),
               Emote.rand.nextDouble() * 0.05F,
               Emote.rand.nextDouble() * 0.05F,
               Emote.rand.nextDouble() * 0.05F
            );
         }
      }
   }
}
