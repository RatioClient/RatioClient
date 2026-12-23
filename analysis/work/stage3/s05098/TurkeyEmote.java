package net.badlion.clientcommon.emotes.emotes.thanksgiving;
import mc.*;

import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class TurkeyEmote extends PropEmote {
   private transient Vg chicken;

   public TurkeyEmote() {
      if (db.getInstance() != null) {
         this.chicken = db.minecraft.UW().b(Vl.COOKED_CHICKEN);
      }

      this.props(new String[]{"prop_turkey"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 == 82) {
         Vector4f var5 = this.position(var1, var2, "misc_bone_1", 0.0F, 0.125F, 0.0F, var4);

         for (int var6 = 0; var6 < 20; var6++) {
            var1.a(
               this.chicken, (double)var5.x, (double)var5.y, (double)var5.z, (double)this.rand(0.25F), rand.nextDouble() * 0.2 + 0.1, (double)this.rand(0.25F)
            );
         }
      }
   }
}
