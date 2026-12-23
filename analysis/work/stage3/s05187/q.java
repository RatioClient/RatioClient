package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.concurrent.TimeUnit;
import net.badlion.a.LC;
import net.badlion.a.aHH;
import net.badlion.a.aHI;
import net.badlion.a.db;

class q implements o.e {
   q(o var1, String var2, String var3) {
      this.blk = var1;
      this.bll = var2;
      this.Lf = var3;
   }

   @Override
   public void c(long var1, long var3) {
      boolean var5 = var1 > 2500L;
      if (var1 != -1L) {
         String var6 = var5 ? "\n\n" + LC.b("NOTE: The service took too long to respond, your original chat message was not sent.") : "";
         db.getInstance()
            .fJ()
            .a(
               new aHI()
                  .a(aHH.a.SUCCESS)
                  .lM(LC.b("Share Item"))
                  .aC(TimeUnit.SECONDS.toMillis(15L))
                  .lN(
                     LC.b(
                        "Item share success: {1}{0}To share it in chat, use '{3}', or type '[item]' while holding it in your hand.{4}",
                        "\n",
                        this.bll,
                        var3,
                        "[blcitem-" + var3 + "]",
                        var6
                     )
                  )
                  .byS()
            );
      }

      if (!var5) {
         String var7 = this.Lf.replace("[item]", "[blcitem-" + var3 + "]");
         db.minecraft.UP().dP(var7);
      }
   }

   @Override
   public void aEY() {
      db.getInstance()
         .fJ()
         .a(
            new aHI()
               .a(aHH.a.ERROR)
               .lM(LC.b("Share Item"))
               .lN(LC.b("Item share ({0}) failed due to a service error, your item was not shared with other users.", this.bll))
               .byS()
         );
   }
}
