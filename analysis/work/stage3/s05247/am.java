package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import java.util.regex.Matcher;
import java.util.regex.Pattern;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.Vi;
import net.badlion.a.WJ;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asA;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.a.fT;
import net.badlion.clientcommon.event.Event;
import org.apache.commons.lang3.mutable.MutableInt;

public class am extends ait {
   private static final WJ bKp = db.jd.n("skyblockaddons", "icons/soulflow.png");
   private static final Pattern bKq = Pattern.compile("Internalized: ([0-9,]+)⸎ Soulflow");
   private final transient MutableInt bKr = new MutableInt(-1);
   private final transient MutableInt bKs = new MutableInt(-1);
   private transient int adj = 0;
   private transient int bKt = 0;
   private transient boolean bKu = false;

   public am() {
      super("SoulflowShowcase", LC.cW("Soulflow Showcase"), true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_RIGHT, 0.23125F, 0.7905605F, 146.0F, 62.0F, 1920, 1080));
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
         ais var2 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
         if (var2.isEnabled() && var2.enableSoulflowShowcase.isTrue()) {
            UP var3 = db.minecraft.UP();
            if (var3 != null) {
               this.aDY();
               String var4 = Integer.toString(this.bKt);
               String var5 = this.bKu ? WY.GREEN + LC.b("Enabled") : WY.RED + LC.b("Disabled");
               db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
               db.iW.adZ();
               db.jl.a(bKp);
               db.iY.b(0, 0, 0.0F, 0.0F, 32, 32, 32.0F, 32.0F);
               int var6 = this.getHeight() / 2;
               this.a(20, 0, var6, var2.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bKr, var4, 1.0F)});
               this.a(
                  0, 19, var6 / 2, var2.fancyFont.isTrue(), new net.badlion.clientcommon.util.cq[]{new net.badlion.clientcommon.util.cq(this.bKs, var5, 1.0F)}
               );
               this.aDZ();
            }
         }
      }

      if (var1 instanceof fT) {
         if (this.adj == 0) {
            ais var16 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
            if (var16.isEnabled() && var16.enableSoulflowShowcase.isTrue()) {
               int var17 = 0;
               boolean var18 = false;
               UP var19 = db.minecraft.UP();
               if (var19 != null) {
                  Vi var20 = var19.YF();

                  for (Vg var8 : var20.getContents()) {
                     if (!var8.isEmpty() && var8.kC().aad() && var8.aaM()) {
                        VN var9 = var8.aaN();
                        if (var9 != null) {
                           boolean var10 = false;
                           String var11 = asA.ad(var8);
                           if (var11 != null
                              && !var11.isEmpty()
                              && (var11.equals("SOULFLOW_PILE") || var11.equals("SOULFLOW_BATTERY") || var11.equals("SOULFLOW_SUPERCELL"))) {
                              var10 = true;
                           }

                           if (var10) {
                              for (String var13 : var8.dB(false)) {
                                 String var14 = WY.getTextWithoutFormattingCodes(var13);
                                 if (var14.startsWith("Internalized: ")) {
                                    Matcher var15 = bKq.matcher(var14);
                                    if (var15.matches()) {
                                       var17 += Integer.parseInt(var15.group(1).replace(",", ""));
                                    }
                                 }

                                 if (var14.startsWith("Enabled: ")) {
                                    var18 = var14.endsWith("On");
                                 }
                              }
                           }
                        }
                     }
                  }
               }

               this.bKt = var17;
               this.bKu = var18;
            } else {
               this.bKt = 0;
               this.bKu = false;
            }
         }

         this.adj = (this.adj + 1) % 10;
      }

      super.onEvent(var1);
   }

   @Override
   public boolean isEnabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      return asw.isOnSkyblock() && var1.isEnabled() && var1.enableSoulflowShowcase.isTrue();
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.enableSoulflowShowcase.setValue(false);
      super.setDisabled();
   }

   @Override
   public String aDP() {
      return LC.b("Soulflow Showcase");
   }
}
