package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import net.badlion.a.LC;
import net.badlion.a.WY;
import net.badlion.a.Wf;
import net.badlion.a.XG;
import net.badlion.a.aCN;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.ajX;
import net.badlion.a.ash;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.gI;
import net.badlion.a.yQ;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class H extends ait {
   private final transient MutableInt[] bHL = new MutableInt[20];

   public H() {
      super("Exp Globes", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, 0.0F, 78.0F, 78.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bHL.length; var1++) {
         this.bHL[var1] = new MutableInt(-1);
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.showExpGlobes.isTrue() && asw.isOnSkyblock();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showExpGlobes.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("EXP Globes");
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC && this.isEnabled()) {
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         boolean var3 = db.getInstance().fD().isOpen();
         boolean var4 = var2.fancyFont.isTrue();
         int var5 = 12;
         float var6 = 0.6F;
         ajX var7 = ajX.MINING;
         int var8 = 750;
         int var9 = 1000;
         int var10 = 70;
         int var11 = 500;
         if (!var3) {
            if (!ais.bhf.bat().isPresent()) {
               return;
            }

            ash.b var12 = ais.bhf.bat().get();
            if (System.currentTimeMillis() - var12.getTimestamp() > 10000L) {
               return;
            }

            var7 = var12.bau();
            ash.a var13 = ais.bhf.g(var7);
            var5 = var13.getLevel();
            var6 = (float)(1.0 - (var13.baz() == 0.0 ? 1.0 : var13.bay() / var13.baz()));
            var8 = (int)Math.round(var13.bay());
            var9 = (int)Math.round(var13.baz());
            var10 = (int)Math.ceil((var13.baz() - var13.bay()) / ais.bhf.bat().get().baC());
            var11 = (int)(var13.baA() * 60.0 * 60.0);
         }

         this.aDY();
         net.badlion.clientcommon.util.aF.glScaled(3.25, 3.25, 1.0);
         db.iW.s(0.0F, 0.0F, 0.0F);
         gI.b(0.0F, 0.0F, 24.0F, 24.0F, 12.0F, var2.expGlobeBorderColor);
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         this.a(12, 12, 12, 1.0F - var6, var2.expGlobeExpColor.Ay());
         gI.b(1.0F, 1.0F, 22.0F, 22.0F, 11.0F, var2.expGlobeInnerColor);
         this.f(var7);
         db.iW.r(2.0F, 2.0F, 2.0F);
         if (this.aTN()) {
            ArrayList var18 = new ArrayList();
            var18.add(WY.WHITE + var7.getSkillName() + " " + var5);
            String var19 = LC.b("{0}Exp: {1} / {2}", WY.GOLD, var8, var9);
            var18.add(var19);
            var18.add(LC.b("{0}Exp/hr: {1}", WY.GOLD, var11));
            String var14 = LC.b("{0}Actions left: {1}", WY.GOLD, var10);
            var18.add(var14);
            String var15 = var4 ? "-" : "|";
            StringBuilder var16 = new StringBuilder(WY.GOLD + "" + (int)((1.0F - var6) * 100.0) + "% [" + WY.GREEN);
            int var17 = 0;
            var16.append(WY.GREEN);

            while (var17 < (int)((1.0F - var6) * 20.0F)) {
               var16.append(var15);
               var17++;
            }

            var16.append(WY.DARK_GRAY);

            while (var17 < 20) {
               var16.append(var15);
               var17++;
            }

            var16.append(WY.GOLD).append("]");
            var18.add(var16.toString());
            this.a(var18, Math.max(var19.length(), var14.length()), var4);
         }

         this.aDZ();
      }

      super.onEvent(var1);
   }

   private boolean aTN() {
      if (db.minecraft.US() == null && !db.minecraft.UT().aft().afy()) {
         return false;
      } else {
         int var1 = yQ.aD(db.minecraft.kY());
         int var2 = yQ.aE(db.minecraft.UG() - db.minecraft.kZ());
         int var3 = this.getX();
         int var4 = this.getY();
         int var5 = this.getWidth();
         int var6 = this.getHeight();
         return var1 >= var3 && var1 <= var3 + var5 && var2 >= var4 && var2 <= var4 + var6;
      }
   }

   private void f(ajX var1) {
      this.a(var1.getItem(), 4, 4);
   }

   private void a(ArrayList<String> var1, int var2, boolean var3) {
      int var4 = var2 * 3;
      if (var4 < 50) {
         var4 = 50;
      }

      db.iY.f(11, -1, var4, 21, net.badlion.clientcommon.util.W.S(255, 50, 0, 50));
      db.iY.f(12, 0, var4 - 1, 20, net.badlion.clientcommon.util.W.S(255, 0, 0, 0));
      double var5 = var3 ? 0.2 : 0.25;
      int var7 = var3 ? 30 : 24;
      int var8 = var3 ? 10 : 8;
      net.badlion.clientcommon.util.aF.glScaled(var5, var5, 0.0);

      for (int var9 = 0; var9 < var1.size(); var9++) {
         this.a(this.bHL[var9], var7, var8 * var9 - (var3 ? 1 : 0), (String)var1.get(var9), var3, false, aCN.afV);
      }
   }

   private void a(int var1, int var2, int var3, float var4, net.badlion.clientcommon.util.U var5) {
      db.iW.dM(false);
      db.iW.aen();
      db.iW.aea();
      db.ja.a(6, Wf.a.POSITION_COLOR);
      db.ja.A(var1, var2, 0.0).p(var5.getRed(), var5.getGreen(), var5.getBlue(), var5.getAlpha()).endVertex();

      for (byte var6 = 0; var6 <= (int)(360.0F * var4); var6 += 10) {
         float var7 = (float)XG.sin(Math.toRadians(var6));
         float var8 = (float)XG.cos(Math.toRadians(var6));
         db.ja.A(var1 + var7 * var3, var2 - var8 * var3, 0.0).p(var5.getRed(), var5.getGreen(), var5.getBlue(), var5.getAlpha()).endVertex();
      }

      db.ja.RH();
      db.iW.adZ();
      db.iW.aem();
      db.iW.dM(true);
   }
}
