package net.badlion.clientcommon.emotes.emotes.valentines;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class RoseEmote extends PropEmote {
   public RoseEmote() {
      this.props(new String[]{"prop_rose"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 == this.tick(91)) {
         Vector4f var5 = this.position(var1, var2, "body", 0.375F, 0.25F, -0.25F, var4);

         for (int var6 = 0; var6 < 10; var6++) {
            this.spawnParticle(var1, aOk.EXPLODE, var5.x, var5.y, var5.z, 0.01F);
         }
      }
   }
}
