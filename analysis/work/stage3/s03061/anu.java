package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashSet;
import net.badlion.clientcommon.event.Event;
import org.joml.Vector2d;
import org.joml.Vector3d;

public class anu extends Ys {
   private transient HashSet<Xk> bBn;
   private transient Vector2d bBo;
   private transient boolean border;

   public anu(Vector2d var1, boolean var2) {
      super("ParticleBlockHighlight", "", true);
      this.setShowInModslist(false);
      this.bBn = new HashSet<>();
      this.bBo = var1;
      this.border = var2;
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_RENDER);
      this.registerEvent(net.badlion.clientcommon.event.a.PARTICLE_EVENT);
   }

   @Override
   public void onEvent(Event var1) {
      ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      if (var2.isEnabled() && asw.isOnSkyblock() && db.minecraft.kA() != null && this.aPS()) {
         if (var1 instanceof fY) {
            this.aPT();
         }

         if (var1 instanceof fT) {
            this.KO();
         }

         if (var1 instanceof ft) {
            this.b((ft)var1);
         }
      } else {
         this.bBn.clear();
      }
   }

   protected void b(ft var1) {
   }

   protected boolean aPS() {
      return false;
   }

   protected boolean z(Xk var1) {
      return true;
   }

   protected net.badlion.clientcommon.util.U aPR() {
      return net.badlion.clientcommon.util.U.cEf;
   }

   protected void KO() {
      ArrayList var1 = new ArrayList();

      for (Xk var3 : this.bBn) {
         if (!this.z(var3)) {
            var1.add(var3);
         }
      }

      for (Xk var5 : var1) {
         this.bBn.remove(var5);
      }
   }

   public void A(Xk var1) {
      this.bBn.add(var1);
   }

   protected void aPT() {
      net.badlion.clientcommon.util.U var1 = this.aPR();
      db.iW.adZ();
      db.iW.aen();
      db.iW.adT();
      db.iW.adZ();
      db.iW.n(770, 771, 1, 0);
      db.iW.aes();
      Vector3d var2 = net.badlion.clientcommon.util.bi.l(db.ja.afe());
      db.iW.b(var2.negate());
      Wf var3 = db.ja;
      net.badlion.clientcommon.util.W.a(var1);

      for (Xk var5 : this.bBn) {
         var3.a(this.border ? 3 : 7, Wf.a.POSITION);
         double var6 = var5.getX();
         double var8 = var5.getY();
         double var10 = var5.getZ();
         double var12 = this.bBo.get(0);
         double var14 = this.bBo.get(1);
         var6 += 0.5 - var12 / 2.0;
         var10 += 0.5 - var12 / 2.0;
         if (this.border) {
            var3.A(var6 + 0.005 + var12, var8 + 0.005 + var14, var10 + 0.005 + var12).endVertex();
            var3.A(var6 + 0.005 + var12, var8 + 0.005 + var14, var10 - 0.005).endVertex();
            var3.A(var6 - 0.005, var8 + 0.005 + var14, var10 - 0.005).endVertex();
            var3.A(var6 - 0.005, var8 + 0.005 + var14, var10 + 0.005 + var12).endVertex();
            var3.A(var6 + 0.005 + var12, var8 + 0.005 + var14, var10 + 0.005 + var12).endVertex();
            var3.A(var6 + 0.005 + var12, var8 - 0.005, var10 + 0.005 + var12).endVertex();
            var3.A(var6 - 0.005, var8 - 0.005, var10 + 0.005 + var14).endVertex();
            var3.A(var6 - 0.005, var8 - 0.005, var10 - 0.005).endVertex();
            var3.A(var6 + 0.005 + var12, var8 - 0.005, var10 - 0.005).endVertex();
            var3.A(var6 + 0.005 + var12, var8 - 0.005, var10 + 0.005 + var12).endVertex();
            var3.A(var6 - 0.005, var8 - 0.005, var10 - 0.005).endVertex();
            var3.A(var6 - 0.005, var8 + 0.005 + var14, var10 - 0.005).endVertex();
            var3.A(var6 + 0.005 + var12, var8 + 0.005 + var14, var10 - 0.005).endVertex();
            var3.A(var6 + 0.005 + var12, var8 - 0.005, var10 - 0.005).endVertex();
            var3.A(var6 - 0.005, var8 - 0.005, var10 - 0.005).endVertex();
            var3.A(var6 + 0.005 + var12, var8 - 0.005, var10 + 0.005 + var12).endVertex();
            var3.A(var6 + 0.005 + var12, var8 - 0.005, var10 - 0.005).endVertex();
            var3.A(var6 + 0.005 + var12, var8 + 0.005 + var14, var10 - 0.005).endVertex();
            var3.A(var6 + 0.005 + var12, var8 + 0.005 + var14, var10 + 0.005 + var12).endVertex();
            var3.A(var6 + 0.005 + var12, var8 - 0.005, var10 + 0.005 + var12).endVertex();
            var3.A(var6 + 0.005 + var12, var8 - 0.005, var10 + 0.005 + var12).endVertex();
            var3.A(var6 + 0.005 + var12, var8 + 0.005 + var14, var10 + 0.005 + var12).endVertex();
            var3.A(var6 - 0.005, var8 + 0.005 + var14, var10 + 0.005 + var14).endVertex();
            var3.A(var6 - 0.005, var8 - 0.005, var10 + 0.005 + var14).endVertex();
            var3.A(var6 + 0.005 + var12, var8 - 0.005, var10 + 0.005 + var12).endVertex();
            var3.A(var6 - 0.005, var8 - 0.005, var10 - 0.005).endVertex();
            var3.A(var6 - 0.005, var8 - 0.005, var10 + 0.005 + var12).endVertex();
            var3.A(var6 - 0.005, var8 + 0.005 + var14, var10 + 0.005 + var12).endVertex();
            var3.A(var6 - 0.005, var8 + 0.005 + var14, var10 - 0.005).endVertex();
            var3.A(var6 - 0.005, var8 - 0.005, var10 - 0.005).endVertex();
         } else {
            var3.A(var6 - 0.01, var8 - 0.01, var10 - 0.01).endVertex();
            var3.A(var6 - 0.01, var8 - 0.01, var10 + 0.01 + var12).endVertex();
            var3.A(var6 - 0.01, var8 + 0.01 + var14, var10 + 0.01 + var12).endVertex();
            var3.A(var6 - 0.01, var8 + 0.01 + var14, var10 - 0.01).endVertex();
            var3.A(var6 - 0.01, var8 - 0.01, var10 + 0.01 + var14).endVertex();
            var3.A(var6 - 0.01, var8 - 0.01, var10 - 0.01).endVertex();
            var3.A(var6 + 0.01 + var12, var8 - 0.01, var10 - 0.01).endVertex();
            var3.A(var6 + 0.01 + var12, var8 - 0.01, var10 + 0.01 + var12).endVertex();
            var3.A(var6 - 0.01, var8 - 0.01, var10 - 0.01).endVertex();
            var3.A(var6 - 0.01, var8 + 0.01 + var14, var10 - 0.01).endVertex();
            var3.A(var6 + 0.01 + var12, var8 + 0.01 + var14, var10 - 0.01).endVertex();
            var3.A(var6 + 0.01 + var12, var8 - 0.01, var10 - 0.01).endVertex();
            var3.A(var6 + 0.01 + var12, var8 - 0.01, var10 + 0.01 + var12).endVertex();
            var3.A(var6 + 0.01 + var12, var8 - 0.01, var10 - 0.01).endVertex();
            var3.A(var6 + 0.01 + var12, var8 + 0.01 + var14, var10 - 0.01).endVertex();
            var3.A(var6 + 0.01 + var12, var8 + 0.01 + var14, var10 + 0.01 + var12).endVertex();
            var3.A(var6 + 0.01 + var12, var8 + 0.01 + var14, var10 + 0.01 + var12).endVertex();
            var3.A(var6 + 0.01 + var12, var8 + 0.01 + var14, var10 - 0.01).endVertex();
            var3.A(var6 - 0.01, var8 + 0.01 + var14, var10 - 0.01).endVertex();
            var3.A(var6 - 0.01, var8 + 0.01 + var14, var10 + 0.01 + var12).endVertex();
            var3.A(var6 + 0.01 + var12, var8 - 0.01, var10 + 0.01 + var12).endVertex();
            var3.A(var6 + 0.01 + var12, var8 + 0.01 + var14, var10 + 0.01 + var12).endVertex();
            var3.A(var6 - 0.01, var8 + 0.01 + var14, var10 + 0.01 + var14).endVertex();
            var3.A(var6 - 0.01, var8 - 0.01, var10 + 0.01 + var14).endVertex();
         }

         var3.RH();
      }

      db.iW.aet();
      db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      db.iW.aea();
      db.iW.adT();
      db.iW.aem();
   }
}
