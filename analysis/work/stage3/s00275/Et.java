package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import java.util.ArrayList;
import java.util.Arrays;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class Et<T extends Et<?>> extends Es<T> {
   private Ab<?> GP;
   private final EN<?> BI;
   private Ah<?> adF;
   private aHj GQ;

   public Et(String var1) {
      ArrayList var3 = new ArrayList();
      boolean var4 = db.minecraft.kA() != null;
      if (var4) {
         var3.addAll(Arrays.asList(aHj.MODS, aHj.SETTINGS, aHj.PROFILES, aHj.PREMIUM));
      }

      zu var2;
      Aa var5;
      this.bT("center-igm-container").d(new zu[]{var5 = new Aa(), var2 = new Ab().bT("center-igm-submenu-container")});
      if (!var4) {
         var5.BU();
         var2.y(new Ah(LC.b("BLC Options")).bT("center-igm-title-text"));
      }

      MutableBoolean var6 = db.getInstance().fu().iv();
      boolean var7 = var6 != null && var6.isTrue();
      boolean var8 = var7 && MG.dh("premium_glowing_1sttime_opened");

      for (aHj var10 : var3) {
         IH var11 = ((IH)new IH("center-igm-submenu", (String)null, var10.getName()).f(() -> {
            if (var10 == aHj.PROFILES) {
               db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Profiles").Qr());
            }

            if (var10 == aHj.PREMIUM && var7) {
               var6.setValue(false);
               JsonObject var5x = new JsonObject();
               var5x.addProperty("glow_shown", var8);
               db.getInstance().fn().a(No.CLIENT_PREMIUM_GLOW_OPENED_MENU_FIRSTTIME, var5x);
            }

            this.Hv.close();
            Class var7x = var10.getMenuSupplier().get();
            if (nc.class.isAssignableFrom(var7x)) {
               nc.Gl = null;
            }

            yM var6x = db.getInstance().fI().k(var7x).aY(true);
            var6x.b(this.Hv.zH());
         })).s(this.b(var10));
         if (var10 == aHj.PREMIUM) {
            var11.bT("center-igm-submenu-premium-btn");
            if (var8) {
               var11.bV("premiumCenterModMenuBttn");
               Jc var12 = new Jc().h(0.2F, 0.4F, 0.8F).a(Jd.NEW_USER);
               var11.a(var12);
            }
         }

         var2.y(var11);
      }

      if (var1 != null) {
         this.d(new zu[]{this.GP = new Ab<Ab<?>>().bT("center-igm-filter-box")});
         if (!var1.isEmpty()) {
            this.GP.d(new zu[]{this.adF = new Ah<Ah<?>>(var1).bT("center-igm-filter-box-title")});
         }
      }

      if (var4) {
         var2.y(((AC)new AC("center-igm-pencil", gP.wJ).f(new Eu(this))).d(new zu[]{new II(LC.b("Enable GUI Editing")).a(IJ.a.DOWN)}));
      }

      var2.d(this.BI = new EN<EN<?>>().bT("center-igm-search"));
      if (!var4) {
         this.BI.bT("center-igm-search-alone");
      }
   }

   @Override
   public Ab<?> st() {
      return this.GP;
   }

   @Override
   public void aW(String var1) {
      if (this.adF != null) {
         this.adF.ca(var1);
      }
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
      return new Ev(this, var1);
   }
}
