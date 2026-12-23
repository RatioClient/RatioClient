package net.badlion.a;
import mc.*;

public class ct extends axu {
   private long guiOpenedAt;
   private String message = LC.b("Loading Replay");

   public ct() {
      this.guiOpenedAt = System.currentTimeMillis();
   }

   @Override
   public void a(int var1, int var2, float var3) {
      if (this.message != null) {
         StringBuilder var4 = new StringBuilder();
         int var5 = (int)((System.currentTimeMillis() - this.guiOpenedAt) / 333L % 4L);

         for (int var6 = 0; var6 < var5; var6++) {
            var4.append(".");
         }

         this.j.getLoadingScreenManager().a((axu)this, this.message + var4.toString(), ml.REPLAY_LOADING);
      }

      super.a(var1, var2, var3);
   }
}
