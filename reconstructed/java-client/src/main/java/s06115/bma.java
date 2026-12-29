package mc;
import java.awt.image.BufferedImage;
import java.io.File;
import java.util.concurrent.Future;
import java.util.concurrent.atomic.AtomicInteger;
import net.badlion.a.Ly;
import net.badlion.a.Mx;
import net.badlion.a.ad;
import net.badlion.a.cw;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class bma extends bme {
   public Boolean imageFound;
   public boolean pipeline;

   private static final Logger g = LogManager.getLogger();
   private static final AtomicInteger h = new AtomicInteger(0);
   public final File i;
   public final String j;
   public final bfm k;
   public BufferedImage l;
   private Future future;
   private Thread m;
   private boolean n;

   public bma(File var1, String var2, jy var3, bfm var4) {
      super(var3);
      this.i = var1;
      this.j = var2;
      this.k = var4;
   }

   private void g() {
      if (!this.n && this.l != null) {
         if (this.f != null) {
            this.c();
         }

         bml.a(super.b(), this.l);
         this.n = true;
         if (db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getAdvancedFpsBoost().getValue()) {
            Mx.Ok().bP(this.b());
         }
      }
   }

   @Override
   public int b() {
      this.g();
      return super.b();
   }

   public void a(BufferedImage var1) {
      this.l = var1;
      ad.a(this.k);
   }

   @Override
   public void a(bni var1) throws java.io.IOException {
      if (this.l == null && this.f != null) {
         super.a(var1);
      }

      if (this.m == null) {
         if (this.i != null && this.i.isFile() && this.future == null) {
            this.future = db.jp.l(new cw(this, Ly.b.SKIN_CACHE));
         } else {
            this.d();
         }
      }
   }

   public void d() {
      this.m = Ly.arM;
      db.jp.l(new cw(this, Ly.b.SKIN_IMAGE));
   }

   public Object getImageBuffer() {
      return null;
   }

}
