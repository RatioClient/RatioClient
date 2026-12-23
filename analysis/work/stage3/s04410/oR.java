package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;

public class oR<T extends oR<?>> extends Es<T> {
   private Ab<?> GP;
   private final EN<?> BI;
   private aHj GQ;

   public oR(boolean var1) {
      ArrayList var3 = new ArrayList<>(Arrays.asList(aHj.MODS, aHj.SKYBLOCK_STATS, aHj.SETTINGS, aHj.PROFILES, aHj.PREMIUM));
      zu var2;
      zR var4;
      this.bT("lite-center-igm-container").d(new zu[]{var4 = new zR(true, "skyblock", null), var2 = new Ab().bT("center-igm-submenu-container")});

      for (aHj var6 : var3) {
         IH var7 = ((IH)new IH("skyblock-center-igm-submenu", (String)null, var6.getName()).f(() -> {
            if (var6 == aHj.PROFILES) {
               db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Profiles").Qr());
            }

            this.Hv.close();
            Class var2x = var6.getMenuSupplier().get();
            yM var3x = db.getInstance().fI().k(var2x).aY(true);
            var3x.b(this.Hv.zH());
         })).s(this.b(var6));
         if (var6 == aHj.PREMIUM) {
            var7.bT("center-igm-submenu-premium-btn");
         }

         var2.y(var7);
      }

      if (var1) {
         this.d(new zu[]{this.GP = new Ab<Ab<?>>().bT("center-igm-filter-box")});
      }

      this.BI = var4.sk();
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
}
