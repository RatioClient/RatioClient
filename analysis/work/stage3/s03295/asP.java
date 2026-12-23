package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableInt;

public class asP extends net.badlion.clientcommon.mods.render.bF {
   private final transient auh aUF;
   private final transient MutableInt akX = new MutableInt(-1);

   public asP() {
      super("SleepTimer", "", true);
      this.h(new net.badlion.a.b(l.MIDDLE_RIGHT, 0.5208333F, 0.09259259F, 350.0F, 30.0F, 1920, 1080));
      this.aUF = new auh(this);
   }

   @Override
   public boolean isEnabled() {
      return db.getInstance().getActiveModProfile().getSurvival().bbM();
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(db.getInstance().getActiveModProfile().getSurvival().bbM());
   }

   @Override
   public boolean isShowInModslist() {
      return false;
   }

   @Override
   public void eF(boolean var1) {
      this.aDY();
      this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
      if (var1) {
         this.a(
            new net.badlion.clientcommon.util.cq[]{
               new net.badlion.clientcommon.util.cq(this.akX, LC.b("Sleep In {0} minutes {1} seconds", 1, 23), this.graphicModeSettings.ji())
            }
         );
         this.aDZ();
      } else {
         WB var2 = db.minecraft.VX();
         int var3;
         Yc var4;
         if (var2 == null) {
            var4 = db.minecraft.kA();
            if (var4 == null) {
               this.a(
                  new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.akX, LC.b("Not in game"), this.graphicModeSettings.ji())}
               );
               this.aDZ();
               return;
            }

            var3 = (int)(abS.asi() % 24000L);
         } else {
            var4 = var2.p(db.minecraft.UP().WI());
            if (var4 == null) {
               this.a(
                  new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.akX, LC.b("Not in game"), this.graphicModeSettings.ji())}
               );
               this.aDZ();
               return;
            }

            var3 = (int)(var4.anc() % 24000L);
         }

         int var5 = this.gN(var3);
         if (var5 != -1 && !(var4.cB(1.0F) >= 4.0F)) {
            int var6 = var5 / 1200;
            int var7 = var5 % 1200 / 20;
            if (var6 == 0) {
               this.a(
                  new net.badlion.clientcommon.util.cq[]{
                     new net.badlion.clientcommon.util.cq(this.akX, LC.b("Sleep In {0} seconds", var7), this.graphicModeSettings.ji())
                  }
               );
            } else {
               this.a(
                  new net.badlion.clientcommon.util.cq[]{
                     new net.badlion.clientcommon.util.cq(this.akX, LC.b("Sleep In {0} minutes {1} seconds", var6, var7), this.graphicModeSettings.ji())
                  }
               );
            }
         } else {
            this.a(new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.akX, LC.b("Can Sleep."), this.graphicModeSettings.ji())});
         }

         this.aDZ();
      }
   }

   public int gN(int var1) {
      if (var1 >= 12542 && var1 <= 23459) {
         return -1;
      } else {
         return var1 < 12542 ? 12542 - var1 : 24000 - var1 + 12542;
      }
   }
}
