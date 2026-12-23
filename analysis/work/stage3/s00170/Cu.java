package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.mods.render.crosshair.PresetSnapshot;

public class Cu extends zu<Cu> {
   private static final aCN aaV = new aCN(-10066330);
   private static final WJ aaW = db.jd.dY("blc/crosshair/crosshair_preview.png");
   private static final WJ aaX = db.jd.dY("blc/crosshair/crosshair_preview_square.png");
   private final boolean aaY;

   public Cu(boolean var1, boolean var2) {
      this.aaY = var1;
      this.bT("crosshair-preview-element" + (var1 ? " crosshair-preview-element-square" : "")).aH(1);
      if (db.getInstance().fu().hy() == Kb.SMALL) {
         this.bT("crosshair-preview-element-small-ui" + (var1 ? "-square" : ""));
      }

      if (var2) {
         this.d(
            new zu[]{
               ((AC)((AC)((AC)new AC("crosshair-preview", gP.vJ).f(new Cv(this))).bo(true)).aH(2))
                  .y(new II(LC.b("Save to presets")).a(IJ.a.MOUSE_RIGHT).cF(true))
            }
         );
      }

      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK});
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      db.iW.aem();
      net.badlion.clientcommon.util.aF.glPushMatrix();
      db.minecraft.UM().q(this.aaY ? aaX : aaW);
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iY.a((double)this.x, (double)this.y, 0.0F, 0.0F, this.width, this.height, this.width, this.height);
      net.badlion.clientcommon.util.aF.glPopMatrix();
      gI.c(this.x, this.y, this.width, this.height, 1.0F, aaV);
      net.badlion.clientcommon.util.aF.glPushMatrix();
      net.badlion.clientcommon.util.aF.glTranslatef(this.x + this.width / 2.0F, this.y + this.height / 2.0F, 0.0F);
      net.badlion.clientcommon.util.cc.V(
         (int)Math.ceil(this.x + 1.0F), (int)Math.ceil(this.y + 1.0F), (int)Math.floor(this.width - 2.0F), (int)Math.floor(this.height - 2.0F)
      );
      if (db.getInstance().fu().hy() == Kb.SMALL) {
         net.badlion.clientcommon.util.aF.glScalef(0.5F, 0.5F, 1.0F);
      }

      net.badlion.clientcommon.mods.render.aq var2 = db.getInstance().getWrapper().getActiveModProfile().getCrosshair();
      if (!this.aaY) {
         float var3 = 0.0F;
         float var4 = 0.0F;
         float var5 = 0.0F;
         if (var2.bed() != null) {
            PresetSnapshot var6 = var2.bed().getSnapshot();
            if (var6 != null) {
               var3 = var6.gap;
               var4 = var6.width;
               var5 = var6.height;
            }
         } else {
            var3 = var2.beh();
            var4 = var2.getWidth();
            var5 = var2.getHeight();
         }

         if (var3 != 0.0F && var4 >= 10.0F && var5 >= 10.0F) {
            net.badlion.clientcommon.util.aF.glScalef(0.5F, 0.5F, 1.0F);
         }
      }

      if (var2.bef() == net.badlion.clientcommon.mods.render.crosshair.a.PRESET) {
         boolean var7 = var2.bed() != null && var2.bed().getSnapshot() == null;
         if (var7) {
            float var8 = 1.0F;
            switch (var2.beg()) {
               case AUTO:
                  var8 = db.minecraft.getGameSettings().aho();
                  if (var8 == 0.0F) {
                     var8 = 4.0F;
                  }
                  break;
               case SMALL:
                  var8 = 1.5F;
                  break;
               case MEDIUM:
                  var8 = 2.0F;
                  break;
               case LARGE:
                  var8 = 3.0F;
            }

            var8 += var2.bei().floatValue() * var8;
            net.badlion.clientcommon.util.aF.glScalef(var8, var8, 1.0F);
            net.badlion.clientcommon.util.aF.glTranslatef(-8.0F, -8.0F, 0.0F);
         }

         var2.a(true, false, var2.bed().getSnapshot());
      } else {
         var2.gl(true);
      }

      net.badlion.clientcommon.util.cc.bCY();
      net.badlion.clientcommon.util.aF.glPopMatrix();
   }
}
