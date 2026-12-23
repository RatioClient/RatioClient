package net.badlion.client.mods.render;
import mc.*;

import mc.io.netty.buffer.Unpooled;
import java.nio.charset.StandardCharsets;
import net.badlion.a.aBP;
import net.badlion.a.aN;
import net.badlion.a.aOq;
import net.badlion.a.aX;
import net.badlion.a.aww;
import net.badlion.a.db;
import net.badlion.a.fT;
import net.badlion.a.fx;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.mods.render.d;

@aBP
public class Particles extends d {
   @Override
   public void createParticles(fx var1) {
      ave var2 = ave.A();
      bew var3 = var2.h;
      if (var3 != null) {
         pk var4 = ((aOq)var1.lu()).bJe();
         if (var4 != null) {
            if (!var1.lv() && this.sharpnessParticles.isTrue()) {
               var3.c(var4);
            }

            if (this.showBloodParticles.isTrue()
               && this.onlyShowSelfBloodParticles.isTrue()
               && (!this.onlyShowPlayersBloodParticles.isTrue() || var4 instanceof wn)
               && this.checkBloodParticlesCooldown()) {
               double var5 = var4.s - var4.J / 2.0;
               double var7 = this.bloodParticlesOnHead.isTrue() ? var4.t + var4.aS() : var4.f.b + var4.K / 2.0;
               double var9 = var4.u - var4.J / 2.0;

               for (int var11 = 0; var11 < this.bloodParticlesMultiplier.intValue(); var11++) {
                  this.addBloodParticle(var2, var5, var7, var9);
               }
            }
         }
      }
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fT) {
         ave var2 = ave.A();
         bdb var3 = var2.f;
         if (this.isEnabled() && var3 != null && this.showBloodParticles.isTrue() && !this.onlyShowSelfBloodParticles.isTrue()) {
            for (pk var5 : var3.E()) {
               if (var5 instanceof pr) {
                  pr var6 = (pr)var5;
                  if (var6.au > 0 && var6.au == var6.av && (!this.onlyShowPlayersBloodParticles.isTrue() || var5 instanceof wn)) {
                     double var7 = var5.s - var5.J / 2.0;
                     double var9 = this.bloodParticlesOnHead.isTrue() ? var5.t + var5.aS() : var5.f.b + var5.K / 2.0;
                     double var11 = var5.u - var5.J / 2.0;

                     for (int var13 = 0; var13 < this.bloodParticlesMultiplier.intValue(); var13++) {
                        this.addBloodParticle(var2, var7, var9, var11);
                     }
                  }
               }
            }
         }
      }

      super.onEvent(var1);
   }

   @Override
   public void initialiseParticleClassTypes() {
      this.particleClassTypes.put(beo.class, aww.BLOCKBREAK);
      this.particleClassTypes.put(bdm.class, aww.MELEE);
      this.particleClassTypes.put(bef.class, aww.PORTAL);
      this.particleClassTypes.put(beg.class, aww.REDSTONE);
      this.particleClassTypes.put(bej.class, aww.POTION);
      this.particleClassTypes.put(bdp.class, aww.EXPLOSION);
      this.particleClassTypes.put(bdv.class, aww.EXPLOSION);
      this.particleClassTypes.put(bdu.class, aww.EXPLOSION);
      this.particleClassTypes.put(bdr.class, aww.FLAME);
      this.particleClassTypes.put(beh.class, aww.SMALL_SMOKE);
      this.particleClassTypes.put(bdx.class, aww.SMOKE);
      this.particleClassTypes.put(bdl.class, aww.BUBBLE);
      this.particleClassTypes.put(beq.class, aww.CAUGHT_FISH);
      this.particleClassTypes.put(bek.class, aww.SPLASH);
      this.particleClassTypes.put(bem.class, aww.BONEMEAL);
      this.particleClassTypes.put(bdt.class, aww.HEART);
      this.particleClassTypes.put(bdo.class, aww.ENCHANT);
      this.particleClassTypes.put(bea.class, aww.NOTE);
      this.particleClassTypes.put(bdy.class, aww.LAVA);
      this.particleClassTypes.put(bdn.class, aww.DRIP);
   }

   private void addBloodParticle(ave var1, double var2, double var4, double var6) {
      byte var8 = 3;
      bdb var9 = ave.A().f;

      for (int var10 = 0; var10 < var8; var10++) {
         for (int var11 = 0; var11 < var8; var11++) {
            for (int var12 = 0; var12 < var8; var12++) {
               double var13 = var2 + (var10 + 0.5) / var8;
               double var15 = var4 + (var11 + 0.5) / var8;
               double var17 = var6 + (var12 + 0.5) / var8;
               if (db.getInstance().fC().isRecording()) {
                  String var19 = var13 + ":" + var15 + ":" + var17 + ":" + (var13 - var2 - 0.5) + ":" + (var15 - var4 - 0.5) + ":" + (var17 - var6 - 0.5);
                  em var20 = new em(Unpooled.buffer());
                  var20.a(var19.getBytes(StandardCharsets.UTF_8));
                  gg var21 = new gg("badlion:bp", var20);
                  db.getInstance().fC().d(new aN(var21));
               }

               var1.j.a(new aX(var9, var13, var15, var17, var13 - var2 - 0.5, var15 - var4 - 0.5, var17 - var6 - 0.5, this.bloodParticlesColor));
            }
         }
      }

      if (this.bloodParticlesSound.isTrue()) {
         afh var22 = afi.cn;
         var1.W().a(new bpf(new jy(var22.H.a()), (var22.H.d() + 1.0F) / 2.0F, var22.H.e() * 0.8F, (float)var2, (float)var4, (float)var6));
      }
   }
}
