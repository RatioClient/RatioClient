package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.UI;
import net.badlion.a.YO;
import net.badlion.a.Yv;
import net.badlion.a.aBP;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.eK;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class W extends bF {
   private final transient auh aUF;
   private final transient gp bYX = new gp("Combo");
   private final transient MutableInt renderStringId = new MutableInt(-1);
   private static long caR = -1L;
   private static long caS = 0L;
   private static long caT = -1L;
   private static long caU = 0L;
   private static long caV = 0L;
   @aBP
   private boolean useNewSize = false;

   public W() {
      super(LC.cW("Combo Counter"), LC.cW("Shows the number of repeated successful attacks"), false, Yv.PVP);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013931640-Combo-Counter-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(71, 80);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_RIGHT, 0.9953125F, 0.11388889F, 130.0F, 30.0F, 1920, 1080));
      this.bC(100, 1);
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.aUF = new auh(this);
      this.ccW = true;
      this.ccY = true;
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.ATTACK_ENTITY);
      this.registerEvent(net.badlion.clientcommon.event.a.PLAYER_UPDATE_HEALTH);
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.customModText.b(this);
      auf.registerCallback(this, auf.COMBO, new X(this));
      boolean var1 = net.badlion.a.db.getInstance().getWrapper().getActiveModProfile().getBoxForName(this.getBoxId()) == null;
      if (var1) {
         this.useNewSize = true;
      }

      if (this.useNewSize) {
         this.defaultBox.setSize(130.0F, this.defaultBox.getHeight());
      } else {
         this.defaultBox.setSize(160.0F, this.defaultBox.getHeight());
      }

      super.init();
      this.customModText.bhM().d("Combo: ", this.graphicModeSettings.ji().bBe()).a(auf.COMBO, this.graphicModeSettings.ji().bBe());
   }

   @Override
   public void reset() {
      this.customModText.bhU();
      this.defaultBox.setSize(130.0F, 30.0F);
      this.useNewSize = true;
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      super.a(var3, var2);
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         this.customModText.bhQ();
      }

      if (var1 instanceof eK) {
         caR = ((eK)var1).kw().Wy();
         caS = System.currentTimeMillis();
      }

      if (var1 instanceof net.badlion.a.fz) {
         caS = 0L;
         caV = 0L;
      }

      if (var1 instanceof fT) {
         long var2 = System.currentTimeMillis();
         if (var2 - caS > 2000L) {
            caS = 0L;
            caV = 0L;
            return;
         }
      }

      super.onEvent(var1);
   }

   public String bdU() {
      return String.valueOf(caV);
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         if (caU != 0L && System.currentTimeMillis() - caU > 2000L) {
            caV = 0L;
            caU = 0L;
         }

         switch (this.ccT) {
            case TEXT:
               String var9 = this.bdU();
               this.bYX.setValue(var9);
               this.a(var1, new gp[]{this.bYX});
               break;
            case GRAPHICS:
               boolean var2 = this.graphicModeSettings.iG().getValue() || !net.badlion.a.db.jn.Mm() || var1;
               if (this.customModText.bia()) {
                  this.customModText.bhR();
                  this.c(this.customModText.bhT(), this.customModText.bhS(), var2);
                  this.customModText.a(this.aUF, var1);
                  this.fe(var2);
               } else {
                  String var3 = (caV > 0L ? caV : "No") + " Combo";
                  boolean var4 = net.badlion.a.db.getInstance().fD().isOpen();
                  int var5 = this.ayg();
                  int var6 = this.ayf();
                  if (!var4) {
                     float var7 = this.graphicModeSettings.js().getValue();
                     if (var7 > 1.0F) {
                        float var8 = (float)Math.pow(var7 * 2.0F, 2.0);
                        var5 = (int)(var5 + 10.0F * var8);
                     }

                     if (this.bfE()) {
                        var5 += 8;
                     }
                  } else {
                     var3 = "No Combo";
                  }

                  this.fd(var2);
                  this.aUF.c(0.0F, 0.0F, var5, var6, this.graphicModeSettings.jg());
                  this.a(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var3));
                  this.fe(var2);
               }
         }
      }
   }

   public static void af(UI var0) {
      int var1 = var0.Wy();
      if (caR != -1L && var1 == caR) {
         caR = -1L;
         if (System.currentTimeMillis() - caS > 2000L) {
            caS = 0L;
            caV = 0L;
            return;
         }

         if (caT == var1) {
            caV++;
         } else {
            caV = 1L;
         }

         caU = System.currentTimeMillis();
         caT = var1;
      } else if (var0.Wy() == net.badlion.a.db.minecraft.UP().Wy()) {
         caV = 0L;
      }
   }
}
