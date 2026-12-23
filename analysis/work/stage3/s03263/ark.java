package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.joml.Vector2i;

public class ark extends aiP {
   private static final int bSt = 94;
   private static final aCN bro = new aCN(-65536);
   private static final aCN bSu = new aCN(1442775040);
   private static final aCN bSv = new aCN(587137024);
   private static final Map<Integer, Vector2i> bSw = new arl();
   private final transient List<Integer> bSx = new ArrayList<>();
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);
   private transient boolean bSy;

   public ark() {
      super(aiO.FARMING_OTHER);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new alo(new Zh(LC.b("Highlight Garden Plots With Pests"), this.enabled), this.aDV(), var1)
         .b(new Zp(LC.b("Warp To Plot With Pests Keybind"), aiP.getSkyblockAddons().warpInfectedGardenPlotKeybind));
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled() && this.enabled.getValue() && this.bSy;
   }

   @aiK(
      aDT = 10,
      aDR = true
   )
   private void aZc() {
      if (!this.enabled.isFalse() && super.isEnabled()) {
         UP var1 = db.minecraft.UP();
         if (var1 == null) {
            this.bSy = false;
         } else {
            for (int var2 = 0; var2 < 9; var2++) {
               Vg var3 = var1.YF().cJ(var2);
               String var4 = asA.ad(var3);
               if (var4 != null && (var4.endsWith("_VACUUM") || var4.contains("_VACUUM_"))) {
                  this.bSy = true;
                  return;
               }
            }

            this.bSy = false;
         }
      }
   }

   @aiK(
      aDT = 10
   )
   private void update() {
      String var1 = ais.bhA.iA("Pests").flatMap(var0 -> var0.iF("Plots")).orElse("");
      String[] var2 = var1.split(", ");
      this.bSx.clear();

      for (String var6 : var2) {
         net.badlion.clientcommon.util.bv.mB(var6).ifPresent(this.bSx::add);
      }
   }

   @aiG
   private void d(fY var1) {
      UP var2 = db.minecraft.UP();
      if (var2 != null) {
         for (int var4 : this.bSx) {
            Vector2i var5 = bSw.get(var4);
            if (var5 != null) {
               aCN var6 = bSu;
               if (var2.lO() > var5.x() && var2.lO() < var5.x() + 94 && var2.lQ() > var5.y() && var2.lQ() < var5.y() + 94) {
                  var6 = bSv;
               }

               net.badlion.clientcommon.util.ci.a(var5.x(), 67.0, var5.y(), 94.0, 10.0, 94.0, var6, true, 3.0F, true, var1.lY());
               net.badlion.clientcommon.util.ci.a(var5.x(), 67.0, var5.y(), 94.0, 10.0, 94.0, bro, false, 3.0F, false, var1.lY());
            }
         }
      }
   }

   public void aZd() {
      if (this.isEnabled()) {
         if (this.bSx.isEmpty()) {
            db.minecraft.UP().f(net.badlion.clientcommon.util.ab.mr(LC.b("{0}You don't have any active pests in your garden!", WY.RED)));
         } else {
            db.minecraft.UP().dP("/plottp " + this.bSx.get(0));
         }
      }
   }
}
