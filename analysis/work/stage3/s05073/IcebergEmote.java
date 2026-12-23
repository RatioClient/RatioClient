package net.badlion.clientcommon.emotes.emotes.christmas;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aOk;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class IcebergEmote extends PropEmote {
   public IcebergEmote() {
      this.props(new String[]{"prop_iceberg"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      super.progressAnimation(var1, var2, var3, var4);
      if (var3 <= 60 && var3 >= 40 && var3 % 2 == 0) {
         int var5 = (var3 - 40) / 2;
         Vector4f var6 = this.position(var1, var2, "anchor", 0.0F, 0.0F, 0.0F, var4);
         float var7 = this.version().ordinal() >= aBS.v1_12.ordinal() ? 0.9F : 0.6F;
         float var8 = 1.0F - Math.abs((var3 - 40) / 20.0F - 0.5F) * 2.0F;
         var7 *= var8 * var8 * var8 * 0.5F + 0.5F;

         for (int var9 = 0; var9 < 64; var9++) {
            float var10 = (float)Math.cos(var9 / 64.0F * Math.PI * 2.0) * var7 + this.rand(0.1F);
            float var11 = (float)Math.sin(var9 / 64.0F * Math.PI * 2.0) * var7 + this.rand(0.1F);
            this.spawnParticle(var1, aOk.END_ROD, var6.x + var10, var6.y + (var5 / 9.0F * 1.8 - 0.5) + this.rand(0.1F), var6.z + var11, 0.025F);
         }
      }
   }
}
