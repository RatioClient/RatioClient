package net.badlion.clientcommon.emotes.emotes.christmas;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class ChimneyEmote extends PropEmote {
   public ChimneyEmote() {
      this.props(new String[]{"prop_chimney"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      int var5 = rand.nextInt(6) + 4;
      if (var3 % var5 == 0 && var3 > 10 && var3 < 143) {
         Vector4f var6 = this.position(var1, var2, "misc_bone_1", 0.0F, 0.4F, 0.0F, var4);

         for (int var7 = 0; var7 < 25; var7++) {
            float var8 = var6.x + this.rand(0.3F);
            float var9 = var6.z + this.rand(0.3F);
            var1.a(
               aOk.SMOKE, (double)var8, (double)var6.y, (double)var9, (double)this.rand(0.05F), (double)(0.025F + this.rand(0.01F)), (double)this.rand(0.05F)
            );
         }
      }
   }
}
