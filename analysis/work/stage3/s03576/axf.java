package net.badlion.a;
import mc.*;

import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class axf extends net.badlion.clientcommon.mods.render.aO<net.badlion.a.axh> {
   @aBP
   private net.badlion.a.axe category = net.badlion.a.axe.ANY;
   @aBP
   private net.badlion.a.axg seedType = net.badlion.a.axg.RANDOM_SEED;
   @aBP
   private final MutableBoolean glitchless = new MutableBoolean(true);
   @aBP
   private final net.badlion.a.axl timer = new net.badlion.a.axl();
   @aBP
   private final net.badlion.a.axi info = new net.badlion.a.axi();
   @aBP
   private final net.badlion.a.axk milestones = new net.badlion.a.axk();
   private transient long clx = -1L;
   private transient long cly = -1L;
   private transient String clz = null;

   public axf() {
      super(LC.cW("Speedrun"), LC.cW("Display information about your current run"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(200, 200);
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      YQ var4 = var3.fg(LC.b("Session"));
      var4.a(new Ze<>(LC.b("Category"), this.category, net.badlion.a.axe.values(), var1x -> this.category = var1x));
      var4.a(new Ze<>(LC.b("Seed Type"), this.seedType, net.badlion.a.axg.values(), var1x -> this.seedType = var1x, net.badlion.a.axg::getName));
      var4.a(new Zh(LC.b("Glitchless"), this.glitchless));
      if (this.isRunning()) {
         var4.a(LC.b("Abort Speedrun"), () -> {
            this.clx = -1L;
            this.bkW();
            this.refreshSettingsPage();
            this.clz = null;
         });
      } else {
         var4.a(LC.b("Start New Speedrun"), () -> {
            if (!db.minecraft.Vt()) {
               db.getInstance().fJ().a(aHH.a.ERROR, LC.b("Speedrun"), LC.b("You can only start a speedrun on singleplayer!"));
            } else {
               this.bkW();
               db.minecraft.k(null);
               this.clx = System.currentTimeMillis();
               this.clz = db.minecraft.kA().anm().toString();
            }
         });
      }

      this.childMods
         .forEach(
            var2x -> {
               alo var3x = new alo(new Zh(LC.b("Enable {0}", var2x.aMm()), var2x.aoC(), var2xx -> {
                  var2x.aoC().setValue(var2xx.getValue());
                  var2x.setEnabled(var2x.isEnabled());
                  this.refreshSettingsPage();
               }), var2x.aoC(), this::refreshSettingsPage);
               if (var2x.aoC().isTrue()) {
                  var2x.a(var3x);
                  var3x.b(
                     new Zj(LC.b("Background"), var2x.getGraphicModeSettings().jg()).eA(true),
                     new Zj(LC.b("Background Border"), var2x.getGraphicModeSettings().jh()).eA(true),
                     new Zh(LC.b("Rounded Corners"), var2x.getGraphicModeSettings().jo())
                  );
               }

               var3.fg(var2x.aMm()).a(var3x);
            }
         );
      return var3.r(this);
   }

   private void bkW() {
      this.timer.blk();
      this.milestones.blj();
      this.cly = -1L;
   }

   @Override
   public void init() {
      this.bkX();
      super.init();
      this.childMods.forEach(var1 -> var1.setEnabled(this.isEnabled()));
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
      this.registerEvent(net.badlion.clientcommon.event.a.WORLD_SWITCH);
   }

   @Override
   public void onEvent(Event var1) {
      super.onEvent(var1);
      if (var1 instanceof fT) {
         Wr var2 = db.minecraft.US();
         if (this.isRunning() && var2 != null && var2.afJ() == Wk.WIN_GAME) {
            this.cly = System.currentTimeMillis() - this.clx;
            this.clx = -1L;
            db.minecraft.UP().f(net.badlion.clientcommon.util.ab.mp("Speedrun completed!").e(WY.GREEN));
            db.minecraft.UP().f(net.badlion.clientcommon.util.ab.mp("RTA: " + this.timer.formatTime(this.timer.bll())).e(WY.GRAY));
            db.minecraft.UP().f(net.badlion.clientcommon.util.ab.mp("IGT: " + this.timer.formatTime(this.timer.blm())).e(WY.GRAY));
         }

         if (this.blc() != -1L && db.minecraft.UP() == null) {
            this.bkW();
         }
      } else if (var1 instanceof fo) {
         fo var4 = (fo)var1;
         String var3 = var4.kA().anm().toString();
         if (this.isRunning() && !var3.equals(this.clz)) {
            this.clx = -1L;
            this.bkW();
            this.clz = null;
         }
      }
   }

   @Override
   public void reset() {
      this.bkX();
      super.reset();
      this.childMods.forEach(var1 -> {
         var1.aoC().setTrue();
         var1.setEnabled(this.isEnabled());
      });
      this.refreshSettingsPage();
      this.clx = -1L;
      this.bkW();
   }

   @Override
   public h createDefaultBox() {
      return null;
   }

   private void bkX() {
      this.clearChildren();
      this.addChild(this.timer);
      this.addChild(this.info);
      this.addChild(this.milestones);
      this.unlock();
   }

   public net.badlion.a.axe bkY() {
      return this.category;
   }

   public net.badlion.a.axg bkZ() {
      return this.seedType;
   }

   public MutableBoolean bla() {
      return this.glitchless;
   }

   public long blb() {
      return this.clx;
   }

   public long blc() {
      return this.cly;
   }

   public boolean isRunning() {
      return this.clx != -1L;
   }

   public net.badlion.a.axl bld() {
      return this.timer;
   }
}
