package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public abstract class ajU extends ait {
   private static final WJ bqn = db.jd.n("skyblockaddons", "oldbars.png");
   private final transient ajW bqo;
   private final transient MutableInt renderStringId = new MutableInt(-1);

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   protected ajU(String var1, ajW var2) {
      super(var1, "", true);
      this.bqo = var2;
      switch (this.bqo) {
         case BAR:
            this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0F, 0.0F, 479.0F, 26.0F, 1920, 1080));
            break;
         case TEXT:
            this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0F, 0.0F, 112.0F, 20.0F, 1920, 1080));
      }

      this.setShowInModslist(false);
   }

   protected ajU(String var1, ajW var2, int var3, int var4) {
      super(var1, "", true);
      this.bqo = var2;
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.0F, 0.0F, var3, var4, 1920, 1080));
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && asw.isOnSkyblock()) {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var2.isEnabled() && this.f(var2)) {
            this.aDY();
            float var3 = this.e(var2);
            boolean var4 = this.h(var2) != null;
            switch (this.bqo) {
               case BAR:
                  this.d(var2);
                  db.minecraft.UM().q(bqn);
                  byte var16 = 5;
                  byte var17 = 92;
                  short var7 = 256;
                  float var18 = (float)this.ayg() / var17;
                  float var19 = (float)this.ayf() / var16;
                  float var20 = this.aHH();
                  float var11 = this.getValue();
                  if (var20 > 1.0F) {
                     var20 = 1.0F;
                  }

                  if (var11 > 1.0F) {
                     var11 = 1.0F;
                  }

                  int var12 = (int)(var20 * var17);
                  int var13 = (int)(var11 * var17);
                  int var14 = this.g(var2).ordinal() * 10;
                  db.iW.adT();
                  db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
                  db.iW.aes();
                  db.iW.r(var18, var19, 1.0F);
                  db.iY.b(0, 0, 0.0F, var14, var17, var16, var7, var7);
                  if (var13 > 0) {
                     db.iY.b(0, 0, 0.0F, var14 + 5, var13, var16, var7, var7);
                  }

                  if (var4 && var12 > 0) {
                     int var15 = this.h(var2).ordinal() * 10;
                     db.iY.b(0, 0, 0.0F, var15 + 5, var12, var16, var7, var7);
                  }

                  db.iW.aet();
                  break;
               case TEXT:
                  String var5 = this.g(var2) + this.aHI();
                  double var6 = this.ayg();
                  float var8 = 2.0F * (float)this.getScaleY();
                  float var9 = db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, 11.0F * var8, var5) / var8;
                  double var10 = (var6 * 0.5 + var3 - var9) * 0.5;
                  net.badlion.clientcommon.util.aF.glPushMatrix();
                  net.badlion.clientcommon.util.aF.glTranslatef((float)(var10 - var3), 0.0F, 0.0F);
                  this.d(var2);
                  net.badlion.clientcommon.util.aF.glPopMatrix();
                  this.a(
                     0,
                     0,
                     this.getWidth(),
                     this.getHeight(),
                     var2.fancyFont.isTrue(),
                     true,
                     new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.renderStringId, var5)}
                  );
                  break;
               default:
                  this.d(var2);
            }

            this.aDZ();
         }
      }

      super.onEvent(var1);
   }

   protected float getValue() {
      return 0.0F;
   }

   protected float aHH() {
      return 0.0F;
   }

   protected String aHI() {
      return "";
   }

   protected void d(ais var1) {
   }

   protected float e(ais var1) {
      return 0.0F;
   }

   protected abstract boolean f(ais var1);

   protected abstract WY g(ais var1);

   protected WY h(ais var1) {
      return null;
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && asw.isOnSkyblock() && this.f(var1);
   }
}
