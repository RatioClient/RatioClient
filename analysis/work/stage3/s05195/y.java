package net.badlion.clientcommon.mods.misc.skyblockaddons.manager;
import mc.*;

import java.util.regex.Pattern;
import net.badlion.a.ais;
import net.badlion.a.anm;
import net.badlion.a.asf;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.fishing.FishingData;
import net.badlion.clientcommon.mods.misc.skyblockaddons.manager.mining.DwarvenMinesData;

public class y {
   private static final Pattern bmW = Pattern.compile("\\D");

   public static void gW(String var0) {
      gX(var0);
      gZ(var0);
      gY(var0);
   }

   private static void gX(String var0) {
      if (var0.startsWith("GOOD CATCH!")) {
         FishingData.a var1 = asf.aRT().aRP().a(ais.bhK.aOg());
         var1.fF(var1.aNY() + 1);
         if (asf.bas()) {
            FishingData.a var2 = asf.aRT().fK(true).a(ais.bhK.aOg());
            var2.fF(var2.aNY() + 1);
         }
      } else if (var0.startsWith("GREAT CATCH!")) {
         FishingData.a var3 = asf.aRT().aRP().a(ais.bhK.aOg());
         var3.fG(var3.aNZ() + 1);
         if (asf.bas()) {
            FishingData.a var4 = asf.aRT().fK(true).a(ais.bhK.aOg());
            var4.fG(var4.aNZ() + 1);
         }
      }
   }

   private static void gY(String var0) {
      if (var0.startsWith("RARE DROP!")) {
         DwarvenMinesData var1 = asf.aRT().aRR();
         if (var0.contains("Sorrow")) {
            var1.fL(var1.aOL() + 1);
            if (asf.bas()) {
               DwarvenMinesData var2 = asf.aRT().fM(true);
               var2.fL(var2.aOL() + 1);
            }
         } else if (var0.contains("Plasma")) {
            var1.fM(var1.aOM() + 1);
            if (asf.bas()) {
               DwarvenMinesData var3 = asf.aRT().fM(true);
               var3.fM(var3.aOM() + 1);
            }
         } else if (var0.contains("Volta")) {
            var1.fK(var1.aOK() + 1);
            if (asf.bas()) {
               DwarvenMinesData var4 = asf.aRT().fM(true);
               var4.fK(var4.aOK() + 1);
            }
         } else if (var0.contains("Bag of Cash")) {
            var1.fO(var1.aOO() + 1);
            if (asf.bas()) {
               DwarvenMinesData var5 = asf.aRT().fM(true);
               var5.fO(var5.aOO() + 1);
            }
         } else if (var0.contains("Ghostly Boots")) {
            var1.fN(var1.aON() + 1);
            if (asf.bas()) {
               DwarvenMinesData var6 = asf.aRT().fM(true);
               var6.fN(var6.aON() + 1);
            }
         }
      }
   }

   private static void gZ(String var0) {
      if (var0.startsWith("You dug out")
         || var0.startsWith("RARE DROP! You dug out")
         || var0.startsWith("Danger! You dug out")
         || var0.startsWith("Yikes! You dug out")
         || var0.startsWith("Wow! You dug out")
         || var0.startsWith("Uh oh! You dug out")
         || var0.startsWith("Woah! You dug out")
         || var0.startsWith("Oi! You dug out")
         || var0.startsWith("Good Grief! You dug out")) {
         anm var1 = asf.aRT().aRQ();
         anm var2 = asf.aRT().fL(true);
         if (var0.contains("a Griffin Feather!")) {
            var1.fU(var1.aPB() + 1);
            if (asf.bas()) {
               var2.fU(var2.aPB() + 1);
            }
         } else if (var0.contains("a Crown of Greed!")) {
            var1.fW(var1.aPC() + 1);
            if (asf.bas()) {
               var2.fW(var2.aPC() + 1);
            }
         } else if (var0.contains("a Washed-up Souvenir!")) {
            var1.fX(var1.aPE() + 1);
            if (asf.bas()) {
               var2.fX(var2.aPE() + 1);
            }
         } else if (var0.contains("a Minos Hunter!")) {
            var1.fY(var1.aPF() + 1);
            if (asf.bas()) {
               var2.fY(var2.aPF() + 1);
            }
         } else if (var0.contains("Siamese Lynxes!")) {
            var1.fZ(var1.aPG() + 1);
            if (asf.bas()) {
               var2.fZ(var2.aPG() + 1);
            }
         } else if (var0.contains("a Minotaur!")) {
            var1.ga(var1.aPH() + 1);
            if (asf.bas()) {
               var2.ga(var2.aPH() + 1);
            }
         } else if (var0.contains("a Gaia Construct!")) {
            var1.fV(var1.aPD() + 1);
            if (asf.bas()) {
               var2.fV(var2.aPD() + 1);
            }
         } else if (var0.contains("a Minos Champion!")) {
            var1.gb(var1.aPI() + 1);
            if (asf.bas()) {
               var2.gb(var2.aPI() + 1);
            }
         } else if (var0.contains("a Minos Inquisitor!")) {
            var1.gc(var1.aPJ() + 1);
            if (asf.bas()) {
               var2.gc(var2.aPJ() + 1);
            }
         } else if (var0.contains(" coins!")) {
            double var3 = Double.parseDouble(bmW.matcher(var0).replaceAll(""));
            var1.S(var1.aPA() + var3);
            if (asf.bas()) {
               var2.S(var2.aPA() + var3);
            }
         }
      }
   }
}
