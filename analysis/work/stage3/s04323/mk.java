package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.SystemUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class mk extends yM {
   private static final Logger LOGGER = LogManager.getLogger(mk.class);
   protected final zu<?> EY;
   private net.badlion.clientcommon.util.co<Float> EZ;
   private net.badlion.clientcommon.util.co<Boolean> Fa;
   private net.badlion.clientcommon.util.cx<Boolean> Fb;
   private net.badlion.clientcommon.util.cx<Boolean> Fc;
   private final Fi Fd;
   private final Ah<?> Fe;
   private Fj<?> Ff;
   private final Ah<?> Fg;
   private boolean Fh = false;
   private boolean Fi = false;
   private boolean Fj = false;
   private boolean Fk = false;
   private long Fl;
   private final long startTime;
   private final boolean Fm;
   private final boolean Fn;
   private final boolean Fo;
   private boolean cancelled;
   protected final ml Fp;

   public mk(String var1, boolean var2, ml var3) {
      this(var1, var2, null, true, var3);
   }

   public mk(String var1, boolean var2, Pair<String, At.a> var3, boolean var4, ml var5) {
      this.aI(false);
      this.Fm = var2;
      this.Fn = var4;
      this.Fo = var3 != null;
      this.Fp = var5;
      this.EY = ((Ab)new Ab().bT("loading-menu-container"))
         .d(
            new zu[]{
               new zt()
                  .bT("loading-menu-logo-anchor")
                  .d(
                     new zu[]{
                        this.Fd = new Fi(false).bT("loading-menu-logo-icon").aH(2),
                        this.Fe = new Ah<Ah<Ah<?>>>("BADLION CLIENT").bT("loading-menu-logo-text").aH(2)
                     }
                  ),
               (zu)(var2 ? (this.Ff = new Fj<Fj<?>>().bT("loading-menu-loading-bar")) : new zt().bT("loading-menu-loading-bar")),
               this.Fg = new Ah<Ah<?>>(var1).bT("loading-menu-text"),
               var3 != null ? new AO("loading-menu", (String)var3.getA()).f((At.a)var3.getB()) : null
            }
         );
      this.p(this.EY);
      this.init();
      int var6 = db.minecraft.UH();
      int var7 = db.minecraft.UI();
      int var8 = db.minecraft.UF();
      int var9 = db.minecraft.UG();
      if ((SystemUtils.IS_OS_MAC || SystemUtils.IS_OS_MAC_OSX)
         && db.getInstance().fr().is1_14AndUp()
         && db.getInstance().getActiveModProfile().getBetterframesConfig().getForceDisableRetina().isTrue()
         && (var6 != var8 || var7 != var9)) {
         db.minecraft.aQ(var8, var9);
         net.badlion.clientcommon.hooks.e.MinecraftHandleDisplayResize(var8, var9);
      }

      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.startTime = System.nanoTime();
   }

   @Override
   public void render() {
      if (!this.cancelled) {
         if (!this.Fi && this.Fh && this.Fc != null) {
            this.Fc.update(true);
            this.Fi = true;
            LOGGER.info("[LOADING-SCREEN] Started loading screen!");
         }

         if (this.Fj) {
            long var1 = System.nanoTime();
            if (this.Fd.isDone()) {
               long var3 = var1 - this.Fl;
               float var5 = (float)var3 / 1.0E9F;
               float var6 = Math.max(0.0F, 1.0F - var5);
               this.Fd.setAlpha(var6);

               try {
                  Jm var7;
                  if (this.Fe.om() == null) {
                     var7 = this.Fe.nv().om().Jm();
                  } else {
                     var7 = this.Fe.om().Jm();
                  }

                  var7.p(var7.getTextColor().dL(var6));
                  this.Fe.a(var7);
                  this.Fe.nx();
               } catch (CloneNotSupportedException var8) {
                  LOGGER.error(var8);
               }

               this.Fd.a(this.TW);
               this.Fe.a(this.TW);
               if (var6 == 0.0F) {
                  this.finish();
               }
            } else {
               super.render();
               this.Fl = var1;
            }
         } else {
            super.render();
            if (this.EZ != null && this.Ff != null) {
               this.Ff.aG(this.EZ.get());
            }

            if (this.Fa != null && this.Fa.get()) {
               if (this.Ff != null) {
                  this.Ff.aG(1.0F);
               }

               if (this.Fb != null) {
                  this.Fb.update(true);
               }

               if (!this.Fn) {
                  this.finish();
                  return;
               }

               this.rw();
            }

            this.Fh = true;
         }
      }
   }

   public void rw() {
      int var1 = db.minecraft.UH();
      int var2 = db.minecraft.UI();
      net.badlion.clientcommon.hooks.e.MinecraftHandleDisplayResize(var1, var2);
      this.Fd.aF(var1);
      this.Fj = true;
      LOGGER.info("[LOADING-SCREEN] Started finishing sequence!");
   }

   public void finish() {
      long var1 = System.nanoTime();
      this.Fk = true;
      this.close();
      LOGGER.info("[LOADING-SCREEN] Loading screen took " + (int)((var1 - this.startTime) / 1.0E9) + " seconds!");
   }

   @Override
   public void close(boolean var1) {
      if (this.Fk) {
         super.close(var1);
         if (db.minecraft.kA() != null) {
            dE var2 = db.getInstance().fu();
            if (var2.hX().isTrue()) {
               db.getInstance().fI().k(ri.class);
               var2.hX().setValue(false);
            }
         }
      }
   }

   public void a(net.badlion.clientcommon.util.co<Float> var1) {
      this.EZ = var1;
   }

   public void b(net.badlion.clientcommon.util.co<Boolean> var1) {
      this.Fa = var1;
   }

   public void a(net.badlion.clientcommon.util.cx<Boolean> var1) {
      this.Fb = var1;
   }

   public void b(net.badlion.clientcommon.util.cx<Boolean> var1) {
      this.Fc = var1;
   }

   public void aP(String var1) {
      this.Fg.ca(var1);
   }

   public boolean rx() {
      return this.Fm;
   }

   public void ad(float var1) {
      this.Ff.aG(var1);
   }

   public boolean ry() {
      return this.Fo;
   }

   public void setCancelled(boolean var1) {
      this.cancelled = var1;
      this.Fk = true;
      this.close();
   }

   public boolean rz() {
      return this.Fj;
   }

   public boolean rA() {
      return this.Fd.getAlpha() <= 0.8F;
   }

   @Override
   public boolean rB() {
      return false;
   }
}
