package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Map;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class abk extends Ys {
   @aBP
   private Xv.a openMenuKeybind = Xv.a.KEY_SEMICOLON;
   @aBP
   private Xv.a secondaryIngameKeybind = Xv.a.KEY_UNKNOWN;
   @aBP
   private boolean migratedKeys = false;
   @aBP
   private gm openKeybind = new gm(Xv.a.KEY_SEMICOLON, false, false, false);
   @aBP
   private gm secondaryKeybind = new gm(Xv.a.KEY_UNKNOWN, false, false, false);
   @aBP
   private MutableBoolean allowShiftRightClick = new MutableBoolean(false);
   @aBP
   private MutableBoolean enableChatCommand = new MutableBoolean(true);

   public abk() {
      super(LC.cW("Name History"), LC.cW("Check the name history of a player."), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(57, 80);
   }

   @Override
   public void registerKeybinds(Yr var1) {
      if (!this.migratedKeys) {
         this.openKeybind.b(this.openMenuKeybind);
         this.secondaryKeybind.b(this.secondaryIngameKeybind);
         this.migratedKeys = true;
      }

      this.openKeybind.c(Xv.a.KEY_SEMICOLON);
      super.registerKeybinds(var1);
      var1.a(new gn(LC.b("Name History"), LC.b("Open Menu"), this.openKeybind, new abl(this)));
      var1.a(new gn(LC.b("Name History"), LC.b("Secondary Key (HOLD)"), this.secondaryKeybind, null));
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      var3.a(YJ.GENERAL)
         .a(
            new Zp(LC.b("Open Menu"), this.openKeybind),
            new Zp(LC.b("Secondary Key (HOLD)"), this.secondaryKeybind),
            new Zh(LC.b("Hold hotkey + right click on player shows history"), this.allowShiftRightClick),
            new Zh(LC.b("Enable /namehistory chat command"), this.enableChatCommand)
         );
      return var3.r(this);
   }

   @Override
   public void init() {
      super.init();
      db.minecraft.Vl().a(new aeX(this));
      this.registerEvent(net.badlion.clientcommon.event.a.CLICK_MOUSE);
   }

   @Override
   public void reset() {
      this.openKeybind.reset();
      this.secondaryKeybind.reset();
      this.allowShiftRightClick.setValue(false);
      this.enableChatCommand.setValue(false);
      super.reset();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof eS && this.allowShiftRightClick.booleanValue() && ((eS)var1).kI() == 1 && !db.getInstance().fD().isOpen()) {
            Xw var2 = db.minecraft.UU();
            if (var2 != null) {
               UI var3 = var2.ajV();
               if (var3 != null && var3.Wz() && !var3.lb()) {
                  boolean var4 = db.minecraft.isKeyDown(db.jG.j(this.secondaryKeybind.mh()));
                  if (var4 && this.secondaryKeybind.matches()) {
                     String var5 = var3.WI().toString().replace("-", "");
                     db.jp.l(new abm(this, var5));
                  }
               }
            }
         }
      }
   }

   private void aqQ() {
      if (!db.getInstance().fD().isOpen()) {
         yM var1 = db.getInstance().fI().f(new nB(null));
         if (var1 != null) {
            var1.focus();
         }
      }
   }

   public void a(ArrayList<aeW> var1, String var2) {
      db.minecraft.q(new abn(this, var2, var1));
   }

   public MutableBoolean aqR() {
      return this.enableChatCommand;
   }
}
