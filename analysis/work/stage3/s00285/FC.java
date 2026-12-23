package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import net.badlion.clientcommon.util.Pair;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class FC extends zu<FC> implements zV.b {
   private final Yq GR;
   private final List<? extends aHf> Ea;
   private final net.badlion.clientcommon.util.cx<aHf> agl;
   private final nd modMenuType;
   private final zV BX;
   private final Map<aHf, AC<?>> agm = new HashMap<>();
   private Pair<zt, ? extends Ab<?>> agn;
   private net.badlion.clientcommon.util.cx<aHf> ago;

   public FC(Yq var1, float var2, List<? extends aHf> var3, net.badlion.clientcommon.util.cx<aHf> var4, adL<aHf, Float, List<zu<?>>> var5) {
      this.GR = var1;
      this.Ea = var3;
      this.agl = var4;
      this.modMenuType = db.getInstance().fu().hl();
      this.bT("mod-list-options").h(var2, 0.0F, var2, Float.MAX_VALUE);
      this.y(this.BX = new zV().bT("mod-list-options-search").h(var2, 0.0F, var2, Float.MAX_VALUE));
      Ab var6 = null;
      String var7 = "";
      if (db.eX()) {
         var7 = "lite";
      }

      for (aHf var9 : this.Ea) {
         byte var10;
         if (db.getInstance().fu().hl() == nd.CENTER) {
            var10 = 35;
         } else {
            var10 = 24;
         }

         var2 -= var10;
         zt var11 = new zt().bT("mod-list-options-option").h(var2, 0.0F, var2, Float.MAX_VALUE);
         zt var12;
         var11.y(
            new zt()
               .bT("mod-list-options-option-header")
               .h(var2, 0.0F, var2, Float.MAX_VALUE)
               .d(
                  new zu[]{
                     (zu)((Ah)((Ah)new Ah(var9.aqI()).bT("mod-list-options-option-header-title")).bT(var7 + "-mod-list-options-option-header-title"))
                        .aa(var2 - 130.0F),
                     var12 = new zt().bT("mod-list-options-option-header-buttons").d(new zu[]{new Aw(new MutableBoolean(var9.isEnabled()), var3x -> {
                        if (var1.isEnabled()) {
                           var9.setEnabled(var3x.booleanValue());
                           if (this.ago != null) {
                              this.ago.update(var9);
                           }
                        }
                     }).bT("mod-list-options-option-header-buttons-checkbox")})
                  }
               )
         );
         if (this.agl != null) {
            var12.y(new Az("mod-list-options-option-header-buttons", gP.vk).f(new FD(this, var9)).cd(LC.b("Click again to delete")));
         }

         if (var5 != null) {
            AC var13 = (AC)new AC("mod-list-options-option-header-buttons", gP.vv).f(new FE(this, var9));
            var12.y(var13);
            if (var9.aqJ()) {
               List var14 = (List)var5.apply(var9, var2);
               if (var14 != null) {
                  var6 = (Ab)((Ab)((Ab)new Ab().bT("mod-list-options-option-sub")).h(var2 - 4.0F, 0.0F, var2 - 4.0F, Float.MAX_VALUE)).l(var14);
                  if (this.modMenuType != nd.CENTER) {
                     var6.O(4.0F);
                  }

                  var11.y(var6);
               }

               this.agn = Pair.of(var11, var6);
            }

            this.agm.put(var9, var13);
         }

         this.BX.a(new zV.a(var9.apv(), var11));
         var2 += var10;
      }

      this.a(new Kc[]{Kc.RENDER});
   }

   @Override
   public void a(IR var1) {
      for (Entry var3 : this.agm.entrySet()) {
         if (((aHf)var3.getKey()).aqJ() && ((AC)var3.getValue()).isRegistered()) {
            AC var4 = (AC)var3.getValue();
            gM var5 = ((AC)var3.getValue()).nv();
            Ji var6 = var5.oe();
            float var10 = 0.0F;
            float var11 = 0.0F;
            float var7;
            float var8;
            float var9;
            if (this.modMenuType == nd.CENTER) {
               var7 = var4.width;
               var8 = var4.height;
               var9 = var6.IH();
               var11 = var6.II();
            } else {
               var7 = var4.width;
               var8 = var4.height + 5.0F;
               var9 = var6.IH();
               var10 = var6.IH();
            }

            gI.c(var4.x - 4.0F, var4.y - 4.0F, var7 + 8.0F, var8 + 6.0F, var9, var11, var10, 0.0F, var5.getColor());
            this.a(var5.op(), var6);
         }
      }

      super.a(var1);
   }

   @Override
   public void aK(String var1) {
      this.BX.aK(var1);
      this.EB();
   }

   @Override
   public String BS() {
      StringBuilder var1 = new StringBuilder();

      for (aHf var3 : this.Ea) {
         if (var1.length() != 0) {
            var1.append(zV.Xn);
         }

         var1.append(var3.apv());
      }

      return var1.toString();
   }

   @Override
   public void reset() {
      this.BX.reset();
      this.EB();
   }

   public void EB() {
      if (this.agn != null) {
         if (this.agn.getA().isRegistered()) {
            this.agn.getB().e(this.Hv, true);
         } else {
            this.x((zu<?>)this.agn.getB());
            this.agn.getB().an(true);
         }
      }
   }

   private void a(aHf var1) {
      this.agl.update(var1);
      this.Ea.remove(var1);
      this.EC();
   }

   private void b(aHf var1) {
      if (var1.aqJ()) {
         var1.eH(false);
      } else {
         var1.eH(true);
         if (this.modMenuType == nd.CENTER) {
            for (aHf var3 : this.Ea) {
               if (!var1.equals(var3)) {
                  var3.eH(false);
               }
            }
         }
      }
   }

   private void EC() {
      yM var1 = db.getInstance().fI().r(nc.rb());
      if (var1 != null) {
         ((nc)var1).d(this.GR);
      }
   }

   public void E(net.badlion.clientcommon.util.cx<aHf> var1) {
      this.ago = var1;
   }
}
