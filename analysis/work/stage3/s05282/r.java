package net.badlion.clientcommon.mods.misc.skyblockaddons.mods.dwarven;
import mc.*;

import java.util.Set;
import net.badlion.a.LC;
import net.badlion.a.UP;
import net.badlion.a.WY;
import net.badlion.a.ais;
import net.badlion.a.ait;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.a.fC;
import net.badlion.clientcommon.event.Event;
import net.badlion.clientcommon.util.bi;
import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector3d;
import org.joml.Vector3i;

public class r extends ait {
   private final transient MutableInt[] bHL = new MutableInt[3];
   private transient ais bGf;

   public r() {
      super("MetalDetectorDisplay", "", true);
      this.setShowInModslist(false);
      this.h(new net.badlion.a.b(net.badlion.a.l.MIDDLE_LEFT, 0.6594F, 0.375F, 265.0F, 84.0F, 1920, 1080));

      for (int var1 = 0; var1 < this.bHL.length; var1++) {
         this.bHL[var1] = new MutableInt(-1);
      }
   }

   @Override
   public void init() {
      this.setDynamicallyEnabled();
      super.init();
   }

   @Override
   public boolean isEnabled() {
      if (this.bGf == null) {
         this.bGf = this.getActiveModProfile().getSkyblockAddons();
      }

      if (db.getInstance().fD().isOpen() && asw.isOnSkyblock()) {
         return this.bGf.isEnabled() && this.bGf.minesOfDivanMetalDetectorHelper.isTrue();
      } else {
         asw var1 = asw.getCurrentLocation();
         return this.bGf.isEnabled() && var1 == asw.MINES_OF_DIVAN && this.bGf.minesOfDivanMetalDetectorHelper.isTrue();
      }
   }

   @Override
   public String aDP() {
      return LC.b("Metal Detector Helper");
   }

   @Override
   public void setDisabled() {
      ais var1 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons();
      var1.minesOfDivanMetalDetectorHelper.setValue(false);
      var1.minesOfDivanAllToolsAlert.setValue(false);
      super.setDisabled();
   }

   @Override
   public void onEvent(Event var1) {
      if (this.isEnabled()) {
         if (var1 instanceof fC) {
            this.aDY();
            byte var2 = 3;
            int var3 = 0;
            Set var4 = ais.bht.aEd();
            double var5 = ais.bht.aEf();
            String var7 = LC.b("Possible Blocks: {0}", var4.size());
            String var8;
            if (var5 == 0.0) {
               var8 = LC.b("Hold the metal detector");
            } else {
               var8 = LC.b("Pinged Distance: {0}", var5);
            }

            String var9;
            if (var4.isEmpty()) {
               var9 = LC.b("Move to another block");
            } else if (var4.size() != 1) {
               UP var10 = db.minecraft.UP();
               Vector3d var11 = bi.Z(var10.lO(), var10.lP(), var10.lQ());
               if (!ais.bht.aEe().contains(var11) && var4.size() <= 1) {
                  var9 = LC.b("Stand still");
               } else {
                  var9 = LC.b("Move to another block");
               }
            } else {
               var9 = LC.b("Predicted Distance: {0}", this.c((Vector3i)var4.iterator().next()));
            }

            this.a(this.bHL[var3++], 15.0F, var2, var7, var4.size() == 1 ? WY.GREEN.getModColor() : WY.RED.getModColor());
            this.a(this.bHL[var3++], 15.0F, var2 + 13, var8, var5 != 0.0 ? WY.GREEN.getModColor() : WY.RED.getModColor());
            this.a(this.bHL[var3], 15.0F, var2 + 26, var9, var4.size() == 1 ? WY.GREEN.getModColor() : WY.RED.getModColor());
            this.aDZ();
         }
      }
   }

   private String c(Vector3i var1) {
      UP var2 = db.minecraft.UP();
      double var3 = var2.lO() - var1.x;
      double var5 = var2.lP() - var1.y;
      double var7 = var2.lQ() - var1.z;
      double var9 = Math.sqrt(var3 * var3 + var5 * var5 + var7 * var7);
      StringBuilder var11 = new StringBuilder();
      int var12 = (int)var9;
      int var13 = (int)((var9 - var12) * 10.0);
      var11.append(var12);
      if (var13 != 0) {
         var11.append(".").append(var13);
      }

      var11.append("m");
      return var11.toString();
   }
}
