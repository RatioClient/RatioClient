package net.badlion.a;
import mc.*;

import com.google.gson.JsonObject;
import net.badlion.clientcommon.emotes.emotes.Emote;

public class t implements aFZ {
   @Override
   public void r(String var1) {
      if (db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().isEnabled()) {
         ave var2 = ave.A();
         bew var3 = var2.h;
         net.badlion.a.ek var4 = db.getInstance().fk();
         if (var3 != null) {
            if (var1 == null || var1.isEmpty()) {
               var3.controller.cn = null;
            } else if (var4.oT.contains(var1)) {
               int var5 = db.getInstance().fk().ac(var1);
               Emote var6 = db.getInstance().fk().Z(var5);
               if (var6 != null) {
                  boolean var7 = db.getInstance().getWrapper().getActiveModProfile().getEmoteSettings().W(var6.id);
                  if (var7) {
                     var6.setInfinite();
                  } else {
                     var6.resetLoops();
                  }

                  var3.controller.a(var3, var6, null);
                  ej.d(var5, var7);
                  if (db.getInstance().fC().isRecording()) {
                     JsonObject var8 = new JsonObject();
                     var8.addProperty("infinite", var7);
                     db.getInstance().fC().ayk().a(new net.badlion.clientcommon.type.cosmetics.response.g(var3.aK(), aNH.EMOTE, var5).r(var8));
                  }
               }
            }
         }
      }
   }
}
