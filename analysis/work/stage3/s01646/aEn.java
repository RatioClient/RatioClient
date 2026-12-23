package net.badlion.a;
import mc.*;

import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class aEn extends aEr {
   protected static final Logger LOGGER = LogManager.getLogger(aEn.class);
   private final aNM aAQ;
   private final aDl cxx;
   private String key;
   protected boolean smooth;

   protected aEn(aNM var1, aDl var2) {
      this.aAQ = var1;
      this.cxx = var2;
   }

   public aEn bvA() {
      this.smooth = true;
      return this;
   }

   protected String bvB() {
      if (this.key == null) {
         this.key = db.getInstance().eY().a(this.aAQ);
      }

      return this.key;
   }

   protected abstract aEA c(Vg var1, boolean var2);

   protected abstract aEA ap(Vg var1);

   public abstract boolean aq(Vg var1);

   @Override
   public boolean a(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4) {
      if (this.smooth) {
         db.iW.dg(7425);
      }

      if (var3 != net.badlion.clientcommon.util.aV.GUI) {
         if (!var4) {
            this.ar(var2);
         }

         if (!this.aq(var2)) {
            LOGGER.debug("Not rendering item model because textures are not loaded {}", this.key);
            return false;
         }

         this.c(var1, var2, var3, var4);
      } else if (db.getInstance().eY().a(this.ap(var2))) {
         db.iW.n(770, 771, 1, 771);
         boolean var5 = ais.bhn.shouldRenderGreenBow(var2, var3, true);
         if (var5) {
            net.badlion.clientcommon.mods.misc.skyblockaddons.manager.F.bnN.bind();
         }

         gI.b(-1.0F, -1.0F, 0.0F, 0.0F, 2.0F, 2.0F);
         if (var5) {
            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         }
      }

      if (this.smooth) {
         db.iW.dg(7424);
      }

      return true;
   }

   @Override
   public boolean b(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4) {
      return var3 != net.badlion.clientcommon.util.aV.GUI ? this.aq(var2) : true;
   }

   @Override
   protected void bvC() {
      if (db.getInstance().fr().is1_12AndUp()) {
         db.iW.r(2.0F, 2.0F, 0.0F);
      }

      db.iW.A(180.0F, 1.0F, 0.0F, 0.0F);
   }

   protected boolean ar(Vg var1) {
      return db.getInstance().eY().a(this.c(var1, true));
   }

   protected void c(UP var1, Vg var2, net.badlion.clientcommon.util.aV var3, boolean var4) {
      this.cxx.bun();
   }

   @Override
   public boolean bvD() {
      return this.cxx.bum();
   }

   public aNM bvE() {
      return this.aAQ;
   }

   public aDl bvF() {
      return this.cxx;
   }
}
