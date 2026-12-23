package net.badlion.a;
import mc.*;

public class aho implements ahC {
   private long time;
   private String aiS;

   public aho(long var1, String var3) {
      this.time = var1;
      this.aiS = var3;
   }

   @Override
   public String getTarget() {
      return this.aiS;
   }

   @Override
   public void setTarget(String var1) {
      this.aiS = var1;
   }

   @Override
   public long getTime() {
      return this.time;
   }

   @Override
   public void setTime(long var1) {
      this.time = var1;
   }

   @Override
   public void c(age var1) {
      agC var2 = var1.gc(this.aiS);
      var1.gb(this.aiS);
      var1.a(var2);
      sA var3 = db.getInstance().fI().r(sA.class);
      if (var3 != null) {
         var3.bs(this.aiS);
      }
   }
}
