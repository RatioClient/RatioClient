package net.badlion.clientcommon.mods.misc.skyblockaddons.mods;
import mc.*;

import com.github.benmanes.caffeine.cache.Cache;
import com.github.benmanes.caffeine.cache.Caffeine;
import com.google.gson.JsonElement;
import java.util.UUID;
import java.util.concurrent.TimeUnit;
import java.util.regex.Pattern;
import net.badlion.a.UI;
import net.badlion.a.UP;
import net.badlion.a.VN;
import net.badlion.a.Vg;
import net.badlion.a.WY;
import net.badlion.a.aKy;
import net.badlion.a.ais;
import net.badlion.a.db;
import org.joml.Vector3d;

public class i {
   private static final Pattern bGl = Pattern.compile("\\w+'s Chum Bucket");
   private static final Pattern bGm = Pattern.compile("\\w+'s Chumcap Bucket");
   private static final Pattern bGn = Pattern.compile("(10|[0-9])\\/10 Chums( FULL!)?");
   private static final int bGo = 7;
   private static Cache<UUID, i.a> bCE;
   private transient ais skyblockAddons;

   public i() {
      bCE = Caffeine.newBuilder().expireAfterWrite(30L, TimeUnit.SECONDS).build();
   }

   public boolean isEnabled() {
      if (this.skyblockAddons == null) {
         this.skyblockAddons = db.getInstance().getActiveModProfile().getSkyblockAddons();
      }

      return this.skyblockAddons.enableChumBucketHider.isTrue();
   }

   private boolean N(UI var1) {
      UP var2 = db.minecraft.UP();
      double var3 = Math.sqrt(var2.f(var1) * 7.0);
      Vector3d var5 = new Vector3d(var1.lO() - var2.lO(), var1.lP() - var2.lP(), var1.lQ() - var2.lQ());
      double var6 = var2.WJ().angle(var5);
      return Math.abs(var6) < Math.PI / var3;
   }

   private boolean O(UI var1) {
      Vg var2 = var1.XB();
      if (var2 != null && var2.aaM()) {
         VN var3 = var2.aaN();
         if (var3 == null) {
            return false;
         } else {
            String var4 = "";
            if (db.getInstance().fr().is1_21AndUp() && var3.ej("components")) {
               VN var9 = var3.en("components");
               if (var9.ej("minecraft:custom_name")) {
                  String var6 = var9.getString("minecraft:custom_name");

                  try {
                     var4 = new aKy((JsonElement)db.iR.fromJson(var6, JsonElement.class)).mN("extra").iR(0).mN("text").bEv().orElse("");
                  } catch (Exception var8) {
                     return false;
                  }
               }
            } else if (var3.ej("display")) {
               VN var5 = var3.en("display");
               var4 = var5.getString("Name");
            }

            return var4.contains("Chum Bucket") || var4.contains("Chumcap Bucket");
         }
      } else {
         return false;
      }
   }

   public boolean P(UI var1) {
      if (var1 != null && this.isEnabled()) {
         i.a var2 = (i.a)bCE.getIfPresent(var1.WI());
         if (var2 != null) {
            return this.skyblockAddons.enableChumBucketHiderShowBucket.isTrue() && var1.Wy() == var2.bGr.Wy()
               ? true
               : this.skyblockAddons.enableChumBucketHiderShowWhenLooking.isTrue() && this.N(var2.bGr);
         } else {
            if (var1.WL() && var1.WM()) {
               String var3 = WY.getTextWithoutFormattingCodes(var1.WN());
               if (bGl.matcher(var3).matches() || bGm.matcher(var3).matches()) {
                  UI var4 = null;
                  UI var5 = null;

                  for (UI var8 : var1.kA().e(var1.lO() - 0.1, var1.lP() - 1.0, var1.lQ() - 0.1, var1.lO() + 0.1, var1.lP() + 1.0, var1.lQ() + 0.1)) {
                     if (var8.WL()) {
                        if (var8.WM() && bGn.matcher(WY.getTextWithoutFormattingCodes(var8.WN())).matches()) {
                           var4 = var8;
                        } else if (!var8.WM() && this.O(var8)) {
                           var5 = var8;
                        }
                     }
                  }

                  if (var4 != null && var5 != null) {
                     i.a var9 = new i.a(var1, var4, var5);
                     bCE.put(var1.WI(), var9);
                     bCE.put(var4.WI(), var9);
                     bCE.put(var5.WI(), var9);
                  }

                  return false;
               }
            }

            return true;
         }
      } else {
         return true;
      }
   }

   private class a {
      public UI bGp;
      public UI bGq;
      public UI bGr;

      public a(UI var2, UI var3, UI var4) {
         this.bGp = var2;
         this.bGq = var3;
         this.bGr = var4;
      }
   }
}
