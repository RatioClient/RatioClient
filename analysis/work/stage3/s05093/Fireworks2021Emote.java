package net.badlion.clientcommon.emotes.emotes.newyear;
import mc.*;

import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.aOk;
import net.badlion.a.agv;
import net.badlion.a.db;
import net.badlion.a.eA;
import net.badlion.a.eB;
import net.badlion.a.eH;
import net.badlion.clientcommon.emotes.emotes.PropEmote;
import net.badlion.clientcommon.util.bi;
import org.joml.Vector4f;
import org.joml.Vector4fc;

@aBP
public class Fireworks2021Emote extends PropEmote {
   private transient Vg lighter;
   private transient VN firework;

   public Fireworks2021Emote() {
      this.props(new String[]{"prop_rocket", "prop_rocket_base"});
      if (db.getInstance() != null) {
         this.lighter = db.minecraft.UW().b(Vl.FLINT_AND_STEEL);
         if (this.version().ordinal() >= aBS.v1_20_5.ordinal()) {
            this.firework = db.jd.dX("{explosions:[{colors:[I;14602026,2437522],shape:\"small_ball\"}],flight_duration:1b}");
         } else if (this.version().ordinal() >= aBS.v1_12.ordinal()) {
            this.firework = db.jd.dX("{Explosions:[{Colors:[I;14602026,2437522],Type:0b}],Flight:1b}");
         } else {
            this.firework = db.jd.dX("{Flight:1b,Explosions:[0:{Type:0b,Colors:[2437522,14602026]}]}");
         }
      }
   }

   @Override
   public void startAnimation(eH var1) {
      super.startAnimation(var1);
      var1.a(this.lighter);
      var1.o(0.0F);
   }

   @Override
   public void stopAnimation(eH var1) {
      super.stopAnimation(var1);
      var1.a(null);
      var1.o(0.0F);
   }

