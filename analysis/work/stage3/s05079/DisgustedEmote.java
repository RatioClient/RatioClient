package net.badlion.clientcommon.emotes.emotes.emoticons;
import mc.*;

import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@aBP
public class DisgustedEmote extends Emote {
   private transient Vg greenDye;

   public DisgustedEmote() {
      if (db.getInstance() != null) {
         if (this.version().is1_14AndUp()) {
            this.greenDye = db.minecraft.UW().j("green_dye", false);
         } else {
            this.greenDye = db.minecraft.UW().a(Vl.DYE, 1, 2);
         }
      }
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      super.progressAnimation(var1, var2, var3, var4);
      if (var3 >= this.tick(117) && var3 < this.tick(140)) {
         for (int var5 = 0; var5 < 10; var5++) {
            Vector4f var6 = var1.a(var2.pF.get("head"), 0.0F, 0.125F, 0.25F, var4);
            var1.a(
               this.greenDye,
               (double)(var6.x + this.rand(0.1F)),
               (double)var6.y,
               (double)(var6.z + this.rand(0.1F)),
               (double)this.rand(0.05F),
               -0.125,
               (double)this.rand(0.05F)
            );
         }
      }
   }
}
