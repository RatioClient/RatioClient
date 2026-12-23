package net.badlion.clientcommon.emotes.emotes.halloween;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class TrickOrTreatEmote extends PropEmote {
   public TrickOrTreatEmote() {
      this.props(new String[]{"prop_candy_bag"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 == 14 || var3 == 144) {
         Vector4f var5 = this.position(var1, var2, "low_right_arm.end", 0.0F, 0.15F, 0.0F, var4);
         int var6 = 0;

         for (byte var7 = 15; var6 < var7; var6++) {
            this.spawnParticle(var1, aOk.EXPLODE, var5.x, var5.y, var5.z, 0.025F);
         }
      }
   }
}
