package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class are extends ait {
   private final transient MutableInt bIW = new MutableInt(-1);
   private final transient auh aUF = new auh(this);
   private final transient Xl bSa = net.badlion.clientcommon.util.ab.mp("Warning! Mouse Lock Active");
   private final transient Xl bSb = net.badlion.clientcommon.util.ab.mp("Mouse Lock Warning Text");
   private transient boolean acx = false;
   private transient boolean bSc = false;

   public are() {
      super("SkyblockFarmingMouseLock", "", false);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(l.TOP_LEFT, 0.5F, 0.5F, 320.0F, 30.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.MOUSE_MOVE_POLL);
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1.getEventType() == net.badlion.clientcommon.event.a.MOUSE_MOVE_POLL) {
            fs var2 = (fs)var1;
            if (this.aYo()) {
               if (!this.acx && Math.abs(var2.li()) <= 1.0 && Math.abs(var2.lj()) <= 1.0) {
                  this.acx = true;
               }

               if (this.acx) {
                  var1.setCancelled(true);
               }
            } else {
               this.acx = false;
            }
         }

         super.onEvent(var1);
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      boolean var2 = var1.mouseLock.isTrue();
      boolean var3 = var1.mouseLockScatha.isTrue();
      asw var4 = asw.getCurrentLocation();
      boolean var5 = db.minecraft.UP() != null && var4 != null && var1.isEnabled() && asw.isOnSkyblock();
      var5 = var5 && !this.bSc;
      var5 = var5 && (var2 && var4 == asw.THE_GARDEN || var3 && var4.isInCrystalHollows());
      if (!var5) {
         this.acx = false;
      }

      return var5;
   }

   @Override
   protected void eF(boolean var1) {
      if (db.getInstance().fD().isOpen() || this.aYo()) {
         aCN var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().mouseLockWarningColor;
         if (var2.isEnabled()) {
            this.aDY();
            this.aUF.c(0.0F, 0.0F, this.ayg(), this.ayf(), this.getGraphicModeSettings().jg());
            this.a(this.bIW, var1 ? this.bSb : this.bSa, var2);
            this.aDZ();
         }
      }
   }

   private boolean aYo() {
      asw var1 = asw.getCurrentLocation();
      if (var1 == null) {
         return false;
      } else {
         UP var2 = db.minecraft.UP();
         if (var2 == null) {
            return false;
         } else {
            Vg var3 = var2.YD();
            if (var3.isEmpty()) {
               return false;
            } else {
               Ve var4 = var3.kC();
               if (var4 == null) {
                  return false;
               } else if (var1 != asw.THE_GARDEN || !var4.aai() && !var4.aaf()) {
                  if (var1.isInCrystalHollows()) {
                     String var5 = asp.ad(var3);
                     return var5 != null && var5.contains("DRILL") ? true : var4.aah();
                  } else {
                     return false;
                  }
               } else {
                  return true;
               }
            }
         }
      }
   }

   public void aYp() {
      this.bSc = !this.bSc;
   }

   @Override
   public Ys getParentMod() {
      return db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
   }

   @Override
   public void setDisabled() {
      db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().mouseLock.setFalse();
   }

   @Override
   public String aDP() {
      return LC.b("Mouse Lock");
   }
}
