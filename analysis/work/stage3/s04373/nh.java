package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class nh<T extends nh<?>> extends Es<T> {
   private Ab<?> GP;
   private final EN<?> BI;
   private aHj GQ;

   public nh() {
      this(false, false);
   }

   public nh(boolean var1) {
      this(var1, false);
   }

   public nh(boolean var1, boolean var2) {
      boolean var3 = db.minecraft.kA() != null;
      ArrayList var5;
      if (var3) {
         var5 = new ArrayList<>(Arrays.asList(aHj.MODS, aHj.SETTINGS, aHj.PROFILES, aHj.PREMIUM));
      } else {
         var5 = new ArrayList<>(Arrays.asList(aHj.SETTINGS, aHj.PROFILES));
      }

      zu var4;
      this.bT("lite-center-igm-container").d(new zu[]{new ng(true, "skyblock", null), var4 = new Ab().bT("blc4-center-igm-submenu-container")});
      MutableBoolean var6 = db.getInstance().fu().iv();
      boolean var7 = var6 != null && var6.isTrue();
      boolean var8 = var7 && MG.dh("premium_glowing_1sttime_opened");

      for (aHj var10 : var5) {
         IH var11 = ((IH)new IH("blc4-center-igm-submenu", (String)null, var10.getName()).f(() -> {
            if (var10 == aHj.PROFILES) {
               db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Profiles").Qr());
            }

            if (var10 == aHj.PREMIUM && var7) {
               var6.setValue(false);
               JsonObject var6x = new JsonObject();
               var6x.addProperty("glow_shown", var8);
               db.getInstance().fn().a(No.CLIENT_PREMIUM_GLOW_OPENED_MENU_FIRSTTIME, var6x);
            }

            this.Hv.close();
            Class var10x = var10.getMenuSupplier().get();
            yM var7x = db.getInstance().fI().k(var10x).aY(true);
            Object var8x = !var3 ? new yf() : this.Hv.zH();
            var7x.b((yM)var8x);
            if (var10 == aHj.MODS && this.GQ == aHj.MODS && var7x instanceof nc) {
               nc var9 = (nc)var7x;
               if (nc.Gl != null) {
                  var9.ah(true);
               }
            }
         })).s(this.b(var10));
         if (var10 == aHj.PREMIUM) {
            var11.bT("center-igm-submenu-premium-btn");
            if (var7) {
               Jc var12 = new Jc().a(Jd.NEW_USER);
               String var13 = "premiumModMenuBttnNewlySubbedB";
               if (var8) {
                  var13 = "premiumModMenuBttnNewlySubbed";
                  var12.h(0.2F, 0.4F, 0.8F);
               }

               var11.bV(var13);
               var11.a(var12);
            }
         }

         var4.y(var11);
      }

      var4.d(var2 ? ((AC)new AC("blc4-igm-hamburger", gP.vA).f(() -> {
         MutableBoolean var1x = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getCompactModSquares();
         var1x.setValue(!var1x.booleanValue());
         if (this.Hv instanceof nc) {
            nc var2x = (nc)this.Hv;
            if (var2x.sm() != null && var2x.sm().isSupportingModSquareSizes()) {
               var2x.sf();
            }

            var2x.sa();
         }
      })).y(new II(LC.b("Toggle Mod Square Sizes")).a(IJ.a.MOUSE_BOTTOM)) : null, this.BI = new EN<EN<?>>()
         .bT("blc4-center-igm-search" + (var2 ? "-mods" : "")));
      if (!var1) {
         this.d(new zu[]{this.GP = new Ab<Ab<?>>().bT("center-igm-filter-box")});
      }
   }

   public void a(wD var1) {
      this.GP.d(new zu[]{new Ah(LC.b("Overview")).bT("blc4-center-igm-tab-title")});

      for (wF var5 : wF.settings()) {
         if (var5 != wF.NONE) {
            this.GP.y(new ni(var5.getLiteTexture(), var5.getName()).s(() -> wx.xx() == var5).f(() -> {
               var1.b(var5);
               nc var2 = db.getInstance().fI().r(nc.rb());
               if (var2 != null) {
                  var2.sd();
               }
            }));
         }
      }
   }

   public void sr() {
      this.GP.d(new zu[]{new Ah(LC.b("Filter")).bT("blc4-center-igm-tab-title")});

      for (Yv var4 : Yv.values()) {
         this.GP.y(new ni(var4.getTexture(), var4.getName()).s(() -> np.Gf == var4).f(() -> {
            np.Gf = var4;
            nc var1 = db.getInstance().fI().r(nc.rb());
            if (var1 != null) {
               var1.sa();
            }
         }));
      }
   }

   public void ss() {
      this.am(true);
   }

   public void am(boolean var1) {
      if (db.minecraft.kA() != null) {
         if (var1) {
            zu var2 = mx.ai(false);
            if (var2 != null) {
               this.GP.d(new zu[]{var2, ((AO)new AO(LC.b("Edit GUI")).bT("lite-center-igm-left-button-margin")).f(() -> {
                  nc.Gt = this.BI.Eg().DU();
                  db.getInstance().fI().l(lB.qS());
               })});
               return;
            }
         }

         if (MG.dh("web_menu") && this.GQ == aHj.SETTINGS && net.badlion.clientcommon.cef.b.gE()) {
            this.GP.y(((AO)new AO("Settings **").bT("lite-center-igm-left-button lite-center-igm-left-first-button")).f(() -> {
               db.getInstance().fI().o((Class<? extends yM>)this.Hv.getClass());
               db.getInstance().fI().d(new nf());
            }));
         }

         this.GP.d(new zu[]{((AO)new AO(LC.b("Edit GUI")).bT("lite-center-igm-left-button lite-center-igm-left-first-button")).f(() -> {
            nc.Gt = this.BI.Eg().DU();
            db.getInstance().fI().l(lB.qS());
         })});
      }
   }

   @Override
   public Ab<?> st() {
      return this.GP;
   }

   @Override
   public void aW(String var1) {
   }

   @Override
   public EN<?> sk() {
      return this.BI;
   }

   @Override
   public void a(aHj var1) {
      this.GQ = var1;
   }

   private net.badlion.clientcommon.util.co<Boolean> b(aHj var1) {
      return () -> this.GQ == var1;
   }

   @Override
   public void init() {
      super.init();
      if (!db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
         this.Hv.aO(false);
      }
   }
}
