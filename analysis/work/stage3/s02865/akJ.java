package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import net.badlion.clientcommon.event.Event;

public class akJ extends Ys {
   private transient ArrayList<UI> btm = new ArrayList<>();

   public akJ() {
      super("Mob health display", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fY) {
         this.aJV();
      } else if (var1 instanceof fT) {
         this.aJW();
      }
   }

   private void aJV() {
      float var1 = db.minecraft.UR().ake();
      Vw var2 = db.minecraft.getRenderManager();
      Vt var3 = db.minecraft.UO();

      for (UI var5 : this.btm) {
         String var6 = WY.YELLOW + net.badlion.clientcommon.util.bv.ax(var5.Xs()) + WY.RED + " ❤";
         double var7 = Math.sqrt(var5.f(db.minecraft.UP())) / 100.0;
         double var9 = var5.Xu() + (var5.lO() - var5.Xu()) * var1;
         double var11 = var5.Xv() + (var5.lP() - var5.Xv()) * var1;
         double var13 = var5.Xw() + (var5.lQ() - var5.Xw()) * var1;
         int var15 = var3.cq(var6) / 2;
         double var16 = var9 - var2.acs();
         double var18 = var11 - var2.act();
         double var20 = var13 - var2.acu();
         float var22 = -var2.getPlayerViewY();
         float var23 = var2.getPlayerViewX();
         float var24 = 180.0F;
         db.iW.aes();
         db.iW.aem();
         db.iW.z(var16, var18 + 1.0, var20);
         db.iW.A(var22, 0.0F, 1.0F, 0.0F);
         db.iW.A(var23, 1.0F, 0.0F, 0.0F);
         db.iW.A(var24, 0.0F, 0.0F, 1.0F);
         db.iW.y(var7, var7, var7);
         db.iW.adX();
         var3.a(var6, -var15, 0, aCN.afV, true, false);
         db.iW.adY();
         db.iW.dM(true);
         db.iW.aea();
         db.iW.aet();
      }
   }

   private void aJW() {
      this.btm.clear();
      Yc var1 = db.minecraft.kA();
      if (var1 != null) {
         if (asw.isInDungeon()) {
            ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();

            for (UI var4 : var1.getEntities()) {
               if (!var4.zM()) {
                  if (var4.getName().equals("Ender Dragon") && var4.Xs() > 1.0F && ais.bhD.aJe() == akB.FLOOR_VII && var2.showM7DragonHp.isTrue()) {
                     this.btm.add(var4);
                  }

                  if (var4.getName().equals("Guardian") && var4.Xs() > 1.0F && ais.bhD.aJe() == akB.FLOOR_III && var2.showM3GuardianHp.isTrue()) {
                     this.btm.add(var4);
                  }
               }
            }
         }
      }
   }
}
