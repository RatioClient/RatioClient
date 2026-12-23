package net.badlion.clientcommon.emotes.emotes.emoticons;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@aBP
public class StarPowerEmote extends Emote {
   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 == 30) {
         Vector4f var5 = this.position(var1, var2, "low_right_arm.end", 0.0F, 0.15F, 0.0F, var4);
         int var6 = 0;

         for (byte var7 = 15; var6 < var7; var6++) {
            this.spawnParticle(var1, aOk.END_ROD, var5.x, var5.y, var5.z, 0.025F);
         }
      }

      if (var3 >= 33 && var3 < 43) {
         Vector4f var12 = this.position(var1, var2, "low_right_arm.end", 0.0F, 0.15F, 0.0F, var4);
         float var13 = 1.0F;
         float var14 = 0.0F;
         float var8 = 0.0F;
         float var9 = (var3 - 33) / 10.0F;
         if (!(var9 < 0.2)) {
            if (var9 < 0.35) {
               var14 = 0.5F;
            } else if (var9 < 0.45) {
               var14 = 1.0F;
            } else if (var9 < 0.65) {
               var13 = 0.25F;
               var14 = 1.0F;
            } else if (var9 < 0.85) {
               var13 = 0.0F;
               var14 = 0.75F;
               var8 = 1.0F;
            } else {
               var13 = 0.0F;
               var14 = 0.0F;
               var8 = 1.0F;
            }
         }

         int var10 = 0;

         for (byte var11 = 7; var10 < var11; var10++) {
            var1.a(
               aOk.SPELL_MOB,
               var12.x + rand.nextDouble() * 0.05 - 0.025,
               var12.y + rand.nextDouble() * 0.05 - 0.025,
               var12.z + rand.nextDouble() * 0.05 - 0.025,
               (double)var13,
               (double)var14,
               (double)var8
            );
         }
      }
   }
}
