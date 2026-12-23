package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;

public class EA<T extends EA<?>> extends Es<T> {
   private final EN<?> BI;
   private Ab<?> GP;
   private aHj GQ;

   public EA() {
      this(false);
   }

   public EA(boolean var1) {
      zR var2;
      this.bT("lite-center-igm-container").d(new zu[]{var2 = new zR()});
      if (var1) {
         var2.BI();
      }

      this.BI = var2.sk();
      this.d(new zu[]{this.GP = new Ab<Ab<?>>().bT("center-igm-filter-box")});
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

   public void DJ() {
      ArrayList var1 = new ArrayList();
      boolean var2 = db.minecraft.kA() != null;
      if (var2) {
         var1.addAll(Arrays.asList(aHj.MODS, aHj.SETTINGS, aHj.PROFILES, aHj.PREMIUM));
      }

      for (aHj var4 : var1) {
         this.GP.y(new IH("lite-center-igm-tab", (String)null, var4.getName()).s(() -> this.GQ == var4).f(() -> {
            if (var4 == aHj.PROFILES) {
               db.getInstance().fn().a(No.CLIENT_OPEN_MENU, new Ns("Profiles").Qr());
            }

            this.Hv.close();
            Class var2x = var4.getMenuSupplier().get();
            if (nc.class.isAssignableFrom(var2x)) {
               nc.Gl = null;
            }

            yM var3 = db.getInstance().fI().k(var2x).aY(true);
            var3.b(this.Hv.zH());
         }));
      }
   }

   public void ss() {
      zu var1 = mx.ai(false);
      if (var1 != null) {
         this.GP.d(new zu[]{var1, ((AO)new AO(LC.b("Edit GUI")).bT("lite-center-igm-left-button-margin")).f(() -> db.getInstance().fI().l(lB.qS()))});
      } else {
         this.GP
            .d(
               new zu[]{
                  ((AO)new AO(LC.b("Edit GUI")).bT("lite-center-igm-left-button lite-center-igm-left-first-button")).f(() -> db.getInstance().fI().l(lB.qS()))
               }
            );
      }
   }

   @Override
   public void init() {
      super.init();
      if (!db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
         this.Hv.aO(false);
      }
   }
}
