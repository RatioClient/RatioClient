package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.Arrays;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Zl;
import net.badlion.a.auf;
import net.badlion.a.auh;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.a.fq;
import net.badlion.a.gb;
import net.badlion.a.gp;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class bn extends bF {
   private final transient auh aUF;
   private final transient gp bYX = new gp("Online players");
   private final transient MutableInt renderStringId = new MutableInt(-1);
   private final transient int ccc = 10;
   private transient int ccd;
   private transient net.badlion.clientcommon.util.ce cce;
   private transient int ccf = 0;

   public bn() {
      super(LC.cW("Player Counter"), LC.cW("Shows the amount of online players on the current server."), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(98, 46);
      this.names.addAll(Arrays.asList("Population", "Online"));
      this.a(new gb[]{gb.GRAPHICS, gb.TEXT});
      this.h(new net.badlion.a.b(net.badlion.a.l.BOTTOM_LEFT, 0.390625F, 0.96666664F, 320.0F, 30.0F, 1920, 1080));
      this.bC(260, 1);
      this.aUF = new auh(this);
      this.ccW = false;
      this.ccY = true;
      this.ccZ = true;
   }

   @Override
   public void init() {
      this.customModText.b(this);
      auf.registerCallback(this, auf.PLAYER_COUNTER, new bo(this));
      super.init();
      this.customModText.bhM().d("Player Counter: ", this.graphicModeSettings.ji().bBe()).a(auf.PLAYER_COUNTER, this.graphicModeSettings.ji().bBe());
      if (this.graphicModeSettings.js().getValue() > 1.3F) {
         this.graphicModeSettings.js().setValue(1.3F);
      }

      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   public void reset() {
      this.customModText.bhU();
      this.defaultBox.setSize(320.0F, 30.0F);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      this.a(var3, var2, new bF[0]);
      this.a(var3);
      super.a(var3, var2);
      var3.a(YJ.ADVANCED).a(new Zl(LC.b("Text Size"), new bp(this), this.graphicModeSettings.js().getValue(), 0.2F, 1.3F, 0.1F));
      return var3.r(this);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.cce == null) {
         this.cce = new net.badlion.clientcommon.util.ce();
      }

      if (var1 instanceof fT) {
         this.ccf++;
         if (++this.ccf > 10 * 20) {
            this.ccf = 0;
            if (this.bfb()) {
               net.badlion.a.db.jp.l(this.cce);
            } else if (this.bfc()) {
               this.cce.ccd = net.badlion.a.db.minecraft.UY().acT().size();
            } else {
               this.cce.ccd = 1;
            }
         }
      }

      if (var1 instanceof fC) {
         this.customModText.bhQ();
      }

      if (var1 instanceof fq && this.bfb()) {
         this.ccd = this.cce.ccd;
      }

      super.onEvent(var1);
   }

   @Override
   protected void eF(boolean var1) {
      if (this.isEnabled()) {
         switch (this.ccT) {
            case TEXT:
               String var4 = this.bfa() ? LC.b("loading..") : this.beZ();
               this.bYX.setValue(var4);
               this.a(var1, new gp[]{this.bYX});
               break;
            case GRAPHICS:
               boolean var2 = this.graphicModeSettings.iG().getValue() || !net.badlion.a.db.jn.Mm() || var1;
               if (this.customModText.bia()) {
                  this.customModText.bhR();
                  this.c(this.customModText.bhT(), this.customModText.bhS(), var2);
                  this.customModText.a(this.aUF, var1);
               } else {
                  this.fd(var2);
                  String var3 = LC.b("Online Players{0} {1}", this.graphicModeSettings.jk().isTrue() ? ":" : "", this.bfa() ? LC.b("loading..") : this.beZ());
                  this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.graphicModeSettings.jg());
                  this.a(this.renderStringId, net.badlion.clientcommon.util.ab.mp(var3));
               }

               this.fe(var2);
         }
      }
   }

   public String beZ() {
      if (net.badlion.a.db.getInstance().fD().isOpen()) {
         return "100,000";
      } else {
         int var1 = this.cce.ccd;
         String var2 = this.cce.ccd + "";
         if (var1 > 100 && var1 < 10000) {
            var2 = var2.charAt(0) + "," + var2.substring(1);
         } else if (var1 >= 10000 && var1 < 100000) {
            var2 = var2.substring(0, 2) + "," + var2.substring(2);
         } else if (var1 >= 100000 && var1 < 1000000) {
            var2 = var2.substring(0, 3) + "," + var2.substring(3);
         } else if (var1 >= 1000000 && var1 < 10000000) {
            var2 = var2.charAt(0) + "," + var2.substring(1, 4) + "," + var2.substring(4);
         }

         return var2;
      }
   }

   private boolean bfa() {
      return this.cce.ccd == 0 && this.bfb();
   }

   private boolean bfb() {
      String var1 = net.badlion.a.db.minecraft.Vy();
      return !var1.equals("Not Connected") && !var1.equals("Realms") && !var1.equals("Singleplayer") && !var1.equals("LAN");
   }

   private boolean bfc() {
      String var1 = net.badlion.a.db.minecraft.Vy();
      return var1.equals("LAN");
   }
}
