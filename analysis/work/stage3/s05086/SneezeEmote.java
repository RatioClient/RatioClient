package net.badlion.clientcommon.emotes.emotes.emoticons;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@aBP
public class SneezeEmote extends Emote {
   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      super.progressAnimation(var1, var2, var3, var4);
      if (var3 == this.tick(121) - 1) {
         Vector4f var5 = var1.a(var2.pF.get("head"), 0.0F, 0.125F, 0.25F, var4);

         for (int var6 = 0; var6 < 10; var6++) {
            var1.a(aOk.CLOUD, (double)var5.x, (double)var5.y, (double)var5.z, (double)this.rand(0.05F), -0.025F, (double)this.rand(0.05F));
         }
      }
   }
}
