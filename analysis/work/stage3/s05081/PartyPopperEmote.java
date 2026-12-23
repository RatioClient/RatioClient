package net.badlion.clientcommon.emotes.emotes.emoticons;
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
public class PartyPopperEmote extends PropEmote {
   private transient Vg redDye;
   private transient Vg orangeDye;
   private transient Vg yellowDye;
   private transient Vg greenDye;
   private transient Vg blueDye;

   public PartyPopperEmote() {
      if (db.getInstance() != null) {
         if (this.version().is1_14AndUp()) {
            this.redDye = db.minecraft.UW().j("red_dye", false);
            this.orangeDye = db.minecraft.UW().j("orange_dye", false);
            this.yellowDye = db.minecraft.UW().j("yellow_dye", false);
            this.greenDye = db.minecraft.UW().j("green_dye", false);
            this.blueDye = db.minecraft.UW().j("blue_dye", false);
         } else {
            this.redDye = db.minecraft.UW().a(Vl.DYE, 1, 1);
            this.orangeDye = db.minecraft.UW().a(Vl.DYE, 1, 14);
            this.yellowDye = db.minecraft.UW().a(Vl.DYE, 1, 11);
            this.greenDye = db.minecraft.UW().a(Vl.DYE, 1, 2);
            this.blueDye = db.minecraft.UW().a(Vl.DYE, 1, 4);
         }
      }

      this.props(new String[]{"prop_party_popper", "prop_party_popper_top"});
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      super.progressAnimation(var1, var2, var3, var4);
      if (var3 >= this.tick(19) && var3 <= this.tick(27)) {
         for (int var5 = 0; var5 < 3; var5++) {
            eB var6 = var2.pF.get("misc_bone_2");
            Vector4f var7 = this.direction(var1, var6, var4);
            float var8 = var7.x * 3.25F;
            float var9 = var7.y * 3.25F + this.rand(0.1F);
            float var10 = var7.z * 3.25F;
            Vector4f var11 = var1.a(var6, 0.0F, 0.125F, 0.25F, var4);
            var1.a(
               this.redDye,
               (double)(var11.x + this.rand(0.1F)),
               (double)var11.y,
               (double)(var11.z + this.rand(0.1F)),
               (double)(var8 + this.rand(0.2F)),
               (double)var9,
               (double)(var10 + this.rand(0.2F))
            );
            var1.a(
               this.orangeDye,
               (double)(var11.x + this.rand(0.1F)),
               (double)var11.y,
               (double)(var11.z + this.rand(0.1F)),
               (double)(var8 + this.rand(0.2F)),
               (double)var9,
               (double)(var10 + this.rand(0.2F))
            );
            var1.a(
               this.yellowDye,
               (double)(var11.x + this.rand(0.1F)),
               (double)var11.y,
               (double)(var11.z + this.rand(0.1F)),
               (double)(var8 + this.rand(0.2F)),
               (double)var9,
               (double)(var10 + this.rand(0.2F))
            );
            var1.a(
               this.greenDye,
               (double)(var11.x + this.rand(0.1F)),
               (double)var11.y,
               (double)(var11.z + this.rand(0.1F)),
               (double)(var8 + this.rand(0.2F)),
               (double)var9,
               (double)(var10 + this.rand(0.2F))
            );
            var1.a(
               this.blueDye,
               (double)(var11.x + this.rand(0.1F)),
               (double)var11.y,
               (double)(var11.z + this.rand(0.1F)),
               (double)(var8 + this.rand(0.2F)),
               (double)var9,
               (double)(var10 + this.rand(0.2F))
            );
         }
      }
   }
}
