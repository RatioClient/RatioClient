package net.badlion.a;
import mc.*;

public class aqf extends aqb {
   private static boolean bNz = false;
   private static long bNA = 0L;
   private long aes = 0L;
   private long bNB = 0L;

   public static void aqQ() {
      bNz = true;
      bNA = System.currentTimeMillis() + 1000L;
      db.minecraft.UP().dP("/warp");
   }

   public static boolean aWb() {
      if (!bNz) {
         return false;
      } else {
         if (System.currentTimeMillis() - bNA > 500L) {
            bNz = false;
         }

         return bNz;
      }
   }

   @Override
   public boolean p(Wr var1) {
      if (!aWb()) {
         return false;
      } else {
         String var2 = this.aWc();
         return "Hub Warps".equals(var2) || "Fast Travel".equals(var2);
      }
   }

   private String aWc() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         return null;
      } else {
         Va var2 = var1.Zb();
         if (!(var2 instanceof UZ)) {
            return null;
         } else {
            UZ var3 = (UZ)var2;
            return WY.getTextWithoutFormattingCodes(var3.ZQ());
         }
      }
   }

   @Override
   public void a(Wr var1, int var2, int var3, float var4) {
      bNA = System.currentTimeMillis();
      db.iW.aes();
      db.iW.s(0.0F, 0.0F, 500.0F);
      db.jP.a("diana-warp-helper-overlay", var1, var2, var3);
      double var5 = db.minecraft.UJ();
      double var7 = db.minecraft.UK();
      db.jP.z((int)(var5 / 2.0 - 100.0), (int)(var7 / 2.0 - 50.0), 200, 100);
      long var9 = System.currentTimeMillis();
      String var11 = "Wait...";
      String var12 = "";
      String var13 = this.aWc();
      if ("Fast Travel".equals(var13) && var9 - this.aes > 700L) {
         var11 = "CLICK!";
         this.bNB = 0L;
      } else if ("Hub Warps".equals(var13)) {
         if (this.bNB == 0L) {
            this.bNB = var9;
         }

         if (var9 - this.bNB > 1000L) {
            var11 = "DONE!";
            var12 = "You can close the menu now!";
         }
      }

      db.jP.a(var11, (int)(var5 / 2.0), (int)(var7 / 2.0 - 16.0), true, 3.0F);
      db.jP.a(var12, (int)(var5 / 2.0), (int)(var7 / 2.0 + 16.0), true, 1.0F);
      db.jP.end("diana-warp-helper-overlay");
      db.iW.aet();
   }

   @Override
   public void a(Wr var1, int var2, int var3, int var4) {
      String var5 = this.aWc();
      if ("Fast Travel".equals(var5)) {
         var1.L(11, 0, Yj.PICKUP.ordinal());
         this.aes = System.currentTimeMillis();
      }
   }

   @Override
   public boolean C(Class<?> var1) {
      return false;
   }

   @Override
   public boolean aVP() {
      return false;
   }

   @Override
   public boolean aVQ() {
      return false;
   }

   @Override
   public boolean aVR() {
      return true;
   }
}
