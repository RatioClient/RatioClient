package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import net.badlion.a.LC;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fr;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.cb;

public class s extends ait {
   private transient int app = -1;

   public s() {
      this("DungeonMap", 0.0F);
   }

   public s(String var1, float var2) {
      super(var1, "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.TOP_LEFT, 0.0F, var2, 191.0F, 191.0F, 1920, 1080));
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.MOUSE_EVENT);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         if (this.isEnabled()) {
            if (this.box.getHeight() != this.box.getWidth()) {
               this.bfz();
            }

            double var2 = -1.0;
            double var4 = -1.0;
            if (db.minecraft.US() != null && db.minecraft.US().afU()) {
               var2 = (double)db.minecraft.kY() / cb.bCT();
               var4 = db.minecraft.UK() - (double)db.minecraft.kZ() / cb.bCT();
            }

            ais.bhD.a(this.box.getX() / cb.bCT(), this.box.getY() / cb.bCT(), this.box.getWidth() / cb.bCT(), var2, var4, this.aTl());
         }
      } else if (var1 instanceof fr) {
         if (db.minecraft.US() != null && db.minecraft.US().afU()) {
            byte var6 = -1;
            if (db.minecraft.cG(2)) {
               var6 = 2;
            } else if (db.minecraft.cG(1)) {
               var6 = 1;
            } else if (db.minecraft.cG(0)) {
               var6 = 0;
            }

            if (var6 != -1 && this.app == -1) {
               ais.bhD
                  .a(
                     this.box.getX() / cb.bCT(),
                     this.box.getY() / cb.bCT(),
                     this.box.getWidth() / cb.bCT(),
                     (double)db.minecraft.kY() / cb.bCT(),
                     db.minecraft.UK() - (double)db.minecraft.kZ() / cb.bCT(),
                     var6,
                     this.aTl()
                  );
            }

            this.app = var6;
         } else {
            this.app = -1;
         }
      }

      super.onEvent(var1);
   }

   protected int aTl() {
      return 0;
   }

   @Override
   public boolean isEnabled() {
      if (db.minecraft.kA() != null && !db.minecraft.UT().afv().isOpen()) {
         ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         return var1.isEnabled() && var1.aCJ().fx(this.aTl()).renderMap.getValue() && asw.isOnSkyblock() && asw.isInDungeon();
      } else {
         return false;
      }
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.aCJ().fx(this.aTl()).renderMap.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Dungeon Map");
   }

   @Override
   public int ayf() {
      return (int)this.defaultBox.getHeight();
   }

   @Override
   public int ayg() {
      return (int)this.defaultBox.getWidth();
   }
}
