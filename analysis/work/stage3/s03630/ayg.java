package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Map;

@aBN
public class ayg {
   private static final Map<String, asw.b> SKYTILS_ISLAND_NAMES = new ayh();
   private String name;
   private List<net.badlion.a.ayf> waypoints;
   private String island;

   public axS bmJ() {
      axS var1 = new axS();
      var1.lc(this.name);
      axP var2 = var1.bmx();
      if (this.island != null) {
         asw.b var3 = SKYTILS_ISLAND_NAMES.get(this.island);
         if (var3 != null) {
            var2.a(var3);
         } else {
            var2.b(net.badlion.a.ayv.TYPE).setValue(false);
         }
      } else {
         var2.b(net.badlion.a.ayv.TYPE).setValue(false);
      }

      for (net.badlion.a.ayf var4 : this.waypoints) {
         var1.a(var4.bmH());
      }

      return var1;
   }

   public void lg(String var1) {
      this.island = var1;
   }

   public void setName(String var1) {
      this.name = var1;
   }

   public void a(net.badlion.a.ayf var1) {
      if (this.waypoints == null) {
         this.waypoints = new ArrayList<>();
      }

      this.waypoints.add(var1);
   }
}
