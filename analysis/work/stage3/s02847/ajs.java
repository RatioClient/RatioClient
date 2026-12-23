package net.badlion.a;
import mc.*;

import java.util.Locale;
import java.util.Optional;
import java.util.stream.Stream;

public class ajs implements ajg {
   @Override
   public void k(String[] var1) {
      Optional var2 = ais.biq.aMF();
      if (var2.isPresent() && ((alH)var2.get()).aLS()) {
         Optional var10 = ais.biq.aMJ();
         if (!var10.isPresent()) {
            Xl var12 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to run command: No route currently active", WY.AQUA, WY.RED, WY.YELLOW));
            db.minecraft.UP().f(var12);
         } else {
            if (var1.length == 2) {
               String var4 = var1[1].toLowerCase(Locale.ROOT);
               switch (var4) {
                  case "prev":
                     if (((amh)var10.get()).getIndex() == 0) {
                        Xl var15 = net.badlion.clientcommon.util.ab.mr(
                           LC.b("{0}[BLC] {1}✕ Failed to go to prev section: Selected section is already first", WY.AQUA, WY.RED, WY.YELLOW)
                        );
                        db.minecraft.UP().f(var15);
                     } else {
                        int var16 = ((amh)var10.get()).getIndex();
                        amh var21 = ((amh)var10.get()).aMW().aMh().get(var16 - 1);
                        ais.biq.f(var21);
                        var10 = ais.biq.aMJ();
                        Xl var23 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Successfully swapped to prev section", WY.AQUA, WY.GREEN));
                        db.minecraft.UP().f(var23);
                     }
                     break;
                  case "next":
                     if (((amh)var10.get()).getIndex() == ((amh)var10.get()).aMW().aMh().size() - 1) {
                        Xl var13 = net.badlion.clientcommon.util.ab.mr(
                           LC.b("{0}[BLC] {1}✕ Failed to go to next section: Selected section is already last", WY.AQUA, WY.RED, WY.YELLOW)
                        );
                        db.minecraft.UP().f(var13);
                     } else {
                        int var14 = ((amh)var10.get()).getIndex();
                        amh var20 = ((amh)var10.get()).aMW().aMh().get(var14 + 1);
                        ais.biq.f(var20);
                        var10 = ais.biq.aMJ();
                        Xl var22 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Successfully swapped to next section", WY.AQUA, WY.GREEN));
                        db.minecraft.UP().f(var22);
                     }
                     break;
                  default:
                     try {
                        int var6 = Integer.parseInt(var1[1]);
                        if (var6 >= ((amh)var10.get()).aMW().aMh().size()) {
                           Xl var17 = net.badlion.clientcommon.util.ab.mr(
                              LC.b("{0}[BLC] {1}✕ Failed to go to section: Selected section index is too large", WY.AQUA, WY.RED, WY.YELLOW)
                           );
                           db.minecraft.UP().f(var17);
                        } else if (var6 < 0) {
                           Xl var18 = net.badlion.clientcommon.util.ab.mr(
                              LC.b("{0}[BLC] {1}✕ Failed to go to section: Selected section index is too small", WY.AQUA, WY.RED, WY.YELLOW)
                           );
                           db.minecraft.UP().f(var18);
                        } else {
                           amh var19 = ((amh)var10.get()).aMW().aMh().get(var6 + 1);
                           ais.biq.f(var19);
                           var10 = ais.biq.aMJ();
                           Xl var8 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Successfully swapped to the section", WY.AQUA, WY.GREEN));
                           db.minecraft.UP().f(var8);
                        }
                     } catch (NumberFormatException var9) {
                        Xl var7 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to go to section: Invalid number", WY.AQUA, WY.RED, WY.YELLOW));
                        db.minecraft.UP().f(var7);
                     }
               }
            }

            Xl var11 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Current route section: ", WY.AQUA, WY.GREEN));
            var11.s(aje.a(((amh)var10.get()).aMW(), ((alH)var2.get()).aLM(), WY.GRAY));
            var11.s(net.badlion.clientcommon.util.ab.mr(WY.GRAY + ":" + ((amh)var10.get()).getIndex() + " "));
            var11.s(
               net.badlion.clientcommon.util.ab.a(LC.b("[PREV]"), WY.GREEN)
                  .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to go to prev section!")))
                  .b(UV.a.RUN_COMMAND, "/route section prev")
            );
            var11.s(net.badlion.clientcommon.util.ab.mp(" "));
            var11.s(
               net.badlion.clientcommon.util.ab.a(LC.b("[NEXT]"), WY.GREEN)
                  .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to go to next section!")))
                  .b(UV.a.RUN_COMMAND, "/route section next")
            );
            db.minecraft.UP().f(var11);
         }
      } else {
         Xl var3 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to run command: Current room id is unknown", WY.AQUA, WY.RED));
         db.minecraft.UP().f(var3);
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      return var1.length == 2 ? Stream.of("prev", "next") : Stream.empty();
   }
}
