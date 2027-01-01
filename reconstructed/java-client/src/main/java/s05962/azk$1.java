package mc;
import java.net.UnknownHostException;

class azk$1 implements Runnable {
   private final azk this$0;
   azk$1(azk var1) {
      this.this$0 = var1;
   }

   @Override
   public void run() {
      try {
         azk.access_e(this.this$0).g().a(azk.access_g(this.this$0));
      } catch (UnknownHostException var2) {
         azk.access_g(this.this$0).e = -1L;
         azk.access_g(this.this$0).d = a.e + "Can't resolve hostname";
      } catch (Exception var3) {
         azk.access_g(this.this$0).e = -1L;
         azk.access_g(this.this$0).d = a.e + "Can't connect to server.";
      }
   }
}
