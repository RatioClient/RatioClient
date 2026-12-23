package net.badlion.a;
import mc.*;

import net.badlion.clientcommon.emotes.emotes.Emote;
import net.badlion.clientcommon.event.Event;

public class atl extends Ys {
   private static final int bYR = 171;
   private static long bYS;
   private transient boolean bYT = false;
   private transient Xv.a alF = null;

   public atl() {
      super("afk", "", true);
      this.setShowInModslist(false);
   }

   @Override
   public void init() {
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.MOUSE_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.KEY_PRESS);
      super.init();
   }

   @Override
   public void onEvent(Event var1) {
      dE var2 = db.getInstance().fu();
      if (!var2.ic().isFalse() && db.getInstance().getWrapper().getPermissions().contains("premiumplus")) {
         double var3 = var2.ie().doubleValue() * 60.0 * 1000.0;
         if (var1 instanceof fT && this.gameInstance.kA() != null && System.currentTimeMillis() - bYS >= var3 && !this.bYT) {
            this.bYT = true;
            UP var5 = db.minecraft.UP();
            if (var5 == null) {
               return;
            }

            Emote var6 = bci();
            if (var6 == null) {
               return;
            }

            var5.a(var6, null);
            ej.d(171, false);
         }

         boolean var8 = db.jG.k(this.alF);
         if (var1 instanceof fr
            || var1 instanceof net.badlion.a.fp
            || var8
            || db.minecraft.getGameSettings().agR().ahW()
            || db.minecraft.getGameSettings().agH().ahW()) {
            if (var1 instanceof net.badlion.a.fp) {
               net.badlion.a.fp var9 = (net.badlion.a.fp)var1;
               Xv.a var7 = db.jG.dL(var9.kO());
               if (var9.isPressed() && this.alF == null) {
                  this.alF = var7;
               } else if (!var9.isPressed() && this.alF != null && this.alF == var7 || !var8) {
                  this.alF = null;
               }
            }

            bYS = System.currentTimeMillis();
            if (this.bYT && this.bck()) {
               this.bYT = false;
               UP var10 = db.minecraft.UP();
               if (var10 == null) {
                  return;
               }

               var10.YZ();
            }
         }
      } else {
         bYS = System.currentTimeMillis();
      }
   }

   private static Emote bci() {
      return db.getInstance().fk().Z(171);
   }

   public boolean bcj() {
      return this.bYT;
   }

   private boolean bck() {
      WC var1 = db.minecraft.getGameSettings();
      return var1.agG().ahW()
         || var1.agI().ahW()
         || var1.agH().ahW()
         || var1.agJ().ahW()
         || var1.agK().ahW()
         || var1.agL().ahW()
         || var1.agM().ahW()
         || var1.agR().ahW()
         || var1.agP().ahW();
   }
}
