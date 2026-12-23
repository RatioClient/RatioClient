package net.badlion.clientcommon.emotes.emotes.newyear;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eB;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class ChampagneEmote extends PropEmote {
   public ChampagneEmote() {
      this.props(new String[]{"prop_champagne_bottle", "prop_champagne_flying_cork"});
   }

   @Override
   public void stopAnimation(eH var1) {
      super.stopAnimation(var1);
      var1.q("prop_champagne_cork").visible = false;
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      var1.q("prop_champagne_cork").visible = var3 < this.tick(75);
      if (var3 > this.tick(80) && var3 < this.tick(160)) {
         eB var5 = var2.pF.get("low_right_arm.item");
         Vector4f var6 = this.direction(var1, var5, 0.0F, 0.0F, -1.0F, var4);
         float var7 = var6.x * 0.1F + this.rand(0.05F);
         float var8 = var6.y * 0.1F + this.rand(0.05F);
         float var9 = var6.z * 0.1F + this.rand(0.05F);
         Vector4f var10 = var1.a(var5, 0.0F, 0.0F, -0.625F, var4);
         var1.a(aOk.END_ROD, (double)var10.x, (double)var10.y, (double)var10.z, (double)var7, (double)var8, (double)var9);
      }

      if (var3 == this.tick(83)) {
         Vector4f var11 = var1.a(var2.pF.get("misc_bone_2"), 0.0F, 0.0F, 0.0F, var4);

         for (int var12 = 0; var12 < 15; var12++) {
            this.spawnParticle(var1, aOk.EXPLODE, var11.x, var11.y, var11.z, 0.01F);
         }
      }
   }
}
