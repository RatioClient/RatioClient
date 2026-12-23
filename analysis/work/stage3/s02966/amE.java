package net.badlion.a;
import mc.*;

import java.util.List;

public class amE {
   private String byg = "";

   public boolean isEnabled() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled() && var1.easyVisitorBzGrabEnabled.isTrue() && asw.isOnSkyblock();
   }

   public void ai(List<String> var1) {
      for (String var3 : var1) {
         if (WY.getTextWithoutFormattingCodes(var3).trim().equals("Click to give!")) {
            return;
         }
      }

      Object var4 = this.aNB();
      if (var4 != null) {
         var1.add(WY.RED + WY.BOLD.toString() + LC.b("Click to run: "));
         var1.add(WY.YELLOW + var4);
      }
   }

   public void b(fk var1) {
      Vg var2 = var1.kS().la();
      if (!var2.isEmpty() && var2.aaG() && WY.getTextWithoutFormattingCodes(var2.getDisplayName()).trim().startsWith("Accept Offer")) {
         for (String var5 : var2.dB(false)) {
            if (WY.getTextWithoutFormattingCodes(var5).trim().equals("Click to give!")) {
               return;
            }
         }

         String var6 = this.aNB();
         if (var6 != null) {
            var1.setCancelled(true);
            db.minecraft.UP().dP(var6);
            this.aNC();
         }
      }
   }

   public void KO() {
      if (db.minecraft.US() != null) {
         amF.a var1 = ais.bic.aNF();
         if (var1 != null && !var1.aNI().isEmpty()) {
            Wq var2 = db.minecraft.US().afQ();
            if (var2 != null) {
               Xl[] var3 = var2.afH();
               boolean var4 = var3[1].ajo().equals("^^^^^^^^^^^^^^^") && var3[2].ajo().equals("Enter amount") && var3[3].ajo().equals("to order");
               if (var4) {
                  String var5 = asA.bbb().orElse(null);
                  if (var5 != null) {
                     for (amJ var7 : var1.aNI()) {
                        if (var5.startsWith(var7.getName()) && var7.aNT() != 0) {
                           ais.bia.aVX().K(this.byg + " wants " + var7.getCount() + "\n" + var7.getName(), String.valueOf(var7.getCount()));
                        }
                     }
                  }
               }
            }
         }
      }
   }

   private String aNB() {
      amF.a var1 = ais.bic.aNF();
      if (var1 != null) {
         for (amJ var3 : var1.aNI()) {
            if (var3.aNS() && var3.aNT() != 0) {
               return "/bz " + var3.getName();
            }
         }
      }

      return null;
   }

   private void aNC() {
      UZ var1 = (UZ)db.minecraft.UP().Zb();
      this.byg = var1.ZQ();
   }
}
