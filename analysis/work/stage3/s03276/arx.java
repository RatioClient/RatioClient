package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashSet;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.stream.Collectors;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.jetbrains.annotations.Nullable;
import org.joml.Vector3ic;

public class arx extends aiP {
   private static final anB<?> bTJ = anD.ic("glaciteTunnels");
   private static final Map<app, List<Vector3ic>> bTK = new ary();
   private static final aCN brp = new aCN(-16711936);
   private static final aCN bTL = new aCN(1426128640);
   @aBP
   @aiM
   private MutableBoolean enabled = new MutableBoolean(true);
   @aBP
   @aiM
   private amm lineStyle = amm.ARROW_DASHED;
   @Nullable
   private transient app bTM = null;
   @Nullable
   private transient List<int[]> bTN = null;

   public arx() {
      super(aiO.MINING);
   }

   @Override
   public YN<?, ?> B(Runnable var1) {
      return new alo(new Zh(LC.b("Glacite Tunnels Commission Waypoints"), this.enabled, var1x -> var1.run()), this.aDV(), var1)
         .b(this.enabled.isTrue(), new Ze<>(LC.b("Pathfind Display Type"), this.lineStyle, amm.values(), var1x -> this.lineStyle = var1x, amm::getDisplayName));
   }

   @Override
   public boolean isEnabled() {
      return super.isEnabled()
         && this.enabled.getValue()
         && asw.getCurrentLocation() != null
         && asw.getCurrentLocation().isGlaciteMineshaftsArea()
         && asw.getCurrentLocation() != asw.GLACITE_MINESHAFT;
   }

   @aiK(
      aDT = 5
   )
   private void update() {
      this.bTN = null;
      this.bTM = null;
      UP var1 = db.minecraft.UP();
      if (var1 != null) {
         int var2 = (int)Math.floor(var1.lO());
         int var3 = (int)Math.floor(var1.lP());
         int var4 = (int)Math.floor(var1.lQ());
         app var5 = null;
         List var6 = null;
         double var7 = Double.MAX_VALUE;

         for (app var10 : this.aZn()) {
            any var11 = this.a(var10);
            if (!var11.aPV()) {
               double var12 = var11.length();
               if (!(var12 > var7)) {
                  var7 = var12;
                  var5 = var10;
                  var6 = var11.getPath().stream().map(var0 -> new int[]{var0.getX(), var0.getY(), var0.getZ()}).collect(Collectors.toList());
                  var6.add(0, new int[]{var2, var3, var4});
               }
            }
         }

         this.bTM = var5;
         this.bTN = var6;
      }
   }

   private List<app> aZn() {
      return ais.bhA.iA("Commissions").map(var0 -> {
         HashSet var1 = new HashSet();

         for (String var3 : var0.keySet()) {
            if (var3.endsWith("Gemstone Collector") && var0.iF(var3).map(var0x -> !var0x.contains("DONE")).orElse(false)) {
               for (app var5 : bTK.keySet()) {
                  if (var3.toLowerCase(Locale.ROOT).startsWith(var5.getName().toLowerCase(Locale.ROOT))) {
                     var1.add(var5);
                  }
               }
            }
         }

         return new ArrayList<>(var1);
      }).orElse(new ArrayList<>());
   }

   @aiG
   private void c(fY var1) {
      if (this.bTN != null && !this.bTN.isEmpty() && this.bTM != null) {
         int[] var2 = this.bTN.get(this.bTN.size() - 1);
         net.badlion.clientcommon.util.ci.a(var2[0], var2[1], var2[2], 1.0, 1.0, 1.0, brp, false, 2.0F, true, var1.lY());
         net.badlion.clientcommon.util.ci.a(var2[0], var2[1], var2[2], 1.0, 1.0, 1.0, bTL, true, true, var1.lY());
         net.badlion.clientcommon.util.ci.a(var2[0] + 0.5, var2[1] + 1.5, var2[2] + 0.5, this.bTM.getName(), false, true, false, true, brp, var1.lY());
         if (this.lineStyle != amm.NONE) {
            amf.a(this.bTN, null, this.lineStyle, brp, var1.lY());
         }
      }
   }

   private any<?> a(app var1) {
      List var2 = bTK.get(var1);
      if (var2 == null) {
         return any.aPU();
      } else {
         UP var3 = db.minecraft.UP();
         int var4 = (int)Math.floor(var3.lO());
         int var5 = (int)Math.floor(var3.lP());
         int var6 = (int)Math.floor(var3.lQ());
         double var7 = Double.MAX_VALUE;
         any var9 = any.aPU();

         for (Vector3ic var11 : var2) {
            any var12 = bTJ.a(var4, var5, var6, var11.x(), var11.y(), var11.z(), var7);
            if (var12.isSuccess()) {
               double var13 = var12.length();
               if (var13 < var7) {
                  var7 = var13;
                  var9 = var12;
               }
            }
         }

         return var9;
      }
   }
}
