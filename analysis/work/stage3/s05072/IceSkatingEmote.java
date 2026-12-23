package net.badlion.clientcommon.emotes.emotes.christmas;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class IceSkatingEmote extends PropEmote {
   public IceSkatingEmote() {
      this.props(new String[]{"prop_skates"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      boolean var5 = this.tick(40) < var3 && var3 < this.tick(90);
      boolean var6 = this.tick(95) < var3 && var3 < this.tick(140);
      if ((var5 || var6) && var3 % 5 == 0) {
         String var7 = var5 ? "low_leg_right" : "low_left_leg";
         Vector4f var8 = this.position(var1, var2, var7, 0.0F, 0.3125F, 0.0F, 0.1F);

         for (int var9 = 0; var9 < 2; var9++) {
            this.spawnParticle(var1, aOk.END_ROD, var8.x, var8.y, var8.z, 0.05F);
         }
      }
   }
}
