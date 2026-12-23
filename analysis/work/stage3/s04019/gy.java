package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.Iterator;
import java.util.List;

public final class gy {
   public static void g(Collection<f> var0) {
      Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
      h var2 = g.e(var0);
      if (var2 != null) {
         var1.registerBox(var2);

         for (f var4 : var0) {
            var1.unregisterBox(var4);
            var1.removeBox(var4);
         }

         for (i var7 : var2.getBoxes()) {
            Yq var5 = var1.getModFromBox(var7);
            if (var5 instanceof net.badlion.clientcommon.mods.render.bF) {
               ((net.badlion.clientcommon.mods.render.bF)var5).updateBox();
            }
         }
      }
   }

   public static void a(i var0) {
      a(var0, db.getInstance().getWrapper().getActiveModProfile());
   }

   public static void a(i var0, Yl var1) {
      List var2 = g.a(var0.getParent());
      var1.unregisterBox(var0.getParent());
      var1.removeBox(var0.getParent());
      ArrayList var3 = new ArrayList();
      Iterator var4 = var2.iterator();

      while (var4.hasNext()) {
         net.badlion.a.b var5 = (net.badlion.a.b)var4.next();
         if (var5.getIdentifier().equalsIgnoreCase(var0.getIdentifier())) {
            var1.registerBox(var5);
            Yq var6 = var1.getModFromBox(var5);
            if (var6 instanceof net.badlion.clientcommon.mods.render.bF) {
               ((net.badlion.clientcommon.mods.render.bF)var6).updateBox();
            }

            var4.remove();
         } else {
            var3.add(var5);
         }
      }

      if (var3.size() == 1) {
         f var10 = (f)var3.get(0);
         var1.registerBox(var10);
         Yq var12 = var1.getModFromBox(var10);
         if (var12 instanceof net.badlion.clientcommon.mods.render.bF) {
            ((net.badlion.clientcommon.mods.render.bF)var12).updateBox();
         }
      } else {
         h var9 = g.e(var3);
         if (var9 != null) {
            var1.registerBox(var9);

            for (i var7 : var9.getBoxes()) {
               Yq var8 = var1.getModFromBox(var7);
               if (var8 instanceof net.badlion.clientcommon.mods.render.bF) {
                  ((net.badlion.clientcommon.mods.render.bF)var8).updateBox();
               }
            }
         }
      }
   }

   public static void b(h var0) {
      Yl var1 = db.getInstance().getWrapper().getActiveModProfile();
      List var2 = g.a(var0);
      var1.unregisterBox(var0);
      var1.removeBox(var0);

      for (net.badlion.a.b var4 : var2) {
         var1.registerBox(var4);
         Yq var5 = var1.getModFromBox(var4);
         if (var5 instanceof net.badlion.clientcommon.mods.render.bF) {
            ((net.badlion.clientcommon.mods.render.bF)var5).updateBox();
         }
      }
   }
}
