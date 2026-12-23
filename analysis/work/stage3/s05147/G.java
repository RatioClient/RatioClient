package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import com.google.common.collect.ImmutableList;
import java.util.List;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.aoZ;
import net.badlion.a.apa;
import net.badlion.a.apc;
import net.badlion.a.asw;
import net.badlion.a.db;

public class G {
   private final List<apa> bnQ = ImmutableList.of(new aoZ(), new apc());

   public void a(UI var1, double var2, double var4, double var6) {
      if (asw.isOnSkyblock()) {
         if (db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().isEnabled()) {
            if (var1.Wz()) {
               for (apa var9 : this.bnQ) {
                  var9.a((UP)var1, var2, var4, var6);
               }
            }
         }
      }
   }

   public boolean a(String var1, double var2, double var4, double var6) {
      if (!asw.isOnSkyblock()) {
         return true;
      } else if (!db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().isEnabled()) {
         return true;
      } else {
         for (apa var9 : this.bnQ) {
            if (!var9.a(var1, var2, var4, var6)) {
               return false;
            }
         }

         return true;
      }
   }
}
