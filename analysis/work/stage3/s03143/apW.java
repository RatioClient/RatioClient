package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.joml.Math;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class apW extends aiP {
   private static final Map<String, Vector3ic> bMW = new HashMap<>();
   private static final Map<String, Vector3ic> bMX = new HashMap<>();
   private static final aCN bMY = new aCN(-16711936);
   private static final aCN bMZ = new aCN(1426128640);
   private apW.a bNa = null;
   private String bNb = null;
   @aiG
   private final ajZ.a bNc = new ajZ.a()
      .aHW()
      .hq("You completed your rescue quest! Visit the Town Board to claim the rewards.")
      .a((var1, var2) -> this.bNb = null);

   @aiG
   private void e(fT var1) {
      UP var2 = db.minecraft.UP();
      if (db.minecraft.US() != null && db.minecraft.US().afN() && var2.Zb() instanceof UZ) {
         UZ var3 = (UZ)var2.Zb();
         if (var3.ZQ() != null && WY.getTextWithoutFormattingCodes(var3.ZQ()).equals("Rescue")) {
            Vg var4 = var3.cJ(22);
            if (!var4.isEmpty() && var4.aaG()) {
               List var5 = var4.dB(false);
               if (!var5.isEmpty() && WY.getTextWithoutFormattingCodes((String)var5.get(var5.size() - 1)).equals("In progress")) {
                  String var6 = WY.getTextWithoutFormattingCodes(var4.getDisplayName()).trim();
                  if (!var6.isEmpty()) {
                     this.bNb = String.valueOf(var6.charAt(0));
                     double var7 = Math.abs(var2.lO() + 580.0) + Math.abs(var2.lP() - 100.0) + Math.abs(var2.lQ() + 687.0);
                     this.bNa = var7 > 100.0 ? apW.a.MAGE : apW.a.BARBARIAN;
                  }
               }
            }
         }
      }
   }

   @aiG
   private void f(fo var1) {
      if (var1.lb()) {
         this.bNb = null;
         this.bNa = null;
      }
   }

   @aiG
   private void c(fY var1) {
      if (this.bNb != null && this.bNa != null) {
         ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         if (!var2.showHostageWaypoints.isFalse()) {
            Vector3ic var3;
            if (this.bNa == apW.a.BARBARIAN) {
               var3 = bMW.get(this.bNb);
            } else {
               var3 = bMX.get(this.bNb);
            }

            float var4 = db.minecraft.UR().ake();
            if (var3 != null) {
               net.badlion.clientcommon.util.ci.a(var3.x(), var3.y(), var3.z(), 1.0, 2.0, 1.0, bMY, false, false, var4);
               net.badlion.clientcommon.util.ci.a(var3.x(), var3.y(), var3.z(), 1.0, 2.0, 1.0, bMZ, true, false, var4);
               net.badlion.clientcommon.util.ci.a(var3.x() + 0.5, var3.y() + 2.5, var3.z() + 0.5, "Hostage", false, true, false, var4);
            }
         }
      }
   }

   static {
      bMW.put("Ⓐ", new Vector3i(16, 148, -929));
      bMW.put("Ⓑ", new Vector3i(-37, 122, -1020));
      bMW.put("Ⓒ", new Vector3i(-30, 137, -888));
      bMW.put("Ⓓ", new Vector3i(-6, 156, -881));
      bMX.put("Ⓐ", new Vector3i(-664, 124, -981));
      bMX.put("Ⓑ", new Vector3i(-635, 160, -1056));
      bMX.put("Ⓒ", new Vector3i(-726, 123, -997));
      bMX.put("Ⓓ", new Vector3i(-685, 124, -1049));
   }

   static enum a {
      BARBARIAN,
      MAGE;
   }
}
