package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import net.badlion.a.LC;
import net.badlion.a.MT;
import net.badlion.a.UI;
import net.badlion.a.UO;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.XX;
import net.badlion.a.Yc;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.cB;
import net.badlion.clientcommon.util.cx;
import org.apache.commons.lang3.mutable.MutableInt;

public class aC extends ait {
   private final transient MutableInt[] bHL = new MutableInt[5];
   private final transient cx bLI = new aD(this);
   private transient int adj = 0;
   private transient UI bLJ = null;
   private transient UI bLK = null;
   private transient String bLL = null;
   private transient boolean bLM = false;
   private transient boolean bLN = false;
   private transient net.badlion.clientcommon.mods.misc.skyblockaddons.manager.I.c bLO = null;
   private transient boolean bLP = false;
   private transient int bGG;
   private transient int bGH;
   private transient int bGI = 0;
   private transient int bLQ;

   public aC() {
      super("VoidgloomInfo", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_RIGHT, 0.23125F, 0.33333334F, 220.0F, 154.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bHL.length; var1++) {
         this.bHL[var1] = new MutableInt(-1);
      }
   }

   @Override
   public void init() {
      super.init();
      this.setDynamicallyEnabled();
      this.registerEvent(net.badlion.clientcommon.event.a.TICK_EVENT);
   }

   @Override
   public void onEvent(Event var1) {
      if (var1 instanceof fC) {
         ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (var2.isEnabled() && var2.showVoidgloomInfo.isTrue()) {
            this.aDY();
            byte var3 = 3;
            double var4 = 0.0;

            for (String var7 : this.aSy()) {
               this.a(this.bHL[this.bGI++], 0.0F, var3, var7, var2.fancyFont.booleanValue(), cB.bIq);
               double var8 = this.iJ(var7);
               if (var8 > var4) {
                  var4 = var8;
               }

               var3 += 11;
            }

            int var24 = (int)(var4 * 2.0) + 10;
            int var25 = var3 * 2 + 10;
            this.aDZ();
            if (this.bGG == 0 && this.bGH == 0) {
               this.bGG = var24;
               this.bGH = var25;
               this.bLI.update("init");
            } else if (var24 != this.bGG || var25 != this.bGH) {
               this.bGG = var24;
               this.bGH = var25;
               this.bLI.update(null);
            }

            this.bGI = 0;
         }
      }

      if (var1 instanceof fT) {
         ais var21 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (var21.isEnabled() && var21.showVoidgloomInfo.isTrue()) {
            Yc var22 = db.minecraft.kA();
            UP var23 = db.minecraft.UP();
            if (var22 != null && var23 != null) {
               if (this.adj == 0) {
                  double var5 = 100.0;
                  boolean var26 = false;

                  for (UI var9 : var22.getEntities()) {
                     double var10 = var9.f(var23);
                     if (var9.Xk() && var10 < var5) {
                        double var12 = var9.lO();
                        double var14 = var9.lP();
                        double var16 = var9.lQ();

                        for (UI var20 : var22.e(var12 - 0.5, var14 + 2.5, var16 - 0.5, var12 + 0.5, var14 + 3.5, var16 + 0.5)) {
                           if (var20.WL() && var20.WM() && var20.WN().contains("Voidgloom Seraph")) {
                              this.bLJ = var20;
                              this.bLK = var9;
                              var5 = var10;
                              var26 = true;
                              this.bLQ = 0;
                              break;
                           }
                        }
                     }
                  }

                  if (!var26) {
                     this.bLQ++;
                     if (this.bLQ > 5) {
                        this.bLJ = null;
                        this.bLK = null;
                     }
                  }

                  if (this.bLJ != null) {
                     this.bLL = this.bLJ.WN();
                     this.bLN = false;
                     if (this.bLJ instanceof UO) {
                        XX var28 = ((UO)this.bLK).Yl();
                        if (var28 != null && var28.alW().aax()) {
                           this.bLN = true;
                        }
                     }
                  } else {
                     this.bLL = null;
                     this.bLN = false;
                  }
               }

               this.bLM = ais.bho.gF("SOUL_CRY") != 0L;
               this.bLO = ais.bhF.I(var23.lO(), var23.lP(), var23.lQ());
               this.bLP = ais.bhF.aGN();
               this.adj = (this.adj + 1) % 10;
            } else {
               this.adj = 0;
            }
         } else {
            this.adj = 0;
         }
      }

      super.onEvent(var1);
   }

   public List<String> aSy() {
      ArrayList var1 = new ArrayList();
      var1.add(this.bLL == null ? WY.RED + LC.b("No boss nearby") : this.bLL);
      var1.add(WY.DARK_RED + LC.b("Use Ferocity: {0}", this.bLM ? WY.GOLD + LC.b("YES") : WY.RED + LC.b("NO")));
      var1.add(WY.GREEN + LC.b("Holding Beacon: {0}", this.bLN ? WY.GOLD + LC.b("YES") : WY.RED + LC.b("NO")));
      var1.add(
         WY.GREEN
            + LC.b(
               "Beacon Placed: {0}",
               this.bLO != null ? WY.GOLD.toString() + this.bLO.aHa().x + " " + this.bLO.aHa().y + " " + this.bLO.aHa().z : WY.RED + LC.b("NO")
            )
      );
      var1.add(WY.GREEN + LC.b("Skulls Nearby: {0}", this.bLP ? WY.GOLD + LC.b("YES") : WY.RED + LC.b("NO")));
      return var1;
   }

   public double iJ(String var1) {
      if (db.getInstance().getActiveModProfile().getSkyblockAddons().fancyFont.booleanValue()) {
         float var2 = this.getGraphicModeSettings().js().getValue() * 11.0F;
         return (int)db.customFontManager.a(MT.OPEN_SANS_SEMIBOLD, var2, var1);
      } else {
         return db.minecraft.UO().cq(var1);
      }
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      return var1.isEnabled()
         && var1.showVoidgloomInfo.isTrue()
         && asw.isOnSkyblock()
         && asw.getCurrentLocation() != null
         && asw.getCurrentLocation().isInEnd();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.showVoidgloomInfo.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Voidgloom Info");
   }
}
