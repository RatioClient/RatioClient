package net.badlion.a;
import mc.*;


import java.util.Objects;

class xm implements Runnable {
    final xa RV;
   private final String RX;
   xm(xa var1, String var2) {
      this.RV = var1;
      this.RX = var2;
   }

   @Override
   public void run() {
      aAn var1 = db.getInstance().fb().lq(this.RX);
      if (var1 == null) {
         db.getInstance().fb().a(LC.b("Error occurred fetching the users skin"), aHH.a.ERROR);
      } else if (xa.b(this.RV).add(var1) && !Objects.equals(xa.d(this.RV), var1)) {
         db.getInstance().fb().a(LC.b("Successfully fetched {0}'s skin", var1.getName()), aHH.a.SUCCESS);
         db.jp.b(new xn(this, var1), 0L);
      } else {
         db.getInstance().fb().a(LC.b("You already added this skin"), aHH.a.WARNING);
      }
   }
}
