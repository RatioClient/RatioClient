package net.badlion.a;
import mc.*;

import java.io.IOException;
import java.util.Locale;
import java.util.Optional;
import java.util.stream.Stream;

public class ajp implements ajg {
   @Override
   public void k(String[] var1) {
      Optional var2 = ais.biq.aMF();
      if (var2.isPresent() && ((alH)var2.get()).aLS()) {
         Optional var13 = ais.biq.aMJ();
         if (!var13.isPresent()) {
            Xl var15 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to run command: No route currently active", WY.AQUA, WY.RED, WY.YELLOW));
            db.minecraft.UP().f(var15);
         } else {
            if (var1.length >= 2) {
               boolean var4 = ais.biq.aMy().anyMatch(var1x -> var1x == ((amh)var13.get()).aMW());
               if (!var4) {
                  Xl var17 = net.badlion.clientcommon.util.ab.mr(
                     LC.b(
                        "{0}[BLC] {1}✕ Failed to run command: Route is default and therefore not modifiable, see {2}/route clone [name]{1} to create a modifiable copy of the route",
                        WY.AQUA,
                        WY.RED,
                        WY.YELLOW
                     )
                  );
                  db.minecraft.UP().f(var17);
                  return;
               }

               String var5 = var1[1];
               switch (var5) {
                  case "hidden":
                     Boolean var22 = null;
                     if (var1.length > 2) {
                        String var24 = var1[2].toLowerCase(Locale.ROOT);
                        switch (var24) {
                           case "yes":
                           case "enable":
                           case "true":
                              var22 = true;
                              break;
                           case "no":
                           case "disable":
                           case "false":
                              var22 = false;
                        }
                     }

                     if (var22 == null) {
                        Xl var26 = net.badlion.clientcommon.util.ab.mr(
                           LC.b("{0}[BLC] {1}✕ Failed to run command: Usage {2}/route meta hidden [true|false]", WY.AQUA, WY.RED, WY.YELLOW)
                        );
                        db.minecraft.UP().f(var26);
                        return;
                     }

                     try {
                        ((amh)var13.get()).aMW().aMo().hidden = var22;
                        ais.biq.a(((alH)var2.get()).aLM(), ((amh)var13.get()).aMW());
                        ais.biq.a(((amh)var13.get()).aMW(), ((alH)var2.get()).aLM(), ((amh)var13.get()).aMW().aMm());
                        ais.biq.f((amh)var13.get());
                        Xl var25 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Set route meta hidden to: {2}", WY.AQUA, WY.GREEN, "" + var22));
                        db.minecraft.UP().f(var25);
                        break;
                     } catch (IOException var12) {
                        Xl var28 = net.badlion.clientcommon.util.ab.mr(
                           LC.b("{0}[BLC] {1}✕ Failed to update the route: {2}", WY.AQUA, WY.RED, var12.getMessage())
                        );
                        db.minecraft.UP().f(var28);
                        return;
                     }
                  case "swaponcomplete":
                     if (var1.length == 2) {
                        Xl var21 = net.badlion.clientcommon.util.ab.mr(
                           LC.b("{0}[BLC] {1}✕ Failed to run command: Usage {2}/route meta swaponcomplete [null|<value>]", WY.AQUA, WY.RED, WY.YELLOW)
                        );
                        db.minecraft.UP().f(var21);
                        return;
                     }

                     String var19 = var1[2];
                     if (var19.equals("null")) {
                        var19 = null;
                     } else {
                        var19 = aje.gw(var19);
                     }

                     try {
                        ((amh)var13.get()).aMW().aMo().swapOnComplete = var19;
                        ais.biq.a(((alH)var2.get()).aLM(), ((amh)var13.get()).aMW());
                        ais.biq.a(((amh)var13.get()).aMW(), ((alH)var2.get()).aLM(), ((amh)var13.get()).aMW().aMm());
                        ais.biq.f((amh)var13.get());
                        Xl var9 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Set route meta SwapOnComplete to: ", WY.AQUA, WY.GREEN));
                        var9.s(aje.a(var19, (alH)var2.get()));
                        db.minecraft.UP().f(var9);
                        break;
                     } catch (IOException var11) {
                        Xl var10 = net.badlion.clientcommon.util.ab.mr(
                           LC.b("{0}[BLC] {1}✕ Failed to update the route: {2}", WY.AQUA, WY.RED, var11.getMessage())
                        );
                        db.minecraft.UP().f(var10);
                        return;
                     }
                  default:
                     Xl var8 = net.badlion.clientcommon.util.ab.mr(
                        LC.b("{0}[BLC] {1}✕ Failed to run command: Unknown meta value: {2}{3}", WY.AQUA, WY.RED, WY.YELLOW, var5)
                     );
                     db.minecraft.UP().f(var8);
                     return;
               }
            }

            Xl var14 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Meta for current route: (", WY.AQUA, WY.GREEN));
            var14.s(aje.a(((amh)var13.get()).aMW(), ((alH)var2.get()).aLM(), WY.WHITE));
            var14.s(net.badlion.clientcommon.util.ab.a(LC.b(")"), WY.GREEN));
            boolean var16 = ((amh)var13.get()).aMW().aMo().hidden;
            String var6 = LC.b("ENABLED");
            String var18 = LC.b("DISABLED");
            var14.s(
               net.badlion.clientcommon.util.ab.mr(LC.b("\n{0} - {1}Hidden{0}: {2}{3} ", WY.GRAY, WY.YELLOW, var16 ? WY.GREEN : WY.RED, var16 ? var6 : var18))
            );
            var14.s(
               net.badlion.clientcommon.util.ab.a(LC.b("[TOGGLE]"), WY.GRAY)
                  .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to {0}", var16 ? LC.b("Disable") : LC.b("Enable"))))
                  .b(UV.a.RUN_COMMAND, "/route meta hidden " + (var16 ? "disable" : "enable"))
            );
            String var23 = ((amh)var13.get()).aMW().aMo().swapOnComplete;
            var14.s(net.badlion.clientcommon.util.ab.mr(LC.b("\n{0} - {1}SwapOnComplete{0}: ", WY.GRAY, WY.YELLOW)));
            var14.s(aje.a(var23, (alH)var2.get()));
            var14.s(net.badlion.clientcommon.util.ab.mp(" "));
            var14.s(
               net.badlion.clientcommon.util.ab.a("[EDIT]", WY.GRAY)
                  .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to modify")))
                  .b(UV.a.SUGGEST_COMMAND, "/route meta swaponcomplete ")
            );
            if (var23 != null) {
               var14.s(net.badlion.clientcommon.util.ab.mp(" "));
               var14.s(
                  net.badlion.clientcommon.util.ab.a("[REMOVE]", WY.GRAY)
                     .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to remove")))
                     .b(UV.a.RUN_COMMAND, "/route meta swaponcomplete null")
               );
            }

            db.minecraft.UP().f(var14);
         }
      } else {
         Xl var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to run command: Current room id is unknown", WY.AQUA, WY.RED));
         db.minecraft.UP().f(var3);
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      if (var1.length == 2) {
         return Stream.of("hidden", "swaponcomplete");
      } else if (var1.length == 3 && var1[1].equalsIgnoreCase("hidden")) {
         return Stream.of("true", "false");
      } else {
         return var1.length == 3 && var1[1].equalsIgnoreCase("swaponcomplete") ? Stream.of("null") : Stream.empty();
      }
   }
}
