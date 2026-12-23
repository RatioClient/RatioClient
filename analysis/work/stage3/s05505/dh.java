package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.PI;
import net.badlion.a.PJ;
import net.badlion.a.WJ;
import net.badlion.a.Xv;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Yr;
import net.badlion.a.Zl;
import net.badlion.a.Zp;
import net.badlion.a.aBP;
import net.badlion.a.fC;
import net.badlion.a.fq;
import net.badlion.a.gm;
import net.badlion.a.gn;
import net.badlion.a.zu;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableDouble;

public class dh extends bF {
   private final transient WJ ceZ = net.badlion.a.db.jd.dY("blc/textures/slideout/mods/teamspeak/user_default_icon.png");
   private final transient WJ cfa = net.badlion.a.db.jd.dY("blc/textures/slideout/mods/teamspeak/user_talking_icon.png");
   private final transient WJ cfb = net.badlion.a.db.jd.dY("blc/textures/slideout/mods/teamspeak/user_sound_muted.png");
   private final transient WJ cfc = net.badlion.a.db.jd.dY("blc/textures/slideout/mods/teamspeak/user_mic_muted.png");
   private final transient List<PJ> cfd;
   private final transient List<String> cfe;
   @aBP
   private Xv.a menuKeybind = Xv.a.KEY_J;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private gm menuKeybinding = new gm(Xv.a.KEY_J, false, false, false);
   @aBP
   private dh.a serverHistory;
   @aBP
   private MutableDouble slideoutOpacity = new MutableDouble(0.5);

