package net.badlion.a;
import mc.*;

import java.util.Map;
import java.util.UUID;
import java.util.Map.Entry;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ayG extends qH {
   private final zt cnZ;
   private final axR waypoint;
   private final axS coa;
   private final Runnable buP;
   private UUID cob = null;

   public ayG(axR var1, axS var2, Runnable var3) {
      super(false);
      this.waypoint = var1;
      this.coa = var2;
      this.buP = var3;
      zu var4 = ((Ab)new Ab().c(new String[]{"popup-menu", "lite-popup-menu"}))
         .d(
            new zu[]{
               ((Ab)new Ab().c(new String[]{"popup-menu-header", "lite-popup-menu-header"}))
                  .d(
                     new zu[]{
                        new Ah(this.getTitle()).c(new String[]{"popup-menu-header-title", "lite-popup-menu-header-title"}), new AB("lite-popup-menu").f(() -> {
                           this.close(true);
                           var3.run();
                        })
                     }
                  ),
               this.cnZ = new zt().c(new String[]{"popup-menu-anchor", "lite-popup-menu-anchor"}),
               ((Ab)new Ab().c(new String[]{"popup-menu-footer", "lite-popup-menu-footer"})).d(new zu[]{((AO)new AO(LC.b("Close")).f(() -> {
                  this.close(true);
                  var3.run();
               })).c(new String[]{"popup-menu-btn", "lite-popup-menu-btn"})})
            }
         );
      this.p(var4);
      this.bQ("waypoints-edit-waypoint-visual-menu");
      this.init();
      this.bmQ();
      this.aG(false);
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private String getTitle() {
      boolean var1 = this.waypoint == null && this.coa != null;
      boolean var2 = this.waypoint == null && this.coa == null;
      if (var1) {
         return LC.b("Edit Waypoint Group");
      } else {
         return var2 ? LC.b("Edit Default Settings") : LC.b("Edit Waypoint");
      }
   }

   private void bmQ() {
      for (zu var2 : this.cnZ.getChildren()) {
         var2.rE();
      }

      this.cnZ.Bi();
      this.bmT();
      axJ var13 = db.getInstance().getActiveModProfile().getWaypoints();
      boolean var14 = this.waypoint == null && this.coa != null;
      boolean var3 = this.waypoint == null && this.coa == null;
      axQ var4 = var3 ? var13.blG() : (var14 ? this.coa.bmm() : this.waypoint.bmm());
      axP var5 = var3 ? null : (var14 ? this.coa.bmx() : this.waypoint.bmp());
      YO var6 = new YO(var13, 600.0F);
      if (!var3) {
         YQ var7 = var6.fg(LC.b("Override Settings"));
         if (var14) {
            var7.fh(LC.b("By default waypoint groups copy the visual settings"));
            var7.fh(LC.b("from the global default."));
         } else {
            var7.fh(LC.b("By default waypoints copy the settings from the group."));
         }

         if (!var14) {
            var7.a(new Zh(LC.b("Overwrite Waypoint's Render When"), new MutableBoolean(var5 != null), var1 -> {
               if (var1.isTrue()) {
                  this.waypoint.a(this.coa.bmx().blY());
               } else {
                  this.waypoint.a(null);
               }

               this.waypoint.bmr();
               this.bmQ();
            }));
         }

         var7.a(
            new Zh(
               var14 ? LC.b("Overwrite Waypoint Group's Visual Settings") : LC.b("Overwrite Waypoint's Visual Settings"),
               new MutableBoolean(var4 != null),
               var2x -> {
                  axQ var3x = null;
                  if (var2x.isTrue()) {
                     if (var14) {
                        var3x = db.getInstance().getActiveModProfile().getWaypoints().blG().blZ();
                     } else {
                        var3x = this.coa.bmv().blZ();
                     }
                  }

                  if (var14) {
                     this.coa.a(var3x);
                     this.coa.bmr();
                  } else {
                     this.waypoint.a(var3x);
                     this.waypoint.bmr();
                  }

                  this.bmQ();
               }
            )
         );
      }

      if (var5 != null) {
         YQ var15 = var6.fg(LC.b("Render When"));

         for (net.badlion.a.ayv var11 : net.badlion.a.ayv.values()) {
            if (var11.shouldShowSetting(var5)) {
               var15.a(var11.buildOption(var5, this.J(this::bmQ)));
            }
         }
      }

      if (var4 != null) {
         if (var3 || var14 && this.coa.bmw() == ayx.ORDERED_LINES) {
            YQ var16 = var6.fg(LC.b("Ordered Waypoint Options"));
            var16.a(new Ze<>(LC.b("Line Start"), var4.bml(), net.badlion.a.ayu.values(), this.e(var4::a)));
         }

         YQ var17 = var6.fg(LC.b("Visual Options"));
         var17.a(
            new Zj(LC.b("Waypoint Color"), var4.getColor(), this.bmR()),
            new Zh(LC.b("Box Block"), var4.bmd(), this.bmR()),
            new Zh(LC.b("Text Marker"), var4.bmk(), this.e(var1 -> this.bmQ()))
         );
         if (var4.bmk().isTrue()) {
            var17.a(
               new Zj(LC.b("Background Color"), var4.Ic(), this.bmR()).a(var4.bma(), this.bmR()),
               new Zj(LC.b("Text Color"), var4.getTextColor(), this.bmR()),
               new Zh(LC.b("Badlion Font"), var4.iG(), this.bmR())
            );
         }

         var17.a(new Zh(LC.b("Show Beam"), var4.bmb(), this.e(var1 -> this.bmQ())));
         if (var4.bmb().isTrue()) {
            var17.a(new Zh(LC.b("Beam To Bedrock"), var4.bmc(), this.bmR()), new Ze<>(LC.b("Beam Mode"), var4.blT(), axJ.b.values(), this.e(var4::b)));
         }

         YQ var19 = var6.fg(LC.b("Integrations"));
         var19.a(new Zj(LC.b("Direction Mod Marker"), var4.bmf(), this.bmR()).a(var4.bme(), this.e(var1 -> this.bmQ())));
         if (var4.bme().isTrue()) {
            var19.a(new Ze<>(LC.b("Direction Mod Marker Type"), var4.bmg(), aBR.values(), this.e(var4::c)));
         }

         var19.a(new Zj(LC.b("Minimap Mod Marker"), var4.bmi(), this.bmR()).a(var4.bmh(), this.e(var1 -> this.bmQ())));
         if (var4.bmh().isTrue()) {
            var19.a(new Ze<>(LC.b("Minimap Mod Marker Type"), var4.bmj(), aBR.values(), this.e(var4::d)));
         }
      }

      Map var18 = var6.r(var13);

      for (Entry var21 : var18.entrySet()) {
         FN var22 = new FN(var13, null, (String)var21.getKey(), 600.0F);

         for (Entry var12 : ((Map)var21.getValue()).entrySet()) {
            var22.a((String)var12.getValue(), (zu<?>)var12.getKey());
         }

         this.cnZ.y(var22);
         var22.k(this);
      }

      this.cnZ.Bl();
   }

   private <T> net.badlion.clientcommon.util.cx<T> bmR() {
      boolean var1 = this.waypoint == null && this.coa != null;
      boolean var2 = this.waypoint == null && this.coa == null;
      return var3 -> {
         if (var1) {
            this.coa.bmr();
         } else if (!var2) {
            this.waypoint.bmr();
         }
      };
   }

   private Runnable J(Runnable var1) {
      boolean var2 = this.waypoint == null && this.coa != null;
      boolean var3 = this.waypoint == null && this.coa == null;
      return () -> {
         var1.run();
         if (var2) {
            this.coa.bmr();
         } else if (!var3) {
            this.waypoint.bmr();
         }
      };
   }

   private <T> net.badlion.clientcommon.util.cx<T> e(net.badlion.clientcommon.util.ac<T> var1) {
      boolean var2 = this.waypoint == null && this.coa != null;
      boolean var3 = this.waypoint == null && this.coa == null;
      return var4 -> {
         var1.accept(var4);
         if (var2) {
            this.coa.bmr();
         } else if (!var3) {
            this.waypoint.bmr();
         }
      };
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      this.bmS();
   }

   private void bmS() {
      if (this.cob != null) {
         if (this.waypoint != null && this.waypoint instanceof ayM) {
            ((ayM)this.waypoint).F(this.cob);
         }

         if (this.coa != null && this.coa instanceof ayN) {
            ((ayN)this.coa).F(this.cob);
         }
      }
   }

   private void bmT() {
      this.bmS();
      if (this.waypoint != null && this.waypoint instanceof ayM) {
         this.cob = ((ayM)this.waypoint).M(() -> db.jp.b(this::bmQ, 0L));
      }

      if (this.coa != null && this.coa instanceof ayN) {
         this.cob = ((ayN)this.coa).e(var1 -> db.jp.b(this::bmQ, 0L));
      }
   }
}
