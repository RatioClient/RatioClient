package net.badlion.clientcommon.emotes.emotes.emoticons;
import mc.*;

import java.util.Random;
import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class SmokeBombEmote extends PropEmote {
   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 >= this.tick(23) && var3 < this.tick(33)) {
         Vector4f var5 = this.position(var1, var2, "low_left_arm.item", 0.0F, 0.15F, 0.0F, var4);
         Random var6 = new Random();

         for (int var7 = 0; var7 < 25; var7++) {
            this.spawnParticle(
               var1, aOk.SMOKE, var5.x + (1.0F - var6.nextFloat() * 2.0F), var5.y + var6.nextFloat() * 2.0F, var5.z + (1.0F - var6.nextFloat() * 2.0F), 0.05F
            );
         }
      }
   }
}
