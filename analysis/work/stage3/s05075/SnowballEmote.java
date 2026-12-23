package net.badlion.clientcommon.emotes.emotes.christmas;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.agv;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class SnowballEmote extends PropEmote {
   public SnowballEmote() {
      this.props(new String[]{"prop_grave_base"});
   }

   @Override
   public void startAnimation(eH var1) {
      super.startAnimation(var1);
      var1.q("prop_grave_base").texture = db.jd.dY(this.version().is1_14AndUp() ? "textures/block/snow.png" : "textures/blocks/snow.png");
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      super.progressAnimation(var1, var2, var3, var4);
      boolean var5 = var3 == this.tick(47)
         || var3 == this.tick(91)
         || var3 == this.tick(65)
         || var3 == this.tick(74)
         || var3 == this.tick(103)
         || var3 == this.tick(152);
      if (var5) {
         Vector4f var6 = this.position(var1, var2, "misc_bone_2", 0.0F, 0.2F, 0.0F, var4);

         for (int var7 = 0; var7 < 30; var7++) {
            this.spawnParticle(var1, aOk.SNOW_PUFF, var6.x, var6.y, var6.z, 0.005F);
         }
      }

      if (this.tick(153) == var3) {
         Vector4f var13 = this.direction(var1, var2.pF.get("low_right_arm.end"), var4);
         double var16 = var13.x;
         double var9 = var13.y;
         double var11 = var13.z;
         var13 = this.position(var1, var2, "low_right_arm.end", 0.0F, 0.0F, 0.0F, var4);
         var1.b(var13.x, var13.y, var13.z, var16, var9 + 0.01F, var11);
      }

      float var15 = agv.f(var3 + var4, this.tick(24), this.tick(27), this.tick(144), this.tick(154));
      if (var15 > 0.0F) {
         db.iW.aeo();
         db.iW.adT();
         db.iW.aej();
         if (this.version().is1_15()) {
            db.iW.adY();
         }

         db.iW.aes();
         var1.a(var2.pF.get("misc_bone_2"));
         db.iW.s(0.0F, 0.3F, 0.0F);
         db.iW.r(0.25F, 0.25F, 0.25F);
         db.minecraft.UM().q(db.jd.dY(this.version().is1_14AndUp() ? "textures/item/snowball.png" : "textures/items/snowball.png"));
         db.iY.b(-1, -1, 0.0F, 0.0F, 16, 16, 2, 2, 16.0F, 16.0F);
         db.iW.aet();
         if (this.version().is1_15()) {
            db.iW.adX();
         }

         db.iW.aep();
         db.iW.aei();
      }
   }
}
