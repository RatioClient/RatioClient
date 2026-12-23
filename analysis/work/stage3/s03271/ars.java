package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.LinkedList;
import java.util.Map;
import java.util.Queue;
import java.util.Map.Entry;
import net.badlion.clientcommon.event.Event;

public class ars extends Ys {
   private static Xk bSV;
   private transient int adj = 0;
   private transient Map<Integer, ars.a> bSW = new HashMap<>();
   private transient Queue<Long> bSX = new LinkedList<>();

   public ars() {
      super("Dropship Alert", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fT) {
            this.adj++;
            if (this.adj >= 200) {
               this.adj = 0;
               this.aZi();
            }

            ArrayList var2 = new ArrayList();

            for (Entry var4 : this.bSW.entrySet()) {
               if (((ars.a)var4.getValue()).a(this)) {
                  var2.add(var4.getKey());
               }
            }

            for (Integer var8 : var2) {
               this.bSW.remove(var8);
            }

            Long var7 = this.bSX.peek();
            if (var7 != null) {
               if (System.currentTimeMillis() > var7) {
                  this.bSX.remove();
               } else {
                  long var9 = (var7 - System.currentTimeMillis()) / 1000L;
                  ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.b.DROPSHIP_ALERT, System.currentTimeMillis());
                  ais.bha.gV(WY.GOLD.toString() + var9 + "s");
               }
            }
         }

         super.onEvent(var1);
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled()
         && var1.showKuudraDropshipAlert.isTrue()
         && asw.isOnSkyblock()
         && asw.getCurrentLocation() != null
         && asw.getCurrentLocation() == asw.KUUDRAS_HOLLOW;
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showKuudraDropshipAlert.setValue(false);
      super.setDisabled();
   }

   private void aZi() {
      if (db.minecraft.kA() != null) {
         for (UI var3 : db.minecraft.kA().getEntities()) {
            if (var3.Xq() && this.bSW.get(var3.Wy()) == null) {
               this.bSW.put(var3.Wy(), new ars.a(var3.Wy()));
            }
         }
      }
   }

   public void aZj() {
      this.bSX.add(System.currentTimeMillis() + 6000L);
   }

   private static Xk aZk() {
      if (bSV == null) {
         bSV = db.minecraft.Vr().T(-102, 100, -106);
      }

      return bSV;
   }

   private class a {
      private int boA;
      private ars.b bSY;

      a(int var2) {
         this.boA = var2;
         this.bSY = ars.b.WAITING_FOR_ALERT;
      }

      public boolean a(ars var1) {
         UI var2 = this.kw();
         if (var2 != null && !var2.isDead()) {
            if (this.bSY == ars.b.WAITING_FOR_ALERT && var2.a(ars.aZk()) < 900.0) {
               this.bSY = ars.b.ALERTED;
               var1.aZj();
            }

            return false;
         } else {
            return true;
         }
      }

      private UI kw() {
         return db.minecraft.kA() == null ? null : db.minecraft.kA().ea(this.boA);
      }
   }

   private static enum b {
      WAITING_FOR_ALERT,
      ALERTED;
   }
}
