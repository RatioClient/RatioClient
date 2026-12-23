package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.Vg;
import net.badlion.a.Vl;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.clientcommon.event.Event;

public class ak extends ait {
   private static final Vg bKm = db.minecraft.UW().b(Vl.BONE);
   private transient int bKn = 0;

   public ak() {
      super("SkeletonHelmetCounter", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 94.0F, 31.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fq) {
         int var2 = 0;

         for (UI var4 : db.minecraft.kA().getEntities()) {
            if (var4.WW()) {
               UI var5 = var4.Xe();
               if (var5 != null && var5.WL() && var5.zM() && var4.f(db.minecraft.UP()) <= 64.0) {
                  var2++;
               }
            }
         }

         this.bKn = Math.min(3, var2);
      }

      if (var1 instanceof fC) {
         ais var6 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         boolean var7 = db.getInstance().fD().isOpen();
         if (asw.isOnSkyblock() && var6.isEnabled() && var6.skeletonHelmetBar.isTrue() && (ais.bhb.aFS() && this.bKn != 0 || var7)) {
            this.aDY();
            net.badlion.clientcommon.util.aF.glPushMatrix();
            net.badlion.clientcommon.util.aF.glScaled(2.0, 2.0, 1.0);
            int var8;
            if (var7) {
               var8 = 3;
            } else {
               var8 = this.bKn;
            }

            db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);

            for (int var9 = 0; var9 < var8; var9++) {
               this.a(bKm, var9 * 16, 0);
            }

            net.badlion.clientcommon.util.aF.glPopMatrix();
            this.aDZ();
         }
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return asw.isOnSkyblock() && var1.isEnabled() && var1.skeletonHelmetBar.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.skeletonHelmetBar.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Skeleton Helmet Bones Bar");
   }
}
