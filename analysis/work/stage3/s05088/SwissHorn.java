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
public class SwissHorn extends PropEmote {
   private transient int lastTick = 0;

   public SwissHorn() {
      this.props(new String[]{"prop_swiss_horn"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 > this.tick(61) && var3 < this.tick(94) && this.lastTick != var3) {
         this.lastTick = var3;
         Random var5 = new Random();
         Vector4f var6 = this.position(var1, var2, "misc_bone_2", var5.nextFloat() / 6.0F, 0.15F, var5.nextFloat() / 6.0F, var4);
         var1.a(aOk.NOTE, (double)var6.x, (double)var6.y, (double)var6.z, (double)var5.nextFloat(), 1.6, 0.0);
      }
   }
}
