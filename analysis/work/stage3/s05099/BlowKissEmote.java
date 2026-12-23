package net.badlion.clientcommon.emotes.emotes.valentines;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class BlowKissEmote extends PropEmote {
   public BlowKissEmote() {
      this.props(new String[]{"prop_heart"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 > this.tick(17) && var3 < this.tick(55)) {
         Vector4f var5 = this.position(var1, var2, "low_right_arm.end", 0.0F, 0.15F, 0.0F, var4);
         int var6 = 0;

         for (byte var7 = 7; var6 < var7; var6++) {
            var1.a(aOk.FLAME, (double)var5.x, (double)var5.y, (double)var5.z, 0.0, 0.0, 0.0);
         }

         var5 = this.position(var1, var2, "low_left_arm.end", 0.0F, 0.15F, 0.0F, var4);
         var6 = 0;

         for (byte var12 = 7; var6 < var12; var6++) {
            var1.a(aOk.FLAME, (double)var5.x, (double)var5.y, (double)var5.z, 0.0, 0.0, 0.0);
         }
      }

      if (var3 == this.tick(152)) {
         Vector4f var9 = this.position(var1, var2, "misc_bone_2", 0.0F, 0.0F, -0.125F, var4);

         for (int var11 = 0; var11 < 10; var11++) {
            this.spawnParticle(var1, aOk.SMOKE, var9.x, var9.y, var9.z, 0.05F);
         }
      }
   }
}
