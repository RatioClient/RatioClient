package net.badlion.clientcommon.emotes.emotes.christmas;
import mc.*;

import net.badlion.a.WJ;
import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.agv;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class SnowingEmote extends PropEmote {
   private transient WJ particles;

   public SnowingEmote() {
      if (db.getInstance() != null) {
         this.particles = db.jd.dY("blc/textures/slideout/emotes/mc-particles.png");
      }

      this.props(new String[]{"prop_cloud"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      super.progressAnimation(var1, var2, var3, var4);
      int var5 = 15 + rand.nextInt(10);
      if (var3 > 25 && var3 <= 170 && var3 % var5 == 0) {
         Vector4f var6 = this.position(var1, var2, "misc_bone_2", 0.0F, 0.25F, 0.0F, var4);
         float var7 = 0.25F + rand.nextFloat() * 0.625F;

         for (int var8 = 0; var8 < 15; var8++) {
            if (rand.nextFloat() > 0.75F) {
               float var9 = (float)Math.cos(var8 / 15.0F * Math.PI * 2.0) * var7;
               float var10 = (float)Math.sin(var8 / 15.0F * Math.PI * 2.0) * var7;
               var1.a(
                  aOk.END_ROD,
                  (double)(var6.x + var9 + this.rand(0.2F)),
                  (double)(var6.y + this.rand(0.05F)),
                  (double)(var6.z + var10 + this.rand(0.2F)),
                  0.0,
                  (double)(-(0.075F + this.rand(0.025F))),
                  0.0
               );
            }
         }
      }

      float var11 = 0.1F;
      float var12 = agv.f(var3 + var4, 76.0F, 113.0F, 115.0F, 162.0F);
      db.minecraft.UM().q(this.particles);
      db.iW.adT();
      db.iW.aem();
      db.iW.adW();
      db.iW.aes();
      var1.a(var2.pF.get("misc_bone_1"));
      db.iW.r(var11, var11, var11);
      int var13 = 1 + (int)(Math.floor(var12 * 7.0F) * 8.0);
      db.iY.b(-1, -1, var13, 89.0F, 7, 7, 2, 2, 128.0F, 128.0F);
      db.iW.aet();
      db.iW.adV();
   }
}
