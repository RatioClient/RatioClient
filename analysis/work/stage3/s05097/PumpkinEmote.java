package net.badlion.clientcommon.emotes.emotes.thanksgiving;
import mc.*;

import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@aBP
public class PumpkinEmote extends Emote {
   private transient Vg shears;
   private transient Vg pumpkin;
   private transient Vg pumpkinLit;

   public PumpkinEmote() {
      if (db.getInstance() != null) {
         this.shears = db.minecraft.UW().b(Vl.SHEARS);
         this.pumpkin = db.minecraft.UW().b(UX.PUMPKIN);
         this.pumpkinLit = db.minecraft.UW().j(db.getInstance().fr().is1_14AndUp() ? "jack_o_lantern" : "lit_pumpkin", true);
      }
   }

   @Override
   public void startAnimation(eH var1) {
      super.startAnimation(var1);
      var1.a(this.shears);
      var1.o(0.0F);
      var1.l(false);
   }

   @Override
   public void stopAnimation(eH var1) {
      super.stopAnimation(var1);
      var1.a(null);
      var1.o(0.0F);
      var1.l(true);
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      byte var5 = 14;
      byte var6 = 115;
      byte var7 = 21;
      byte var8 = 105;
      db.iW.aes();
      var1.a(var2.pF.get("misc_bone_1"));
      db.iW.r(0.475F, 0.475F, 0.475F);
      if (db.getInstance().fr().is1_15AndUp()) {
         db.iW.A(180.0F, 0.0F, 1.0F, 0.0F);
         db.iW.s(-0.5F, 0.0F, -0.5F);
      } else {
         db.iW.A(90.0F, 0.0F, 1.0F, 0.0F);
         db.iW.s(-0.5F, 0.0F, 0.5F);
      }

      var1.b(var3 > 117 ? this.pumpkinLit : this.pumpkin);
      db.iW.aet();
      float var9 = 0.0F;
      if (var3 >= 14 && var3 < 115) {
         if (var3 < 21) {
            var9 = (var3 - 14 + var4) / 7.0F;
         } else if (var3 >= 105) {
            var9 = 1.0F - (var3 - 105 + var4) / 10.0F;
         } else {
            var9 = 1.0F;
         }
      }

      var1.o(var9);
      if (var3 == 29 || var3 == 36 || var3 == 44 || var3 == 51 || var3 == 64 || var3 == 82) {
         Vector4f var10 = this.position(var1, var2, "misc_bone_1", 0.0F, 0.125F, 0.0F, var4);
         byte var11 = 10;

         for (int var12 = 0; var12 < var11; var12++) {
            var1.a(
               this.pumpkin,
               (double)var10.x,
               (double)var10.y,
               (double)var10.z,
               Emote.rand.nextDouble() * 0.05F,
               Emote.rand.nextDouble() * 0.05F,
               Emote.rand.nextDouble() * 0.05F
            );
         }
      }
   }
}
