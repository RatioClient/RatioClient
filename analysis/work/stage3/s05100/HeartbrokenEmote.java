package net.badlion.clientcommon.emotes.emotes.valentines;
import mc.*;

import net.badlion.a.Vg;
import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class HeartbrokenEmote extends PropEmote {
   public HeartbrokenEmote() {
      this.props(new String[]{"prop_heart_1", "prop_heart_2"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 == this.tick(75)) {
         Vg var5 = db.minecraft.UW().j("redstone", false);

         for (int var6 = 0; var6 < 10; var6++) {
            Vector4f var7 = this.direction(var1, var2.pF.get("low_body"), 0.0F, 0.0F, -0.125F, var4).mul(1.0F + this.rand(0.1F));
            float var8 = var7.x + this.rand(0.1F);
            float var9 = var7.y + this.rand(0.1F);
            float var10 = var7.z + this.rand(0.1F);
            Vector4f var11 = this.position(var1, var2, "low_body", this.rand(0.05F), 0.125F + this.rand(0.05F), -0.25F, var4);
            var1.a(var5, (double)var11.x, (double)var11.y, (double)var11.z, (double)var8, (double)var9, (double)var10);
         }
      }

      if (var3 == this.tick(123) || var3 == this.tick(143) || var3 == this.tick(157) || var3 == this.tick(173) || var3 == this.tick(192)) {
         Vector4f var12 = this.position(var1, var2, "misc_bone_2", 0.0F, 0.0F, 0.0F, var4);

         for (int var15 = 0; var15 < 10; var15++) {
            this.spawnParticle(var1, aOk.SMOKE, var12.x, var12.y, var12.z, 0.1F);
         }
      }

      if (var3 == this.tick(208)) {
         Vector4f var13 = this.position(var1, var2, "misc_bone_2", 0.0F, 0.0F, 0.0F, var4);

         for (int var16 = 0; var16 < 10; var16++) {
            this.spawnParticle(var1, aOk.SMOKE, var13.x, var13.y, var13.z, 0.1F);
         }

         var13 = this.position(var1, var2, "misc_bone_3", 0.0F, 0.0F, 0.0F, var4);

         for (int var17 = 0; var17 < 10; var17++) {
            this.spawnParticle(var1, aOk.SMOKE, var13.x, var13.y, var13.z, 0.1F);
         }
      }
   }
}
