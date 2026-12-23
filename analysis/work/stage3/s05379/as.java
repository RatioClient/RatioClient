package net.badlion.clientcommon.mods.render;
import mc.*;

import java.util.List;
import java.util.Map;
import net.badlion.a.IR;
import net.badlion.a.LC;
import net.badlion.a.YJ;
import net.badlion.a.YO;
import net.badlion.a.Ys;
import net.badlion.a.Ze;
import net.badlion.a.aBP;
import net.badlion.a.zu;

public class as extends Ys {
   @aBP
   private String currentMCFont = "Default";

   public as() {
      super(LC.cW("Custom Fonts"), LC.cW("Choose alternative fonts for MC"), false);
      this.iconDimension = new net.badlion.clientcommon.util.aU(73, 80);
   }

   @Override
   public void init() {
      if (this.isEnabled()) {
         List var1 = net.badlion.a.db.customFontManager.Lu().get(this.currentMCFont);
         if (var1 != null) {
            net.badlion.a.db.customFontManager.s(var1);
         }
      } else {
         net.badlion.a.db.customFontManager.s(null);
      }

      super.init();
   }

   @Override
   public void reset() {
      this.currentMCFont = "Default";
      net.badlion.a.db.customFontManager.s(null);
      super.reset();
   }

   @Override
   public Map<String, Map<zu<?>, String>> getSettings(IR var1, float var2) {
      YO var3 = new YO(this, var2);
      String[] var4 = net.badlion.a.db.customFontManager.Lu().keySet().toArray(new String[0]);
      var3.a(YJ.GENERAL).a(new Ze<>(LC.b("MC Font"), this.currentMCFont, var4, new at(this)));
      return var3.r(this);
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      if (var1) {
         List var2 = net.badlion.a.db.customFontManager.Lu().get(this.currentMCFont);
         if (var2 != null) {
            net.badlion.a.db.customFontManager.s(var2);
         }
      } else {
         net.badlion.a.db.customFontManager.s(null);
      }
   }

   @Override
   public void setForceDisabled(boolean var1) {
      super.setForceDisabled(var1);
      if (var1) {
         net.badlion.a.db.customFontManager.s(null);
      } else {
         List var2 = net.badlion.a.db.customFontManager.Lu().get(this.currentMCFont);
         if (var2 != null) {
            net.badlion.a.db.customFontManager.s(var2);
         }
      }
   }

   @Override
   public boolean isForceDisabled() {
      return super.isForceDisabled() || net.badlion.a.db.getInstance().fr().is1_17AndUp();
   }
}
