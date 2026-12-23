package net.badlion.client.mods.misc;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aak;
import net.badlion.a.db;

@aBP
public class EnchantGlint extends aak {
   @Override
   public boolean renderEffect(Object var1, Object var2, Object var3) {
      return this.renderEffect((boq)var1, (bjh)var2, (zx)var3);
   }

   private boolean renderEffect(boq var1, bjh var2, zx var3) {
      if (this.isEnabled() && !this.isDisableAllGlints() && this.stackHasEnabledCustomSetting(var3.b())) {
         int var4 = this.getGlintColor(var3 == null ? null : var3.b()).brc();
         boolean var5 = db.getInstance().getWrapper().getActiveModProfile().getAnimations().bcW().isTrue()
            && db.getInstance().getWrapper().getActiveModProfile().getAnimations().isEnabled();
         db.iW.dM(false);
         db.iW.dd(514);
         db.iW.adW();
         db.iW.adZ();
         db.iW.aW(768, 1);
         var2.e.a(bjh.b);
         db.iW.matrixMode(5890);
         db.iW.aes();
         db.iW.r(8.0F, 8.0F, 8.0F);
         long var6 = var5 ? 2000L : 3000L;
         float var8 = (float)(db.minecraft.Vd() % var6) / (float)var6 / 8.0F;
         db.iW.s(var8, 0.0F, 0.0F);
         db.iW.A(var5 ? -120.0F : -50.0F, 0.0F, 0.0F, 1.0F);
         var2.a(var1, var4);
         db.iW.aet();
         db.iW.aes();
         if (var5) {
            db.iW.r(4.0F, 4.0F, 4.0F);
            float var9 = (float)(db.minecraft.Vd() % 4873L) / 4873.0F / 4.0F;
            db.iW.s(var9, 0.0F, 0.0F);
         } else {
            db.iW.r(8.0F, 8.0F, 8.0F);
            float var10 = (float)(db.minecraft.Vd() % 4873L) / 4873.0F / 8.0F;
            db.iW.s(-var10, 0.0F, 0.0F);
         }

         db.iW.A(10.0F, 0.0F, 0.0F, 1.0F);
         var2.a(var1, var4);
         db.iW.aet();
         db.iW.matrixMode(5888);
         db.iW.aW(770, 771);
         db.iW.adV();
         db.iW.dd(515);
         db.iW.dM(true);
         var2.e.a(bmh.g);
         return true;
      } else {
         return false;
      }
   }
}
