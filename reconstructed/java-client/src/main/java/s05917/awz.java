package mc;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.LC;
import net.badlion.a.aOX;
import net.badlion.a.cJ;
import net.badlion.a.db;
import net.badlion.a.fJ;
import net.badlion.a.ml;
import net.badlion.client.Wrapper;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class awz extends axu {
   private static final AtomicInteger a = new AtomicInteger(0);
   private static final Logger f = LogManager.getLogger();
   public ek g;
   public boolean h;
   public final axu i;
   public static bde lastServer;
   private String message;
   private long guiOpenedAt;
   private boolean error;
   private String ip;
   private int port;
   private boolean connecting;
   private cJ worker;
   private axu screenError;

   public awz(axu var1, ave var2, bde var3) {
      lastServer = var3;
      this.j = var2;
      this.i = var1;
      bdd var4 = bdd.a(var3.b.replaceFirst("^(\\.)+", ""));
      if (ave.A().f != null) {
         ave.A().f.H();
      }

      var2.a((bdb)null);
      var2.a(var3);
      this.worker = new cJ();
      new Thread(this.worker).start();
      this.a(var4.a(), var4.b());
      this.guiOpenedAt = System.currentTimeMillis();
   }

   public awz(axu var1, ave var2, String var3, int var4) {
      this.j = var2;
      this.i = var1;
      if (ave.A().f != null) {
         ave.A().f.H();
      }

      var2.a((bdb)null);
      this.worker = new cJ();
      new Thread(this.worker).start();
      this.a(var3.replaceFirst("^(\\.)+", ""), var4);
      this.guiOpenedAt = System.currentTimeMillis();
   }

   public void a(String var1, int var2) {
      db.jE.reset();
      this.ip = var1;
      this.port = var2;
      f.info("Connecting to " + this.ip + ", " + this.port);
      if (this.worker != null) {
         this.worker.a(this, this.ip, this.port);
      }

      if (this.worker != null && this.worker.isDone()) {
         fJ var3 = new fJ(var1, var2);
         db.getInstance().getActiveModProfile().passEvent(var3);
         bdd var4 = bdd.a(this.worker.vf().replaceFirst("^(\\.)+", "") + ":" + this.worker.getPort());
         bdd var5 = bdd.a(this.worker.bAg().replaceFirst("^(\\.)+", "") + ":" + this.worker.bAh());
         this.ip = var4.a();
         this.port = var4.b();
         f.info("Worker done, connecting to " + this.ip + ", " + this.port);
         this.connecting = true;
         new awz$1(this, "Server Connector #" + a.incrementAndGet(), var5, var1, var2).start();
      }
   }

   @Override
   public void e() {
      if (this.g != null) {
         if (this.g.g()) {
            this.g.a();
         } else {
            this.g.l();
         }
      }

      if (this.screenError != null) {
         ave.A().a(this.screenError);
      }
   }

   @Override
   protected void a(char var1, int var2) {
   }

   @Override
   public void b() {
   }

   @Override
   protected void a(avs var1) {
   }

   public void cancel() {
      if (this.g != null) {
         this.g.a(new fa("Aborted"));
      }

      Wrapper var1 = Wrapper.getInstance();
      var1.premium = false;
      var1.currentPremiumConnection = null;
      var1.currentIp = null;
      var1.updateConnection(false);
      this.j.a(this.i);
   }

   public void setError(axh var1) {
      this.message = "Problem when connecting to server";
      this.screenError = var1;
   }

   public void setMessage(String var1) {
      this.message = var1;
   }

   @Override
   public void a(int var1, int var2, float var3) {
      StringBuilder var4 = new StringBuilder();
      int var5 = (int)((System.currentTimeMillis() - this.guiOpenedAt) / 333L % 4L);

      for (int var6 = 0; var6 < var5; var6++) {
         var4.append(".");
      }

      aOX var8 = ave.A().getLoadingScreenManager();
      String var7;
      if (this.message != null) {
         var7 = this.message;
      } else if (this.g == null) {
         var7 = LC.b("Connecting to server");
      } else {
         var7 = LC.b("Logging in to server");
      }

      var8.a((axu)this, var7 + var4, -1.0F, Pair.of(LC.b("Cancel"), var8.a(this)), ml.MULTIPLAYER_JOIN);
      super.a(var1, var2, var3);
   }

   public String getIP() {
      return this.ip;
   }

   public int getPort() {
      return this.port;
   }

   public boolean isConnecting() {
      return this.connecting;
   }

   static String access$000(awz var0) {
      return var0.ip;
   }

   static int access$100(awz var0) {
      return var0.port;
   }

   static ave access$200(awz var0) {
      return ave.A();
   }

   static ave access$300(awz var0) {
      return ave.A();
   }

   static axu access$400(awz var0) {
      return var0.screenError != null ? var0.screenError : (axu)var0;
   }

   static org.apache.logging.log4j.Logger access$500() {
      return f;
   }
}
