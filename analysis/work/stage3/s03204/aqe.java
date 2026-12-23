package net.badlion.a;
import mc.*;

public class aqe extends aqb {
   public static boolean bNv = false;
   private boolean bNw;
   private String bNx;
   private long bNy = -1L;

   @Override
   public boolean p(Wr var1) {
      if (db.getInstance().getActiveModProfile().getSkyblockAddons().betterBzAhSearch.isFalse()) {
         return false;
      } else {
         UP var2 = db.minecraft.UP();
         if (var2 == null) {
            return false;
         } else {
            Wq var3 = var1.afQ();
            if (var3 == null) {
               bNv = false;
               return false;
            } else {
               String var4 = var3.afH()[3].ajo();
               if (!var4.equals("Enter query")) {
                  return false;
               } else {
                  Va var5 = var2.Zb();
                  String var6;
                  if (!(var5 instanceof UZ)) {
                     var6 = this.bNx;
                  } else {
                     var6 = WY.getTextWithoutFormattingCodes(((UZ)var5).ZQ());
                  }

                  if (var6 == null || !var6.startsWith("Auctions") && !var6.startsWith("Bazaar")) {
                     return false;
                  } else {
                     this.bNw = var6.startsWith("Auctions");
                     return true;
                  }
               }
            }
         }
      }
   }

   @Override
   public void aVN() {
      UP var1 = db.minecraft.UP();
      if (var1 == null) {
         this.bNx = null;
      } else {
         if (db.minecraft.US() != null) {
            this.bNy = System.currentTimeMillis();
         }

         if (System.currentTimeMillis() - this.bNy >= 1000L) {
            this.bNx = null;
         }

         Va var2 = var1.Zb();
         if (var2 instanceof UZ) {
            this.bNx = WY.getTextWithoutFormattingCodes(((UZ)var2).ZQ());
         }
      }
   }

   @Override
   public void a(Wr var1, int var2, int var3, float var4) {
      this.aVS();
   }

   @Override
   public void aVO() {
      db.getInstance().fI().d(new aqd(db.minecraft.US().afQ(), this.bNw));
   }

   @Override
   public void uY() {
      db.getInstance().fI().o(aqd.class);
   }

   @Override
   public boolean a(Wr var1, int var2, char var3, boolean var4) {
      return db.getInstance().fI().a(var2, var3, var4);
   }
}
