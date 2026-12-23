package net.badlion.a;
import mc.*;

import java.util.Optional;

public class aje {
   public static Xl a(amb var0, String var1, WY var2) {
      String var3 = WY.RED + LC.b("NO");
      String var4 = WY.GREEN + LC.b("YES");
      return net.badlion.clientcommon.util.ab.a(var0.aMm(), var2)
         .b(
            UW.a.SHOW_TEXT,
            net.badlion.clientcommon.util.ab.mr(
               LC.b("Room Id: {0}", WY.YELLOW + var1)
                  + "\n"
                  + LC.b("Route Name: {0}", WY.YELLOW + var0.aMm())
                  + "\n"
                  + LC.b("AOTE needed: {0}", var0.aMl().aMS() ? var4 : var3)
                  + "\n"
                  + LC.b("Etherwarp needed: {0}", var0.aMl().aMR() ? var4 : var3)
                  + "\n"
                  + LC.b("Pickaxe needed: {0}", var0.aMl().aML().getFullDisplayString())
                  + "\n"
                  + LC.b("Pearls Needed: {0}", var0.aMl().aMT() ? var4 : var3)
            )
         );
   }

   public static Xl a(String var0, alH var1) {
      Xl var2 = net.badlion.clientcommon.util.ab.mp("");
      if (var0 == null) {
         var2.s(net.badlion.clientcommon.util.ab.a("null", WY.GRAY));
         return var2;
      } else {
         boolean var3 = true;

         for (String var7 : var0.split(";")) {
            if (!var3) {
               var2.s(net.badlion.clientcommon.util.ab.a(";", WY.GRAY));
            }

            var3 = false;
            amr var8 = amr.hO(var7);
            if (var8 == null) {
               var2.s(net.badlion.clientcommon.util.ab.a(var7, WY.RED));
            } else {
               Optional var9 = var8.a(ais.biq);
               if (var9.isPresent()) {
                  var2.s(a(((amh)var9.get()).aMW(), var1.aLM(), WY.AQUA));
               } else {
                  var2.s(
                     net.badlion.clientcommon.util.ab.a(var8.aNe(), WY.RED)
                        .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mp(LC.b("Unable to find route!")))
                  );
               }

               var2.s(net.badlion.clientcommon.util.ab.a(":", WY.WHITE));
               var2.s(net.badlion.clientcommon.util.ab.a(String.valueOf(var8.aNf()), WY.YELLOW));
            }
         }

         return var2;
      }
   }

   public static Xl a(amq.a var0) {
      String var1 = var0.text;
      if (var1.length() > 50) {
         var1 = var1.substring(0, 47) + WY.GRAY + "...";
      }

      return net.badlion.clientcommon.util.ab.mr(var1)
         .b(
            UW.a.SHOW_TEXT,
            net.badlion.clientcommon.util.ab.mr(
               LC.b("Name: {0}", var0.text)
                  + "\n"
                  + LC.b("X: {0}", Math.round(var0.pos.x))
                  + "\n"
                  + LC.b("Y: {0}", Math.round(var0.pos.y))
                  + "\n"
                  + LC.b("Z: {0}", Math.round(var0.pos.z))
            )
         );
   }

   public static String gw(String var0) {
      StringBuilder var1 = new StringBuilder();
      boolean var2 = true;

      for (String var6 : var0.split(";")) {
         if (!var2) {
            var1.append(";");
         }

         var2 = false;
         if (!var6.contains(":")) {
            var6 = var6 + ":0";
         }

         UP var7 = db.minecraft.UP();
         String var8 = var7.getName() + "-" + var6;
         amr var9 = amr.hO(var6);
         if (var9 != null && !var9.a(ais.biq).isPresent()) {
            amr var10 = amr.hO(var8);
            if (var10 != null && var10.a(ais.biq).isPresent()) {
               var6 = var8;
            }
         }

         var1.append(var6);
      }

      return var1.toString();
   }
}
