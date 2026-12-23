package net.badlion.a;
import mc.*;

import java.util.Locale;
import java.util.Optional;
import java.util.stream.Stream;

public class ajx implements ajg {
   @Override
   public void k(String[] var1) {
      ais var2 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      Optional var3 = ais.biq.aMF();
      if (var3.isPresent() && ((alH)var3.get()).aLS()) {
         if (var1.length == 1) {
            var1 = new String[]{"whitelist", "list"};
         }

         String var10 = ((alH)var3.get()).aLM();
         if (var1.length >= 3) {
            var10 = var1[2];
         }

         String var5 = var1[1].toLowerCase(Locale.ROOT);
         Xl var18;
         switch (var5) {
            case "list":
               var10 = ((alH)var3.get()).aLM();
               var18 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Room whitelist: ", WY.AQUA, WY.GREEN));
               if (!var2.dungeonRoutesRoomWhitelist.contains(var10)) {
                  var18.s(
                     net.badlion.clientcommon.util.ab.a("[ADD THIS ROOM]", WY.YELLOW)
                        .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to add")))
                        .b(UV.a.RUN_COMMAND, "/route whitelist add")
                  );
               } else {
                  var18.s(
                     net.badlion.clientcommon.util.ab.a("[REMOVE THIS ROOM]", WY.YELLOW)
                        .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to add")))
                        .b(UV.a.RUN_COMMAND, "/route whitelist remove")
                  );
               }
               break;
            case "add":
               if (var2.dungeonRoutesRoomWhitelist.add(var10)) {
                  var18 = net.badlion.clientcommon.util.ab.mr(
                     LC.b("{0}[BLC] {1}✔ Successfully added {2} to the route room whitelist!", WY.AQUA, WY.GREEN, var10)
                  );
                  db.minecraft.UP().f(var18);
               } else {
                  var18 = net.badlion.clientcommon.util.ab.mr(
                     LC.b("{0}[BLC] {1}✕ Failed to add room to whitelist: Room is already whitelisted!", WY.AQUA, WY.RED)
                  );
                  db.minecraft.UP().f(var18);
               }

               return;
            case "remove":
               if (var2.dungeonRoutesRoomWhitelist.remove(var10)) {
                  var18 = net.badlion.clientcommon.util.ab.mr(
                     LC.b("{0}[BLC] {1}✔ Successfully removed {2} from the route room whitelist!", WY.AQUA, WY.GREEN, var10)
                  );
                  db.minecraft.UP().f(var18);
               } else {
                  var18 = net.badlion.clientcommon.util.ab.mr(
                     LC.b("{0}[BLC] {1}✕ Failed to remove room from whitelist: Room is not currently whitelisted!", WY.AQUA, WY.RED)
                  );
                  db.minecraft.UP().f(var18);
               }

               return;
            case "clear":
               if (!var2.dungeonRoutesRoomWhitelist.isEmpty()) {
                  var2.dungeonRoutesRoomWhitelist.clear();
                  var18 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✔ Successfully cleared the route room whitelist!", WY.AQUA, WY.GREEN));
                  db.minecraft.UP().f(var18);
               } else {
                  var18 = net.badlion.clientcommon.util.ab.mr(
                     LC.b("{0}[BLC] {1}✕ Failed to clear the route room whitelist: Whitelist is already empty!", WY.AQUA, WY.RED)
                  );
                  db.minecraft.UP().f(var18);
               }

               return;
            default:
               var18 = net.badlion.clientcommon.util.ab.mr(
                  LC.b("{0}[BLC] {1}✕ Failed to run command: Unknown argument value: {2}{3}", WY.AQUA, WY.RED, WY.YELLOW, var1[1])
               );
               db.minecraft.UP().f(var18);
               return;
         }

         for (String var9 : var2.dungeonRoutesRoomWhitelist) {
            var18.s(net.badlion.clientcommon.util.ab.mr("\n" + WY.GRAY + " - "));
            var18.s(
               net.badlion.clientcommon.util.ab.a("[X]", WY.RED)
                  .b(UW.a.SHOW_TEXT, net.badlion.clientcommon.util.ab.mr(LC.b("Click to remove")))
                  .b(UV.a.RUN_COMMAND, "/route whitelist remove " + var9)
            );
            var18.s(net.badlion.clientcommon.util.ab.mr(" " + var9));
         }

         db.minecraft.UP().f(var18);
      } else {
         Xl var4 = net.badlion.clientcommon.util.ab.mr(LC.b("{0}[BLC] {1}✕ Failed to run command: Current room id is unknown", WY.AQUA, WY.RED));
         db.minecraft.UP().f(var4);
      }
   }

   @Override
   public Stream<String> p(String[] var1) {
      return var1.length == 2 ? Stream.of("list", "add", "remove", "clear") : Stream.empty();
   }
}
