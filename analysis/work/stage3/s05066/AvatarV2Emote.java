package net.badlion.clientcommon.emotes.emotes.anime;
import mc.*;

import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.joml.Vector4f;

@aBP
public class AvatarV2Emote extends Emote {
   private static final int PARTICLES = 50;
   private transient Vg stone;
   private transient float radius = 0.0F;

   public AvatarV2Emote() {
      if (db.getInstance() != null) {
         if (this.version().is1_14AndUp()) {
            this.stone = db.minecraft.UW().j("stone", true);
         } else {
            this.stone = db.minecraft.UW().a(UX.STONE, 1, 0);
         }
      }
   }

   @Override
   public void startAnimation(eH var1) {
      this.radius = 0.0F;
      super.startAnimation(var1);
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (var3 < 115) {
         Vector4f var5 = this.position(var1, var2, "anchor", 0.0F, 0.0F, 0.0F, var4).sub(0.1F, 0.5F, 0.1F, 0.0F);
         var5.add(Emote.rand.nextFloat() / 4.0F, Emote.rand.nextBoolean() ? 0.0F : Emote.rand.nextFloat(), Emote.rand.nextFloat() / 4.0F, 0.0F);
         var1.a(aOk.SMOKE, (double)var5.x, (double)var5.y, (double)var5.z, 0.0, 0.025, 0.0);
      }

      if (var3 == 15) {
         double var11 = 0.12566370614359174;

         for (int var7 = 0; var7 < 50; var7++) {
            double var8 = var11 * var7;
            Vector4f var10 = this.position(var1, var2, "anchor", 0.0F, 0.0F, 0.0F, var4)
               .sub(0.1F, 0.5F, 0.1F, 0.0F)
               .add(0.5F * (float)Math.cos(var8), 0.5F, 0.5F * (float)Math.sin(var8), 0.0F);
            var1.a(
               aOk.CLOUD,
               (double)var10.x,
               (double)var10.y,
               (double)var10.z,
               (double)(0.5F * (float)Math.cos(var8)),
               0.0,
               (double)(0.5F * (float)Math.sin(var8))
            );
         }
      }

      if (var3 == 45) {
         double var12 = 0.12566370614359174;

         for (int var15 = 0; var15 < 50; var15++) {
            double var18 = var12 * var15;
            Vector4f var21 = this.position(var1, var2, "anchor", 0.0F, 0.0F, 0.0F, var4)
               .sub(0.1F, 0.5F, 0.1F, 0.0F)
               .add(0.5F * (float)Math.cos(var18), 0.5F, 0.5F * (float)Math.sin(var18), 0.0F);
            var1.a(
               aOk.FLAME,
               (double)var21.x,
               (double)var21.y,
               (double)var21.z,
               (double)(0.5F * (float)Math.cos(var18)),
               0.0,
               (double)(0.5F * (float)Math.sin(var18))
            );
         }
      }

      if (var3 >= 70 && var3 <= 85 && var3 % 2 == 0) {
         if (var3 == 70) {
            this.radius = 0.0F;
         }

         double var13 = 0.25132741228718347;

         for (int var16 = 0; var16 < 25; var16++) {
            double var19 = var13 * var16;
            Vector4f var22 = this.position(var1, var2, "anchor", 0.0F, 0.0F, 0.0F, var4)
               .sub(0.1F, 0.5F, 0.1F, 0.0F)
               .add(this.radius * (float)Math.cos(var19), 0.5F, this.radius * (float)Math.sin(var19), 0.0F);
            var1.a(aOk.WATER_DROP, (double)var22.x, (double)var22.y, (double)var22.z, (double)((float)Math.cos(var19)), 0.0, (double)((float)Math.sin(var19)));
         }

         this.radius = (float)(this.radius + 0.5);
      }

      if (var3 > 95 && var3 <= 108 && var3 % 2 == 0) {
         if (var3 == 96) {
            this.radius = 0.0F;
         }

         double var14 = 0.25132741228718347;

         for (int var17 = 0; var17 < 25; var17++) {
            double var20 = var14 * var17;
            Vector4f var23 = this.position(var1, var2, "anchor", 0.0F, 0.0F, 0.0F, var4)
               .sub(0.1F, 0.5F, 0.1F, 0.0F)
               .add(this.radius * (float)Math.cos(var20), 0.5F, this.radius * (float)Math.sin(var20), 0.0F);
            var1.a(
               this.stone,
               (double)var23.x,
               (double)var23.y,
               (double)var23.z,
               (double)((float)Math.cos(var20)),
               0.0,
               (double)(this.radius * (float)Math.sin(var20))
            );
         }

         this.radius = (float)(this.radius + 0.4);
      }
   }
}
