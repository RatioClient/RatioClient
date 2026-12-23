package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector3i;
import org.joml.Vector3ic;

public class aom extends aiP {
   private static final Vector3ic[] bDW = new Vector3ic[]{
      new Vector3i(150, 73, 95),
      new Vector3i(193, 87, 119),
      new Vector3i(235, 104, 147),
      new Vector3i(293, 90, 134),
      new Vector3i(262, 93, 94),
      new Vector3i(240, 123, 118)
   };
   private final transient List<Vector3ic> bDX = new ArrayList<>();
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new Zh(LC.b("Effigy waypoints"), this.enabled);
   }

   @aiK(
      aDT = 20
   )
   private void update() {
      this.bDX.clear();

      for (asr.a var2 : asr.aSy()) {
         if (var2.baO().startsWith("Effigies: ")) {
            String[] var3 = var2.baM().split(": ");
            if (var3.length != 2) {
               return;
            }

            String var4 = var3[1].replaceAll("[^§a-zA-Z1-9]", "");
            String[] var5 = var4.split("§");
            int var6 = 0;

            for (String var10 : var5) {
               if (!var10.isEmpty() && var10.charAt(0) != 'r') {
                  if (var10.charAt(0) == '7') {
                     this.bDX.add(bDW[var6]);
                  }

                  if (++var6 >= bDW.length) {
                     break;
                  }
               }
            }
         }
      }
   }

   @aiG
   private void d(fY var1) {
      for (Vector3ic var3 : this.bDX) {
         net.badlion.clientcommon.util.ci.a(var3.x(), var3.y(), var3.z(), 1.0, 7.0, 1.0, WY.RED.getModColor(), false, 3.0F, false, var1.lY());
      }
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.getValue();
   }
}
