package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class Ew<T extends Ew<?>> extends zO<T> {
   protected Ab<?> adI;
   protected EN<?> BI;
   protected Ah<?> adJ;
   protected Dz<?> Iq;
   protected aHj GQ;

   public Ew() {
      this(null, null, null, null, null);
   }

   public <D extends Df> Ew(String var1, D var2, D[] var3, net.badlion.clientcommon.util.cx<D> var4, Function<D, String> var5) {
      boolean var6 = db.minecraft.kA() != null;
      ArrayList var8 = new ArrayList();
      if (var6) {
         var8.addAll(Arrays.asList(aHj.MODS, aHj.SETTINGS, aHj.PROFILES));
      }

      if (!var8.isEmpty()) {
         zu var7;
         this.d(new zu[]{var7 = new Ab().bT("left-igm-submenu-container")});

         for (aHj var10 : var8) {
            var7.y(((IH)new IH("left-igm-submenu", (String)null, var10.getName()).f(new Ex(this, var10))).s(this.b(var10)));
         }
      }

      this.b(var1, var2, var3, var4, var5);
      this.y(mx.ai(true));
   }

   public EN<?> sk() {
      return this.BI;
   }

   public void a(aHj var1) {
      this.GQ = var1;
   }

   public <D> void a(String var1, D var2, D[] var3, net.badlion.clientcommon.util.cx<D> var4, Function<D, String> var5) {
      this.adJ.ca(var1);
      List var6 = this.adI.getChildren();
      int var7 = var6.indexOf(this.Iq);
      this.Iq.rE();
      var6.remove(this.Iq);
      this.Iq = new Dz<>(var2, var3, var4, var5).bT("left-igm-dropdown");
      this.adI.a(var7, this.Iq);
      this.Iq.k(this.Hv);
      this.adI.Bl();
   }

   protected <D> void b(String var1, D var2, D[] var3, net.badlion.clientcommon.util.cx<D> var4, Function<D, String> var5) {
      boolean var6 = db.minecraft.kA() != null;
      this.adI = new Ab<Ab<Ab<?>>>().bT("left-igm-search-container").aH(2);
      if (var1 != null) {
         this.adI.d(new zu[]{this.adJ = new Ah<Ah<?>>(var1).bT("left-igm-dropdown-label"), this.Iq = new Dz<>(var2, var3, var4, var5).bT("left-igm-dropdown")});
      }

      this.adI.d(new zu[]{this.BI = new EN<EN<?>>().bT("left-igm-search")});
      if (var6) {
         this.adI.y(((AC)new AC("left-igm-pencil", gP.wJ).f(new Ey(this))).d(new zu[]{new II(LC.b("Enable GUI Editing")).a(IJ.a.DOWN)}));
      }

      this.y(this.adI);
   }

   private net.badlion.clientcommon.util.co<Boolean> b(aHj var1) {
      return new Ez(this, var1);
   }

   @Override
   public void init() {
      super.init();
      if (!db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
         this.Hv.aO(false);
      }
   }
}
