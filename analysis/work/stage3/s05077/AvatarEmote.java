package net.badlion.clientcommon.emotes.emotes.emoticons;
import mc.*;

import java.util.Random;
import net.badlion.a.UX;
import net.badlion.a.Vg;
import net.badlion.a.aBP;
import net.badlion.a.aOk;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eB;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.util.bi;
import org.joml.Vector4f;

@aBP
public class AvatarEmote extends Emote {
   private transient Vg stone;
   private transient Vector4f leftSide;
   private transient Vector4f rightSide;
   private transient Vector4f backSide;
   private transient Vector4f frontSide;
   private transient boolean init = false;

   public AvatarEmote() {
      if (db.getInstance() != null) {
         if (this.version().is1_14AndUp()) {
            this.stone = db.minecraft.UW().j("stone", true);
         } else {
            this.stone = db.minecraft.UW().a(UX.STONE, 1, 0);
         }
      }
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      if (!this.init) {
         eB var5 = var2.pF.get("low_body");
         Vector4f var6 = this.direction(var1, var5, 1.0F, 0.0F, 0.0F, var4);
         this.leftSide = new Vector4f(var6);
         var6 = this.direction(var1, var5, -1.0F, 0.0F, 0.0F, var4);
         this.rightSide = new Vector4f(var6);
         var6 = this.direction(var1, var5, 0.0F, 0.0F, 1.0F, var4);
         this.backSide = new Vector4f(var6);
         var6 = this.direction(var1, var5, 0.0F, 0.0F, -1.0F, var4);
         this.frontSide = new Vector4f(var6);
         this.init = true;
      }

      if (var3 > this.tick(150)) {
         eB var14 = var2.pF.get("low_body");
         Vector4f var18 = var1.a(var14, 0.0F, 0.0F, 0.0F, var4);
         Random var7 = new Random();
         if (var3 > this.tick(220)) {
            Vector4f var8 = new Vector4f(var18);
            var8.add(new Vector4f(this.leftSide));
            float var9 = this.leftSide.x;
            float var10 = this.leftSide.y;
            float var11 = this.leftSide.z;
            var1.a(
               aOk.FLAME,
               (double)var8.x,
               (double)var8.y,
               (double)var8.z,
               (double)(var9 + var7.nextFloat() / 4.0F),
               (double)var10,
               (double)(var11 + var7.nextFloat() / 4.0F)
            );
         }

         if (var3 > this.tick(205)) {
            Vector4f var19 = new Vector4f(var18);
            var19.add(new Vector4f(this.rightSide));
            float var22 = this.rightSide.x * 2.0F;
            float var25 = this.rightSide.y * 2.0F;
            float var28 = this.rightSide.z * 2.0F;
            int var12 = Math.min(15, var3 - this.tick(205));

            for (int var13 = 0; var13 < var12; var13++) {
               var19.add(new Vector4f(this.rightSide));
               var1.a(
                  this.stone,
                  (double)(var19.x + (1.0F - var7.nextFloat() * 2.0F)),
                  (double)(var19.y + var7.nextFloat()),
                  (double)(var19.z + (1.0F - var7.nextFloat() * 2.0F)),
                  (double)(var22 + var7.nextFloat()),
                  (double)(var25 + var7.nextFloat()),
                  (double)(var28 + var7.nextFloat())
               );
            }
         }

         if (var3 > this.tick(150)) {
            Vector4f var20 = bi.a(var18);
            var20.add(this.frontSide);
            float var23 = this.frontSide.x * 2.0F;
            float var26 = this.frontSide.y * 2.0F;
            float var29 = this.frontSide.z * 2.0F;
            int var31 = Math.min(30, var3 - this.tick(150));

            for (int var32 = 0; var32 < var31; var32++) {
               if (var32 % 2 == 0) {
                  var20.add(this.frontSide);
               }

               var1.a(
                  aOk.WATER_DROP,
                  (double)(var20.x + (1.0F - var7.nextFloat() * 2.0F)),
                  (double)(var20.y + var7.nextFloat()),
                  (double)(var20.z + (1.0F - var7.nextFloat() * 2.0F)),
                  (double)(var23 + var7.nextFloat()),
                  (double)(var26 + var7.nextFloat()),
                  (double)(var29 + var7.nextFloat())
               );
            }
         }

         if (var3 > this.tick(264)) {
            Vector4f var21 = bi.a(var18);
            float var24 = this.backSide.x;
            float var27 = this.backSide.y;
            float var30 = this.backSide.z;
            var21.add(this.backSide);
            var1.a(
               aOk.CLOUD,
               (double)var21.x,
               (double)var21.y,
               (double)var21.z,
               (double)(var24 + var7.nextFloat() / 4.0F),
               (double)var27,
               (double)(var30 + var7.nextFloat() / 4.0F)
            );
         }
      }
   }
}
