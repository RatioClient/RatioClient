package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ayD extends zu<ayE> {
   private final Collection<axS> cnz;
   private final Set<axS> cnR = new HashSet<>();
   private final Set<axR> cnS = new HashSet<>();
   private final Map<axS, MutableBoolean> cnT = new HashMap<>();
   private final float agb;

   public ayD(float var1, Collection<axS> var2, boolean var3) {
      this.bT("waypoint-group-list-elm");
      this.h(var1, 0.0F, var1, Float.MAX_VALUE);
      this.agb = var1;
      this.cnz = var2;
      if (var3) {
         this.cnR.addAll(var2);
      }

      for (axS var5 : this.cnz) {
         this.cnT.put(var5, new MutableBoolean(false));
         if (var3) {
            this.cnS.addAll(var5.bmu());
         }
      }

      this.bmP();
   }

   private void bmP() {
      for (zu var2 : this.getChildren()) {
         var2.rE();
      }

      this.Bi();
      axJ var5 = db.getInstance().getActiveModProfile().getWaypoints();

      for (axS var3 : this.cnz) {
         ayE var4 = ayE.a(this.agb, this::bmP, var3, this.cnR, this.cnS, this.cnT.get(var3), var5);
         this.y(var4);
      }

      this.Bl();
   }

   public List<axS> blH() {
      ArrayList var1 = new ArrayList();

      for (axS var3 : this.cnz) {
         if (this.cnR.contains(var3)) {
            axS var4 = new axS(var3);
            var4.bmu().clear();

            for (axR var6 : var3.bmu()) {
               if (this.cnS.contains(var6)) {
                  var4.a(var6);
               }
            }

            var1.add(var4);
         }
      }

      return var1;
   }
}
