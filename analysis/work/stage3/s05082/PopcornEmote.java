package net.badlion.clientcommon.emotes.emotes.emoticons;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class PopcornEmote extends PropEmote {
   public PopcornEmote() {
      this.props(new String[]{"prop_popcorn"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 == 8 || var3 == 32 || var3 == 56 || var3 == 86) {
         Vector4f var5 = this.position(var1, var2, "low_right_arm.end", 0.0F, 0.15F, 0.0F, var4);
         int var6 = 0;

         for (byte var7 = 15; var6 < var7; var6++) {
            var1.a(aOk.POPCORN, (double)var5.x, (double)var5.y, (double)var5.z, 0.0, 0.1, 0.0);
         }
      }
   }
}
