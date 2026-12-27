package net.badlion.a;
import mc.*;


import java.util.Optional;
import java.util.UUID;

public class aiY extends ajb {
   public aiY() {
      super("playerviewer", var0 -> {
         String var1;
         if (var0.length == 0) {
            var1 = db.minecraft.UP().getName();
         } else {
            var1 = var0[0];
         }

         Optional<net.badlion.clientcommon.util.Pair<String, UUID>> var2 = net.badlion.clientcommon.util.bq.mz(var1);
         var2.ifPresent(var1x -> {
            UUID var2x = (UUID)var1x.getB();
            db.jp.b(new aiZ(var2x, var1), 0L);
         });
      }, "pv", "player", "playerstats");
   }

   @Override
   public String abL() {
      return LC.b("{0} <Player Name>", "/" + this.getCommandName());
   }
}
