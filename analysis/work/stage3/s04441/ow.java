package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Locale;
import java.util.Map.Entry;

public class ow extends yM {
   public ow() {
      this.g(oA.class);
      this.aM(true);
      zt var1 = new zt()
         .bT("quickplay-anchor")
         .d(
            new zu[]{
               new Ac(LC.b("Quickplay")).BV(),
               new zt()
                  .bT("quickplay-game-title")
                  .d(new zu[]{new Ae(gP.xr).bT("quickplay-game-title-icon"), new Ah(LC.b("Party Mode Games Configuration")).bT("quickplay-game-title-text")}),
               new zt()
                  .bT("quickplay-game-party-config-buttons")
                  .d(
                     new zu[]{
                        ((AO)new AO(LC.cW("Launch")).bT("quickplay-game-party-buttons")).f(new ox(this)),
                        ((AO)new AO(LC.cW("Toggle All On")).bT("quickplay-game-party-buttons")).f(new oy(this)),
                        ((AO)new AO(LC.cW("Toggle All Off")).bT("quickplay-game-party-buttons")).f(new oz(this))
                     }
                  ),
               new zt().bT("quickplay-game-party-config-options").l(this.ts())
            }
         );
      this.p(var1);
      this.init();
      this.I(db.minecraft.UH(), db.minecraft.UI());
   }

   private void ap(boolean var1) {
      for (afK var3 : db.getInstance().getActiveModProfile().getQuickPlay().axM()) {
         for (afL var5 : var3.axY().values()) {
            var5.ayb().setValue(var1);
         }
      }
   }

   private Collection<zu<?>> ts() {
      ArrayList var1 = new ArrayList();

      for (afK var3 : db.getInstance().getActiveModProfile().getQuickPlay().axM()) {
         if (!var3.getName().equalsIgnoreCase(LC.cW("Main Lobby"))
            && !var3.getName().equalsIgnoreCase(LC.cW("Housing"))
            && !var3.getName().equalsIgnoreCase(LC.cW("Skyblock"))) {
            for (Entry var5 : var3.axY().entrySet()) {
               if (!((afL)var5.getValue()).getName().toLowerCase(Locale.ROOT).contains(LC.cW("go to lobby"))) {
                  var1.add(
                     ((Ab)new Ab().bT("quickplay-game-party-config-options-option"))
                        .d(
                           new zu[]{
                              new Ah(var3.getName() + " - " + (String)var5.getKey()).bT("quickplay-game-party-config-options-option-txt"),
                              new Aw(((afL)var5.getValue()).ayb()).bT("quickplay-game-party-config-options-option-toggle")
                           }
                        )
                  );
               }
            }
         }
      }

      return var1;
   }

   @Override
   public void close(boolean var1) {
      db.getInstance().getModProfileManager().aoe();
      super.close(var1);
   }
}
