package net.badlion.clientcommon.emotes.emotes.emoticons;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@aBP
public class CryingEmote extends Emote {
   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 % 2 == 0) {
         float var5 = db.getInstance().fr().is1_15AndUp() ? 0.35F : 0.15F;
         float var6 = db.getInstance().fr().is1_15AndUp() ? 0.15F : 0.3F;
         float var7 = db.getInstance().fr().is1_15AndUp() ? 0.1F : 0.0F;
         Vector4f var8 = this.position(var1, var2, "head", var7, var5, var6, var4);
         this.spawnParticle(var1, aOk.WATER_DROP, var8.x, var8.y, var8.z, 0.25F);
         if (db.getInstance().fr().is1_15AndUp()) {
            var8 = this.position(var1, var2, "head", -0.1F, var5, var6, var4);
            this.spawnParticle(var1, aOk.WATER_DROP, var8.x, var8.y, var8.z, 0.25F);
         }
      }
   }
}
