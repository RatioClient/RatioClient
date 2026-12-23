package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class asW extends net.badlion.clientcommon.mods.render.bF {
   @aBP
   private MutableBoolean vanillaStyle = new MutableBoolean(true);
   private final transient auh aUF;

   public asW() {
      super("SurvivalInventoryViewer", "", false);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.BOTTOM_RIGHT, 1.0F, 1.0F, 640.0F, 214.0F, 1920, 1080));
      this.aUF = new auh(this);
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public void reset() {
      this.vanillaStyle.setTrue();
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         super.onEvent(var1);
         if (var1 instanceof fC) {
            this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
            this.aDY();
            if (this.vanillaStyle.isTrue()) {
               db.minecraft.UM().q(db.jd.dY("textures/gui/container/inventory.png"));
               int var2 = this.ayg();
               int var3 = this.ayf();
               float var4 = 0.02734375F;
               float var5 = 0.32421875F;
               float var6 = 0.66015625F;
               float var7 = 0.53515625F;
               db.ja.a(7, Wf.a.POSITION_TEX);
               db.ja.A(0.0, var3, 0.0).b(var4, var7).endVertex();
               db.ja.A(var2, var3, 0.0).b(var6, var7).endVertex();
               db.ja.A(var2, 0.0, 0.0).b(var6, var5).endVertex();
               db.ja.A(0.0, 0.0, 0.0).b(var4, var5).endVertex();
               db.ja.RH();
            }

            Vi var12 = db.minecraft.UP().YF();
            byte var13 = 0;
            byte var14 = 0;

            for (int var15 = 9; var15 < var12.getContents().size(); var15++) {
               if (var15 != 9 && var15 % 9 == 0) {
                  var13 = 0;
                  var14 += 71;
               }

               Vg var16 = var12.getContents().get(var15);
               if (var16 != null && !var16.isEmpty()) {
                  net.badlion.clientcommon.util.aF.glPushMatrix();

                  try {
                     net.badlion.clientcommon.util.aF.glTranslatef(var13 + 4, var14 + 4, 10.0F);
                     net.badlion.clientcommon.util.aF.glScalef(4.0F, 4.0F, 1.0F);
                     this.e(var16, 0, 0);
                     if (var16.getStackSize() > 1) {
                        net.badlion.clientcommon.util.aF.glTranslatef(0.0F, 0.0F, 10.0F);
                        String var17 = String.valueOf(var16.getStackSize());
                        int var8 = db.minecraft.UO().cq(var17);
                        db.minecraft.UO().c(var17, 17 - var8, 9.0F, -1, true);
                     }
                  } finally {
                     net.badlion.clientcommon.util.aF.glPopMatrix();
                  }
               }

               var13 += 71;
            }

            this.aDZ();
         }
      }
   }

   @Override
   public boolean isEnabled() {
      return ((asQ)this.getParentMod()).a(asV.INVENTORY_VIEWER);
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getWrapper().getActiveModProfile().getSurvival();
   }

   public MutableBoolean bbP() {
      return this.vanillaStyle;
   }
}