   public dh() {
      super(LC.cW("TeamSpeak"), LC.cW("Integration for using TeamSpeak from within your game"), false);
      this.setWikiUrl("https://support.badlion.net/hc/en-us/articles/360013976299-Teamspeak-Overlay-Mod");
      this.iconDimension = new net.badlion.clientcommon.util.aU(80, 80);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.259F, 0.119F, 177.0F, 138.0F, 1920, 1080));
      this.cfd = new ArrayList<>(5);
      this.cfd.add(new PJ(1, LC.cW("Username"), true, false, true, true, false, false, 0));
      this.cfd.add(new PJ(2, LC.cW("Username"), true, true, false, false, false, false, 0));
      this.cfd.add(new PJ(3, LC.cW("Username"), true, false, true, false, false, false, 0));
      this.cfd.add(new PJ(4, LC.cW("Username"), true, false, false, false, false, true, 0));
      this.cfd.add(new PJ(5, LC.cW("Username"), true, false, false, false, false, false, 0));
      this.cfe = new ArrayList<>(2);
      this.cfe.add(LC.cW("§7Spooderman has left the chat"));
      this.cfe.add(LC.cW("Ironmon has entered the chat"));
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.menuKeybinding.b(this.menuKeybind);
         this.migratedKeys = true;
      }

      this.menuKeybinding.c(Xv.a.KEY_J);
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("TeamSpeak"), LC.b("Open Menu"), this.menuKeybinding, new di(this)));
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL).a(new Zp(LC.b("Menu Key"), this.menuKeybinding), new Zl(LC.b("Slideout Opacity"), this.slideoutOpacity, 0.0F, 1.0F, 0.1F));
      return var3.r(this);
   }

   @Override
   public void reset() {
      super.reset();
      this.slideoutOpacity.setValue(0.5);
      this.menuKeybinding.reset();
      this.refreshSettingsPage();
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fq) {
         if (!this.isEnabled() && net.badlion.a.db.jJ.SY()) {
            net.badlion.a.db.jJ.SX();
         } else if (this.isEnabled() && !net.badlion.a.db.jJ.SY()) {
            net.badlion.a.db.jJ.SW();
         }
      }

      if (var1 instanceof fC && this.isEnabled()) {
         boolean var2 = ((fC)var1).lw();
         boolean var3 = net.badlion.a.db.getInstance().fD().isOpen();
         int var4 = 5;
         int var5;
         List var6;
         if (var2) {
            var5 = 0;
            var6 = this.cfd;
         } else {
            Pair var7 = net.badlion.a.db.jJ.Tb();
            if (var7.getA() == null) {
               var5 = 0;
               var6 = Collections.emptyList();
            } else {
               var5 = ((PI)var7.getA()).aGp;
               var6 = (List)var7.getB();
            }

            if (var6.isEmpty() && var3) {
               var5 = 0;
               var6 = this.cfd;
            }
         }

         if (!var6.isEmpty()) {
            this.aDY();
            net.badlion.clientcommon.util.aF.glScaled(2.1625, 2.1625, 1.0);
            byte var19 = 8;
            int var8 = Math.max(var4 + var19 * var6.size() + 19, 64);
            net.badlion.clientcommon.util.aP.a(0.0F, 0.0F, 82.0F, var8, 2.0F, -2145575651);

            for (PJ var10 : var6) {
               int var12 = -1;
               byte var15 = 0;
               byte var16 = -2;
               byte var17 = 10;
               net.badlion.a.db.iW.adZ();
               WJ var11;
               byte var13;
               byte var14;
               if (var10.soundMuted) {
                  var11 = this.cfb;
                  var13 = 5;
                  var14 = 5;
                  var16 = -3;
                  var15 = -1;
                  net.badlion.clientcommon.util.W.v(-1, true);
                  net.badlion.a.db.jl.a(this.cfc);
                  net.badlion.a.db.iY.b(9, var4 + 1, 0.0F, 0.0F, 5, 5, 5.0F, 5.0F);
                  var17 += 5;
               } else if (!var10.micMuted && (var10.userTalkPower >= var5 || var10.aGt)) {
                  if (var10.whispering) {
                     var11 = this.cfa;
                     var12 = -5564660;
                     var13 = 4;
                     var14 = 2;
                     var16 = -1;
                  } else if (var10.talking) {
                     var11 = this.cfa;
                     var13 = 4;
                     var14 = 2;
                     var16 = -1;
                     if (var10.commander) {
                        var12 = -1844192;
                     }
                  } else {
                     var11 = this.ceZ;
                     var13 = 3;
                     var14 = 3;
                     if (var10.commander) {
                        var12 = -673520;
                     }
                  }
               } else {
                  var11 = this.cfc;
                  var13 = 5;
                  var14 = 5;
                  var16 = -3;
                  var15 = -1;
               }

               net.badlion.clientcommon.util.W.v(var12, true);
               net.badlion.a.db.jl.a(var11);
               net.badlion.a.db.iY.b(4 + var15, var4 + 4 + var16, 0.0F, 0.0F, var13, var14, var13, var14);
               net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               net.badlion.a.db.badlionFontRenderer.a(var17, var4, var10.name, 6.0F, net.badlion.clientcommon.util.h.a.TEXT);
               var4 += var19;
               net.badlion.clientcommon.util.W.aeq();
            }

            net.badlion.a.db.iY.f(5, var8 - 18, 78, var8 - 17, -10525842);
            List var20;
            if (var2) {
               var20 = LC.u(this.cfe);
            } else {
               var20 = net.badlion.a.db.jJ.Ta();
            }

            var4 = var8 - 16;
            if (var20.size() == 1) {
               var4 += 6;
            }

            net.badlion.a.db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);

            for (String var22 : var20) {
               net.badlion.a.db.badlionFontRenderer.a(5.0F, var4, var22, 6.0F, net.badlion.clientcommon.util.h.a.TEXT);
               var4 += 6;
            }

            this.aDZ();
         }
      }

      super.onEvent(var1);
   }

   public dh.a bgv() {
      return this.serverHistory;
   }

   public void a(dh.a var1) {
      this.serverHistory = var1;
   }

   public MutableDouble jF() {
      return this.slideoutOpacity;
   }

   public static class a {
      @aBP
      private final String address;
      @aBP
      private final String password;
      @aBP
      private final String nickname;

      public a(String var1, String var2, String var3) {
         this.address = var1;
         this.password = var2;
         this.nickname = var3;
      }

      public String getAddress() {
         return this.address;
      }

      public String getPassword() {
         return this.password;
      }

      public String bgw() {
         return this.nickname;
      }
   }
}
