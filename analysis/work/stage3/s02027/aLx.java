package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;

public class aLx {
   public static final aMo<aLx> cNx = (var0, var1) -> {
      if ("<skip>".equals(var0)) {
         return aLx.cNz;
      } else if ("<default>".equals(var0)) {
         return aLx.cNA;
      } else {
         ArrayList var2 = new ArrayList();

         for (String var4 : aMp.a(aMp.cQr).parse(var0, var1)) {
            if (var4.startsWith("./") || var4.startsWith("../")) {
               var2.add(aMb.ak("minecraft/optifine/" + var1.bGp(), var4 + (var4.endsWith(".png") ? "" : ".png")));
            } else if (var4.contains("-")) {
               String[] var5 = var4.split("-");
               int var6 = Integer.parseInt(var5[0]);
               int var7 = Integer.parseInt(var5[1]);

               for (int var8 = var6; var8 <= var7; var8++) {
                  var2.add(aMb.ak("minecraft/optifine/" + var1.bGp(), "./" + var8 + ".png"));
               }
            } else if (var4.endsWith(".png")) {
               var2.add(var4.contains("/") ? aMb.ak("minecraft", var4) : aMb.ak("minecraft/optifine/" + var1.bGp(), "./" + var4));
            } else if (var4.contains("/")) {
               var2.add(aMb.ak("minecraft", var4 + ".png"));
            } else {
               var2.add(aMb.ak("minecraft/optifine/" + var1.bGp(), "./" + var4 + ".png"));
            }
         }

         return new aLx(var2);
      }
   };
   public static final aLx cNz = new aLx(null);
   public static final aLx cNA = new aLx(null);
   private final List<WJ> cMq;

   public aLx(List<WJ> var1) {
      this.cMq = var1;
   }

   public List<WJ> bFa() {
      return this.cMq;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public boolean b(aKW var1) {
      aLz var2 = var1.cME.get();
      if (var2 == null) {
         return false;
      } else if (var2.isOverlay() && this.bFy()) {
         return false;
      } else if (this.bFy() || this.bFx()) {
         return true;
      } else if (this.cMq != null && !this.cMq.isEmpty()) {
         switch (var2) {
            case CTM:
            case OVERLAY_CTM:
               return this.cMq.size() >= 47;
            case CTM_COMPACT:
               return this.cMq.size() >= 5;
            case HORIZONTAL:
            case VERTICAL:
               return this.cMq.size() >= 4;
            case HORIZONTAL_AND_VERTICAL:
            case VERTICAL_AND_HORIZONTAL:
               return this.cMq.size() >= 7;
            case TOP:
            case FIXED:
            case OVERLAY_FIXED:
               return this.cMq.size() >= 1;
            case RANDOM:
            case OVERLAY_RANDOM:
               return var1.cMW.get() == null || this.cMq.size() == var1.cMW.get().size();
            case REPEAT:
            case OVERLAY_REPEAT:
               Integer var3 = var1.cMZ.get();
               Integer var4 = var1.cNa.get();
               if (var3 != null && var4 != null) {
                  return this.cMq.size() == var3 * var4;
               }

               return false;
            case OVERLAY:
               return this.cMq.size() >= 17;
            default:
               return true;
         }
      } else {
         return false;
      }
   }

   public boolean bFx() {
      return this == cNz;
   }

   public boolean bFy() {
      return this == cNA;
   }

   @Override
   public String toString() {
      return this.bFy() ? "<default>" : (this.bFx() ? "<skip>" : (this.cMq != null && !this.cMq.isEmpty() ? Arrays.toString(this.cMq.toArray()) : "[]"));
   }
}
