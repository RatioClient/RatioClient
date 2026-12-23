package net.badlion.clientcommon.emotes.emotes.christmas;
import mc.*;

import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eB;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class CoalEmote extends PropEmote {
   private transient Vg coal;

   public CoalEmote() {
      if (db.getInstance() != null) {
         this.coal = db.minecraft.UW().b(Vl.COAL);
      }

      this.props(new String[]{"prop_grave_base"});
   }

   @Override
   public void startAnimation(eH var1) {
      super.startAnimation(var1);
      var1.q("prop_grave_base").texture = db.jd.dY(this.version().is1_14AndUp() ? "textures/block/coal_block.png" : "textures/blocks/coal_block.png");
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      boolean var5 = var3 == this.tick(116) || var3 == this.tick(137) || var3 == this.tick(157) || var3 == this.tick(179);
      boolean var6 = var3 == this.tick(128) || var3 == this.tick(148) || var3 == this.tick(168) || var3 == this.tick(193);
      if (var5 || var6) {
         eB var7 = var2.pF.get(var6 ? "low_left_arm.end" : "low_right_arm.end");
         Vector4f var8 = this.direction(var1, var7, var4);
         float var9 = var8.x * 3.5F + this.rand(0.1F);
         float var10 = var8.y * 3.5F + this.rand(0.1F);
         float var11 = var8.z * 3.5F + this.rand(0.1F);
         Vector4f var12 = var1.a(var7, 0.0F, 0.25F, 0.0F, var4);

         for (int var13 = 0; var13 < 15; var13++) {
            var1.a(
               this.coal, (double)(var12.x + this.rand(0.2F)), (double)var12.y, (double)(var12.z + this.rand(0.2F)), (double)var9, (double)var10, (double)var11
            );
         }
      }
   }
}
