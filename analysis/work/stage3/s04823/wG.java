package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;

public class wG extends wx {
   private final zt Rw;
   private final Ew<?> FO;
   private zu<?> Ro;

   public wG() {
      super("left-blcs-menu");
      this.xy();
      this.FO = new Ew<Ew<?>>(LC.b("Category"), wF.NONE, wF.settings(), new wH(this), new wI(this))
         .y(this.Rw = new zt().bT("left-blcs-menu-container").y(this.b(false, this.Rk)));
      this.FO.a(aHj.SETTINGS);
      this.BI = this.FO.sk();
      this.BI.B(new wJ(this));
      this.BI.a(new Kg());
      this.p(this.FO);
      this.init();
      super.I(db.minecraft.UH(), db.minecraft.UI());
      this.aL(true);
      this.a(new yX(zc.RIGHT, 100L));
      this.bQ("settings-menu");
      this.a(1, new JW(LC.b("New Emote Settings"), LC.b("We added new options for emotes for you to use"), this.Ro));
   }

   public Ew<?> xH() {
      return this.FO;
   }

   public void aA(boolean var1) {
      this.a(var1, null);
   }

   @Override
   protected wF sO() {
      return wF.NONE;
   }

   @Override
   public void b(wF var1) {
      this.a(false, var1);
   }

   public void a(boolean var1, wF var2) {
      var2 = var2 == null ? this.Rk : var2;

      for (zu var4 : this.Rw.getChildren()) {
         var4.rE();
      }

      this.Rw.getChildren().clear();
      this.Rw.y(this.b(var1, var2));

      for (zu var7 : this.Rw.getChildren()) {
         var7.k(this);
      }

      this.Rw.Bl();
      this.FO.a(LC.b("Category"), var2, wF.settings(), new wK(this), new wL(this));
      super.b(var2);
   }

   private zu<?> b(boolean var1, wF var2) {
      return !var1 && var2 == wF.NONE
         ? new zt().bT("smm-mods-container-main").l(this.xI())
         : new zt()
            .bT("left-blcs-menu-container")
            .d(
               new zu[]{
                  new zt()
                     .bT("smm-mod-options-header")
                     .d(new zu[]{new Ah(var2.getName()).bT("smm-mod-options-header-title"), new AB("mod-options").f(new wM(this))}),
                  new CX().bT("smm-mod-options-div"),
                  this.Ew = new zV().bT("left-blcs-menu-container-search")
               }
            );
   }

   private Collection<zu<?>> xI() {
      ArrayList var1 = new ArrayList();

      for (wF var5 : wF.settings()) {
         if (var5 != wF.NONE) {
            Ag var6 = new Ag(this, var5);
            var1.add(var6);
            if (var5 == wF.EMOTES) {
               this.Ro = var6;
            }
         }
      }

      return var1;
   }
}
