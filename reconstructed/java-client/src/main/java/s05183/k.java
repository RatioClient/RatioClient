package net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining;
import mc.*;


import net.badlion.a.UI;
import net.badlion.a.WY;
import net.badlion.a.aiG;
import net.badlion.a.aiK;
import net.badlion.a.aiP;
import net.badlion.a.ais;
import net.badlion.a.ajZ;
import net.badlion.a.ake;
import net.badlion.a.asw;
import net.badlion.a.db;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.u;

public class k extends aiP {
   private long bAo = 0L;
   @aiG
   private ajZ.a bAp = new ajZ.a().a(ake.EQUALS, "You hear the sound of something approaching...").a((java.util.function.BiConsumer<net.badlion.a.aka, java.util.regex.Matcher>)(var1, var2) -> this.aPl());

   private void aPl() {
      ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
      this.bAo = System.currentTimeMillis();
      if (var1.wormSpawnWarning.isTrue() && db.minecraft.UP() != null) {
         ais.bha.a(u.a.WORM_SPAWNING, this.bAo);
         db.minecraft.UP().b("note.pling", 1.0F, 0.5F);
      }

      var1.aCP().aUF();
   }

   @aiK(
      aDT = 5
   )
   private void NL() {
      if (asw.isOnSkyblock()
         && asw.getCurrentLocation() != null
         && asw.getCurrentLocation().isCrystalHollows()
         && this.bAo != 0L
         && System.currentTimeMillis() - this.bAo <= 10000L) {
         ais var1 = db.getInstance().getActiveModProfile().getSkyblockAddons();
         boolean var2 = var1.wormSpawnWarning.isTrue() && db.minecraft.UP() != null;

         for (UI var4 : db.minecraft.kA().getEntities()) {
            if (var4.getName() != null) {
               String var5 = WY.getTextWithoutFormattingCodes(var4.getName());
               if (var5.startsWith("[Lv5] Worm")) {
                  if (var2) {
                     ais.bha.a(u.a.WORM_SPAWNED, System.currentTimeMillis());
                  }

                  var1.aCP().fQ(false);
                  this.bAo = 0L;
                  break;
               }

               if (var5.startsWith("[Lv10] Scatha")) {
                  if (var2) {
                     ais.bha.a(u.a.SCATHA_SPAWNED, System.currentTimeMillis());
                  }

                  var1.aCP().fQ(true);
                  this.bAo = 0L;
                  break;
               }
            }
         }
      } else {
         this.bAo = 0L;
      }
   }
}