   @Override
   public void progressAnimation(eH var1, eA var2, int var3, float var4) {
      eB var5 = var2.pF.get("misc_bone_3");
      var1.o(agv.f(var3 + var4, this.tick(35), this.tick(45), this.tick(61), this.tick(71)));
      if (var3 >= this.tick(50) && var3 < this.tick(85) && var3 % 3 == 0) {
         Vector4f var6 = var1.a(var2.pF.get("misc_bone_2"), 0.0F, 0.0F, 0.0F, var4);

         for (int var7 = 0; var7 < 2; var7++) {
            var1.a(aOk.EXPLODE, (double)var6.x, (double)var6.y, (double)var6.z, (double)this.rand(0.5F), 0.0, (double)this.rand(0.5F));
         }
      }

      if (var3 >= this.tick(45) && var3 < this.tick(95) && var3 % 5 == 0) {
         Vector4f var14 = var1.a(var5, 0.0F, -0.1F, 0.0F, var4);
         var1.a(aOk.FLAME, (double)var14.x, (double)var14.y, (double)var14.z, 0.0, -0.1F, 0.0);
      }

      if (var3 >= this.tick(95) && var3 < this.tick(108)) {
         Vector4f var15 = var1.a(var5, 0.0F, -0.1F, 0.0F, var4);
         var1.a(aOk.END_ROD, (double)var15.x, (double)var15.y, (double)var15.z, (double)this.rand(0.1F), (double)this.rand(0.1F), (double)this.rand(0.1F));
      }

      if (var3 == this.tick(100)) {
         Vector4f var16 = var1.a(var5, 0.0F, 0.0F, 0.0F, var4);

         for (int var17 = 0; var17 < 15; var17++) {
            this.spawnParticle(var1, aOk.EXPLODE, var16.x, var16.y, var16.z, 0.01F);
         }

         var1.a(var16.x, var16.y, var16.z, 0.0, 0.0, 0.0, this.firework);
         float var18 = 0.75F;
         Vector4f var8 = bi.bBT();
         Vector4f var9 = bi.bBT();
         Vector4f var10 = bi.bBT();
         Vector4f var11 = bi.bBT();
         Vector4f var12 = bi.bBT();
         Vector4f var13 = bi.bBT();
         this.drawParticleLine(
            var1,
            aOk.END_ROD,
            40,
            new Vector4fc[]{
               var8.set(var1.a(var5, 2.75F * var18, 0.5F * var18, 0.0F, var4)),
               var9.set(var1.a(var5, 1.75F * var18, 0.5F * var18, 0.0F, var4)),
               var10.set(var1.a(var5, 1.75F * var18, 0.0F * var18, 0.0F, var4)),
               var11.set(var1.a(var5, 2.75F * var18, 0.0F * var18, 0.0F, var4)),
               var12.set(var1.a(var5, 2.75F * var18, -0.5F * var18, 0.0F, var4)),
               var13.set(var1.a(var5, 1.75F * var18, -0.5F * var18, 0.0F, var4))
            }
         );
         this.drawParticleLine(
            var1,
            aOk.END_ROD,
            40,
            new Vector4fc[]{
               var8.set(var1.a(var5, 1.25F * var18, 0.5F * var18, 0.0F, var4)),
               var9.set(var1.a(var5, 0.25F * var18, 0.5F * var18, 0.0F, var4)),
               var10.set(var1.a(var5, 0.25F * var18, -0.5F * var18, 0.0F, var4)),
               var11.set(var1.a(var5, 1.25F * var18, -0.5F * var18, 0.0F, var4)),
               var12.set(var1.a(var5, 1.25F * var18, 0.5F * var18, 0.0F, var4))
            }
         );
         this.drawParticleLine(
            var1,
            aOk.END_ROD,
            40,
            new Vector4fc[]{
               var8.set(var1.a(var5, -0.25F * var18, 0.5F * var18, 0.0F, var4)),
               var9.set(var1.a(var5, -1.25F * var18, 0.5F * var18, 0.0F, var4)),
               var10.set(var1.a(var5, -1.25F * var18, 0.0F * var18, 0.0F, var4)),
               var11.set(var1.a(var5, -0.25F * var18, 0.0F * var18, 0.0F, var4)),
               var12.set(var1.a(var5, -0.25F * var18, -0.5F * var18, 0.0F, var4)),
               var13.set(var1.a(var5, -1.25F * var18, -0.5F * var18, 0.0F, var4))
            }
         );
         this.drawParticleLine(
            var1,
            aOk.END_ROD,
            40,
            new Vector4fc[]{
               var8.set(var1.a(var5, -1.75F * var18, 0.25F * var18, 0.0F, var4)),
               var9.set(var1.a(var5, -2.25F * var18, 0.5F * var18, 0.0F, var4)),
               var10.set(var1.a(var5, -2.25F * var18, -0.5F * var18, 0.0F, var4)),
               var11.set(var1.a(var5, -1.75F * var18, -0.5F * var18, 0.0F, var4)),
               var12.set(var1.a(var5, -2.75F * var18, -0.5F * var18, 0.0F, var4))
            }
         );
      }
   }

   private void drawParticleLine(eH var1, aOk var2, int var3, Vector4fc[] var4) {
      int var5 = var3 / var4.length;
      if (var5 > 0) {
         Vector4fc var6 = var4[0];

         for (int var7 = 1; var7 < var4.length; var7++) {
            Vector4fc var8 = var4[var7];

            for (int var9 = 0; var9 < var5; var9++) {
               float var10 = agv.e(var6.x(), var8.x(), (float)var9 / var5);
               float var11 = agv.e(var6.y(), var8.y(), (float)var9 / var5);
               float var12 = agv.e(var6.z(), var8.z(), (float)var9 / var5);
               var1.a(var2, (double)(var10 + this.rand(0.05F)), (double)(var11 + this.rand(0.05F)), (double)(var12 + this.rand(0.05F)), 0.0, 0.0, 0.0);
            }

            var6 = var8;
         }

         var1.a(var2, (double)var6.x(), (double)var6.y(), (double)var6.z(), 0.0, 0.0, 0.0);
      }
   }
}
