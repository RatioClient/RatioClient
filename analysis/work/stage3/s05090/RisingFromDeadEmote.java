package net.badlion.clientcommon.emotes.emotes.halloween;
import mc.*;

import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import org.joml.Vector4f;

@aBP
public class RisingFromDeadEmote extends PropEmote {
   private transient Vg dirt;

   public RisingFromDeadEmote() {
      if (db.getInstance() != null) {
         this.dirt = db.minecraft.UW().b(UX.DIRT);
      }

      this.props(new String[]{"prop_grave", "prop_grave_base"});
   }

   @Override
   public void startAnimation(eH var1) {
      super.startAnimation(var1);
      var1.q("prop_grave_base").texture = db.jd.dY(this.version().is1_14AndUp() ? "textures/block/dirt.png" : "textures/blocks/dirt.png");
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 == 1 || var3 == 21 || var3 == 48 || var3 == 88 || var3 == 104) {
         Vector4f var5 = this.position(var1, var2, "misc_bone_1", 0.0F, 0.0F, 0.0F, var4);
         byte var6 = 10;
         if (var3 == 1 || var3 == 21) {
            var6 = 20;
         }

         for (int var7 = 0; var7 < var6; var7++) {
            var1.a(
               this.dirt,
               (double)var5.x,
               (double)var5.y,
               (double)var5.z,
               Emote.rand.nextDouble() * 0.05F,
               Emote.rand.nextDouble() * 0.05F,
               Emote.rand.nextDouble() * 0.05F
            );
         }
      }

      if (var3 == 83) {
         Vector4f var8 = this.position(var1, var2, "low_right_arm.end", 0.0F, 0.0F, 0.0F, var4);
         byte var9 = 10;

         for (int var10 = 0; var10 < var9; var10++) {
            var1.a(
               this.dirt,
               (double)var8.x,
               (double)var8.y,
               (double)var8.z,
               Emote.rand.nextDouble() * 0.05F,
               Emote.rand.nextDouble() * 0.05F,
               Emote.rand.nextDouble() * 0.05F
            );
         }
      }
   }
}
