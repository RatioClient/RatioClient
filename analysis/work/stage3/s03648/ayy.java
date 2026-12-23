package net.badlion.a;
import mc.*;

import java.util.ArrayList;

public class ayy extends qH {
   private static final ET cnM = new net.badlion.a.ayz();
   private static final ET cnN = new ayA();
   private axS Fu;
   private boolean Fv;

   public ayy(double var1, double var3, double var5) {
      super(false);
      axR var7 = new axR();
      var7.B(var1);
      var7.C(var3);
      var7.D(var5);
      var7.a(new axP());
      var7.bmo();
      axJ var8 = db.getInstance().getActiveModProfile().getWaypoints();
      ArrayList var9 = new ArrayList<>(var8.blH());
      var9.add(null);
      this.Fu = var9.stream().filter(var1x -> var1x != null && var1x.getName().equals(var8.lastSelectedGroupName)).findFirst().orElse(null);
      if (this.Fu == null) {
         var8.lastSelectedGroupName = null;
         this.Fu = (axS)var9.get(0);
      }

      this.Fv = false;
      if (this.Fu == null) {
         this.Fu = new axS();
         this.Fv = true;
         var8.lastSelectedGroupName = this.Fu.getName();
      }

      EI var10 = (EI)((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner").z(var2 -> {
         this.Fu.lc(var2);
         var8.lastSelectedGroupName = this.Fu.getName();
      }).ck(this.Fu.getName()).bj(!this.Fv);
      Ah var11 = (Ah)((Ah)new Ah("<->").bT("lite-popup-menu-label")).bj(!this.Fv);
      EI var12 = (EI)((EI)new EI().bT("popup-menu-input-field"))
         .f("lite-popup-menu-input-field-inner")
         .z(var1x -> var8.expiryDurationMS = var8.expireSetting.getTimeMS(var1x))
         .ck(var8.expireSetting.formatTime(var8.expiryDurationMS))
         .c(cnM)
         .bj(var8.expireSetting == axJ.e.NEVER);
      Ah var13 = (Ah)((Ah)new Ah("<->").bT("lite-popup-menu-label")).bj(var8.expireSetting == axJ.e.NEVER);
      zu var14 = ((Ab)new Ab().bT("lite-popup-menu"))
         .d(
            new zu[]{
               ((Ab)new Ab().bT("lite-popup-menu-header"))
                  .d(
                     new zu[]{
                        new Ah(LC.translate("Add Waypoint From Chat")).bT("lite-popup-menu-header-title-small"), new AB("lite-popup-menu").f(this::close)
                     }
                  ),
               new zt()
                  .bT("lite-popup-menu-anchor-row")
                  .d(
                     new zu[]{
                        new Ah(LC.b("Name")).bT("lite-popup-menu-label"),
                        ((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner").z(var7::setName).ck(var7.getName())
                     }
                  ),
               new zt()
                  .bT("lite-popup-menu-anchor-row")
                  .d(
                     new zu[]{
                        (zu)((Ah)new Ah(LC.b("XYZ  ")).bT("lite-popup-menu-label")).P(8.0F),
                        ((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner").z(var1x -> {
                           try {
                              var7.B(Double.parseDouble(var1x));
                           } catch (Exception var3x) {
                           }
                        }).ck(String.valueOf(var7.getX())).c(cnN),
                        ((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner").z(var1x -> {
                           try {
                              var7.C(Double.parseDouble(var1x));
                           } catch (Exception var3x) {
                           }
                        }).ck(String.valueOf(var7.getY())).c(cnN),
                        ((EI)new EI().bT("popup-menu-input-field")).f("lite-popup-menu-input-field-inner").z(var1x -> {
                           try {
                              var7.D(Double.parseDouble(var1x));
                           } catch (Exception var3x) {
                           }
                        }).ck(String.valueOf(var7.lg())).c(cnN)
                     }
                  ),
               new zt()
                  .bT("lite-popup-menu-anchor-row")
                  .d(new zu[]{new Ah(LC.b("Group")).bT("lite-popup-menu-label"), new Dg<>(this.Fu, var9.toArray(new axS[0]), var4 -> {
                     if (var4 == null) {
                        this.Fv = true;
                        this.Fu = new axS();
                        var10.ck(this.Fu.getName());
                     } else {
                        this.Fv = false;
                        this.Fu = var4;
                     }

                     var8.lastSelectedGroupName = this.Fu.getName();
                     var10.bj(!this.Fv);
                     var11.bj(!this.Fv);
                  }, var0 -> var0 == null ? LC.b("+ New Group") : var0.getName()).bT("popup-menu-input-field").K(0.4F), var11, var10}),
               new zt()
                  .bT("lite-popup-menu-anchor-row")
                  .d(new zu[]{new Ah(LC.b("Expire")).bT("lite-popup-menu-label"), new Dg<>(var8.expireSetting, axJ.e.values(), var3x -> {
                     var8.expireSetting = var3x;
                     var12.ck("");
                     var8.expiryDurationMS = -1L;
                     if (var3x == axJ.e.NEVER) {
                        var13.bj(true);
                        var12.bj(true);
                     } else {
                        var13.bj(false);
                        var12.bj(false);
                     }
                  }, axJ.e::getDisplay).bT("popup-menu-input-field").K(0.4F), var13, var12}),
               ((Ab)new Ab().bT("lite-popup-menu-footer"))
                  .d(new zu[]{((AO)new AO(LC.b("Add Waypoint")).c(new String[]{"lite-popup-menu-btn", "lite-popup-confirm"})).f(() -> {
                     this.Fu.a(var7);
                     if (var8.expireSetting != axJ.e.NEVER) {
                        var7.aq(System.currentTimeMillis() + var8.expiryDurationMS);
                     }

                     if (this.Fv) {
                        var8.blH().add(this.Fu);
                     }

                     this.close();
                  })})
            }
         );
      this.p(var14);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }
}
