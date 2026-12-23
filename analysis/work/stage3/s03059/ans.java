package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Map.Entry;
import org.joml.Vector2d;

public class ans extends anu {
   private transient HashMap<Xk, Long> bBm = new HashMap<>();
   private transient int adj = 0;

   public ans() {
      super(new Vector2d(1.0, 1.0), false);
   }

   @Override
   protected net.badlion.clientcommon.util.U aPR() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.endNodeColor.Ay();
   }

   @Override
   protected boolean aPS() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.highlightEnderNodes.isTrue();
   }

   @Override
   protected void KO() {
      this.adj++;
      if (this.adj > 20) {
         this.adj = 0;
         ArrayList var1 = new ArrayList();

         for (Entry var3 : this.bBm.entrySet()) {
            if ((Long)var3.getValue() < System.currentTimeMillis() - 2000L) {
               var1.add(var3.getKey());
            }
         }

         for (Xk var5 : var1) {
            this.bBm.remove(var5);
         }
      }

      if (this.adj % 5 == 0) {
         super.KO();
      }
   }

   @Override
   protected void b(ft var1) {
      if (asw.getCurrentLocation() != null && asw.getCurrentLocation().isInEnd()) {
         Xk var2 = null;
         if (XG.F(var1.ll() % 1.0, 0.25, 0.01) && XG.F(Math.abs(var1.lk() - 0.5) % 1.0, 0.0, 0.2) && XG.F(Math.abs(var1.lm() - 0.5) % 1.0, 0.0, 0.2)) {
            var2 = db.minecraft.Vr().T((int)Math.floor(var1.lk()), (int)Math.floor(var1.ll() - 1.0), (int)Math.floor(var1.lm()));
         }

         if (XG.F(var1.ll() % 1.0, 0.75, 0.01) && XG.F(Math.abs(var1.lk() - 0.5) % 1.0, 0.0, 0.2) && XG.F(Math.abs(var1.lm() - 0.5) % 1.0, 0.0, 0.2)) {
            var2 = db.minecraft.Vr().T((int)Math.floor(var1.lk()), (int)Math.floor(var1.ll() + 1.0), (int)Math.floor(var1.lm()));
         }

         if (XG.F(Math.abs(var1.lk()) % 1.0, 0.25, 0.01) && XG.F(Math.abs(var1.ll() - 0.5) % 1.0, 0.0, 0.2) && XG.F(Math.abs(var1.lm() - 0.5) % 1.0, 0.0, 0.2)) {
            var2 = db.minecraft.Vr().T((int)Math.floor(var1.lk() + 1.0), (int)Math.floor(var1.ll()), (int)Math.floor(var1.lm()));
         }

         if (XG.F(Math.abs(var1.lk()) % 1.0, 0.75, 0.01) && XG.F(Math.abs(var1.ll() - 0.5) % 1.0, 0.0, 0.2) && XG.F(Math.abs(var1.lm() - 0.5) % 1.0, 0.0, 0.2)) {
            var2 = db.minecraft.Vr().T((int)Math.floor(var1.lk() - 1.0), (int)Math.floor(var1.ll()), (int)Math.floor(var1.lm()));
         }

         if (XG.F(Math.abs(var1.lm()) % 1.0, 0.25, 0.01) && XG.F(Math.abs(var1.lk() - 0.5) % 1.0, 0.0, 0.2) && XG.F(Math.abs(var1.ll() - 0.5) % 1.0, 0.0, 0.2)) {
            var2 = db.minecraft.Vr().T((int)Math.floor(var1.lk()), (int)Math.floor(var1.ll()), (int)Math.floor(var1.lm() + 1.0));
         }

         if (XG.F(Math.abs(var1.lm()) % 1.0, 0.75, 0.01) && XG.F(Math.abs(var1.lk() - 0.5) % 1.0, 0.0, 0.2) && XG.F(Math.abs(var1.ll() - 0.5) % 1.0, 0.0, 0.2)) {
            var2 = db.minecraft.Vr().T((int)Math.floor(var1.lk()), (int)Math.floor(var1.ll()), (int)Math.floor(var1.lm() - 1.0));
         }

         if (var2 != null) {
            if (!db.minecraft.kA().k(var2).alW().alh()) {
               return;
            }

            if (this.bBm.get(var2) != null && this.bBm.get(var2) > System.currentTimeMillis() - 2000L) {
               this.A(var2);
            }

            this.bBm.put(var2, System.currentTimeMillis());
         }
      }
   }

   @Override
   protected boolean z(Xk var1) {
      if (asw.getCurrentLocation() != null && asw.getCurrentLocation().isInEnd()) {
         if (db.minecraft.UP().a(var1) > 2500.0) {
            return false;
         } else {
            return !db.minecraft.kA().k(var1).alW().alh() ? false : this.bBm.get(var1) != null && this.bBm.get(var1) > System.currentTimeMillis() - 2000L;
         }
      } else {
         return false;
      }
   }
}
