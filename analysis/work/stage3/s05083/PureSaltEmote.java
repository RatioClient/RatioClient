package net.badlion.clientcommon.emotes.emotes.emoticons;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@aBP
public class PureSaltEmote extends Emote {
   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 > 18 && var3 <= 78 && var3 % 2 == 0) {
         Vector4f var5 = this.position(var1, var2, "low_right_arm.end", 0.0F, 0.15F, 0.0F, var4);
         int var6 = 0;

         for (int var7 = var3 == 78 ? 12 : 1; var6 < var7; var6++) {
            var1.a(aOk.SALT, (double)var5.x, (double)var5.y, (double)var5.z, (double)this.rand(0.05F), (double)this.rand(0.05F), 0.1F);
         }
      }
   }
}
