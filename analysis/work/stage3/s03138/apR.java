package net.badlion.a;
import mc.*;

final class apR implements Runnable {
   @Override
   public void run() {
      try {
         String var1 = db.iR.toJson(new aiv(db.minecraft.lT().getPlayerUUID()));
         apQ.access$000().info("Checking bingo request: '" + var1 + "'");
         String var2 = db.getInstance().getWrapper().getHypixelData(var1);
         apQ.access$000().info("Checking bingo response: '" + var2 + "'");
         aiw var3 = (aiw)db.iR.fromJson(var2, aiw.class);
         if (!var3.success) {
            apQ.access$000().warn("Error checking skyblock item prices");
         } else {
            apQ.aVB().set(var3);
         }
      } finally {
         apQ.fU(false);
      }
   }
}
