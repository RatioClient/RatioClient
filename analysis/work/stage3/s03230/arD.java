package net.badlion.a;
import mc.*;

import java.util.Optional;

public class arD extends Ys {
   private transient UI bTT = null;
   private transient boolean bTU = false;

   public arD() {
      super("TotemOfCorruptionTimer", "", false);
      this.setShowInModslist(false);
   }

   public void aZq() {
      ais var1 = this.getSkyblockAddons();
      if (asw.isOnSkyblock() && !var1.corruptionTotemTimerEnabled.isFalse()) {
         Us var2 = db.minecraft;
         UP var3 = var2.UP();
         Yc var4 = var2.kA();
         if (var3 != null && var4 != null) {
            if (this.r(var3)) {
               Optional var5 = this.a(var3, var4);
               if (var5.isPresent()) {
                  UI var6 = (UI)var5.get();
                  String var7 = WY.getTextWithoutFormattingCodes(var6.WN());
                  int var8 = asA.kf(var7.replace("Remaining: ", ""));
                  if (var8 <= var1.totemTimeLeftForAlert.intValue()) {
                     if (!this.bTU) {
                        ais.bha.a(net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u.a.TOTEM_OF_CORRUPTION_EXPIRING, System.currentTimeMillis());
                        this.bTU = true;
                     }
                  } else {
                     this.bTU = false;
                  }
               } else {
                  this.bTU = false;
               }
            }
         }
      }
   }

   private boolean r(UP var1) {
      return var1.YF().getContents().stream().map(ais.bhx::K).anyMatch(var0 -> var0 != null && var0.equalsIgnoreCase("TOTEM_OF_CORRUPTION"));
   }

   private Optional<UI> a(UP var1, Yc var2) {
      if (this.bTT == null || this.bTT.isDead() || var2.ea(this.bTT.Wy()) == null || this.bTT.WN() == null) {
         UI var3 = null;

         for (UI var5 : var2.getEntities()) {
            if (var5.WL() && var5.WM() && !(var1.f(var5) > 100.0)) {
               String var6 = WY.getTextWithoutFormattingCodes(var5.WN());
               if (var6.startsWith("Totem of Corruption")) {
                  double var7 = var5.lO() - 0.5;
                  double var9 = var5.lP();
                  double var11 = var5.lQ() - 0.5;
                  double var13 = 4.0;
                  double var15 = 1.0;

                  for (UI var18 : var2.e(var7, var9, var11, var7 + var13, var9 + var15, var11 + var13)) {
                     if (var18.WL() && var18.WM() && !var18.equals(var5)) {
                        String var19 = WY.getTextWithoutFormattingCodes(var18.WN());
                        String var20 = "Remaining: ";
                        if (var19.startsWith(var20)) {
                           var3 = var18;
                        }
                     }
                  }
               }
            }
         }

         this.bTT = var3;
      }

      return Optional.ofNullable(this.bTT);
   }

   private ais getSkyblockAddons() {
      return db.getInstance().getActiveModProfile().getSkyblockAddons();
   }

   @Override
   public Ys getParentMod() {
      return this.getSkyblockAddons();
   }
}
