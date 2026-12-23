package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import java.io.ByteArrayInputStream;
import javax.imageio.ImageIO;
import org.apache.commons.codec.binary.Base64;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class yz extends zt {
   private static final Logger LOGGER = LogManager.getLogger(yz.class);
   private static final Jg Tt = new Jg(3.0F, yx.Tl);
   private static final Ji Tu = new Ji(10.0F);
   private static final aCN Tv = new aCN(-11513776);
   private String Tw = null;

   public yz(net.badlion.a.azb var1, boolean var2) {
      this.a(new JV(net.badlion.a.zw.b.COLUMN, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.FORCE, net.badlion.a.zw.d.FORCE));
      this.s(69.0F, 69.0F);
      this.P(100.0F);
      yA var3 = new yA(this, new gK(this.a(var1)), var1, var2);
      int var4 = var3.getLayer();
      var3.aH(var3.getLayer() + 1);
      var3.Ca().aH(var4);
      var3.Ca().d(() -> {
         boolean var3x = var3.tl() && var2;
         boolean var4x = var1.bni();
         boolean var5 = var1.bnh();
         return !var3x && !var4x && !var5 ? null : Tv;
      });
      var3.p(68.0F, 68.0F);
      var3.a(Tu);
      var3.a(new Jg(false));
      var3.Ca().bU("transparent-icon-button-btn-icon");
      var3.Ca().a(new Ji(4.0F));
      var3.Ca().p(54.0F, 54.0F);
      var3.Ca().O(7.5F);
      var3.Ca().R(1.5F);
      var3.Ca().nx();
      var3.nx();
      if (var2) {
         var3.y(new II(LC.b("Click to Ban {0}", var1.bnE().get().getUsername())));
         var3.f(() -> db.getInstance().fI().c(new yG(var1), true));
      }

      this.y(var3);
      this.y(
         new zt()
            .a(new JV(net.badlion.a.zw.b.ROW, net.badlion.a.zw.c.FLEX_START, net.badlion.a.zw.d.FORCE, net.badlion.a.zw.d.FORCE))
            .a(Ks.a.CENTER)
            .h(68.0F, 50.0F, 68.0F, 50.0F)
            .O(4.0F)
            .y((zu<?>)new yB(this, var1.bnE().get().getUsername()).bT("voice-text-content-style").a(Ks.a.CENTER).od())
      );
   }

   private String a(net.badlion.a.azb var1) {
      String var2 = gP.uA.nz();
      if (!var1.bnE().isPresent()) {
         LOGGER.info("No peer data for {} {}", var1.getHandle(), var1.bnD());
         return var2;
      } else {
         try {
            byte[] var3 = Base64.decodeBase64(var1.bnE().get().bnL());
            BufferedImage var4 = ImageIO.read(new ByteArrayInputStream(var3));
            if (var4 != null) {
               net.badlion.clientcommon.util.j var5 = db.jl;
               this.Tw = var2 = "voice_user_icon" + var1.bnD();
               if (!var5.isRegistered(var2)) {
                  var5.e(var2, var4);
               }
            }
         } catch (Exception var6) {
            LOGGER.error("Failed to load user skin head {}", var1.toString(), var6);
         }

         return var2;
      }
   }

   @Override
   public void nQ() {
      if (this.Tw != null) {
         db.jl.mg(this.Tw);
         this.Tw = null;
      }

      super.nQ();
   }
}
