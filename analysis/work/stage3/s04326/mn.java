package net.badlion.a;
import mc.*;

import java.util.ArrayList;

public class mn extends qH {
   private axS Fu;
   private boolean Fv;

   public mn(axR var1) {
      super(false);
      axJ var2 = db.getInstance().getActiveModProfile().getWaypoints();
      ArrayList var3 = new ArrayList<>(var2.blH());
      var3.add(null);
      this.Fu = (axS)var3.get(0);
      this.Fv = false;
      if (this.Fu == null) {
         this.Fu = new axS();
         this.Fv = true;
      }

      EI var4;
      zt var5 = new zt()
         .bT("lite-popup-menu-anchor-row")
         .d(
            new zu[]{
               new Ah(LC.b("Name")).bT("lite-popup-menu-label"),
               var4 = ((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner").z(var1x -> this.Fu.lc(var1x)).ck(this.Fu.getName())
            }
         );
      if (!this.Fv) {
         var5.bj(true);
      }

      zu var6 = ((Ab)new Ab().bT("lite-popup-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("lite-popup-menu-header"))
                  .d(new zu[]{new Ah(LC.translate("Add Waypoint")).bT("lite-popup-menu-header-title-small"), new AB("lite-popup-menu").f(this::close)}),
               new zt()
                  .bT("lite-popup-menu-anchor-row")
                  .d(
                     new zu[]{
                        new Ah(LC.b("Name")).bT("lite-popup-menu-label"),
                        ((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner").z(var1::setName).ck(var1.getName())
                     }
                  ),
               new zt()
                  .bT("lite-popup-menu-anchor-row")
                  .d(
                     new zu[]{
                        new Ah(LC.b("X:")).bT("lite-popup-menu-label"),
                        ((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner").z(var1x -> {
                           try {
                              var1.B(Double.parseDouble(var1x));
                           } catch (Exception var3x) {
                           }
                        }).ck("" + var1.getX()),
                        new Ah(LC.b("Y:")).bT("lite-popup-menu-label"),
                        ((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner").z(var1x -> {
                           try {
                              var1.C(Double.parseDouble(var1x));
                           } catch (Exception var3x) {
                           }
                        }).ck("" + var1.getY()),
                        new Ah(LC.b("Z:")).bT("lite-popup-menu-label"),
                        ((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner").z(var1x -> {
                           try {
                              var1.D(Double.parseDouble(var1x));
                           } catch (Exception var3x) {
                           }
                        }).ck("" + var1.lg())
                     }
                  ),
               new zt()
                  .bT("lite-popup-menu-anchor-row")
                  .d(new zu[]{new Ah(LC.b("Group")).bT("lite-popup-menu-label"), new Dg<>(var3.get(0), var3.toArray(new axS[0]), var3x -> {
                     if (var3x == null) {
                        this.Fv = true;
                        this.Fu = new axS();
                        var4.ck(this.Fu.getName());
                     } else {
                        this.Fv = false;
                        this.Fu = (axS)var3x;
                     }

                     var5.bj(!this.Fv);
                  }, var0 -> var0 == null ? LC.b("New Group") : var0.getName()).bT("popup-menu-dropdown")}),
               var5,
               ((Ab)new Ab().bT("lite-popup-menu-footer"))
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.b("Cancel")).bT("lite-popup-menu-btn")).f(this::close),
                        ((AO)new AO(LC.b("Confirm")).c(new String[]{"lite-popup-menu-btn", "lite-popup-confirm"})).f(() -> {
                           this.Fu.a(var1);
                           if (this.Fv) {
                              var2.blH().add(this.Fu);
                           }

                           this.close();
                        })
                     }
                  )
            }
         );
      this.p(var6);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
