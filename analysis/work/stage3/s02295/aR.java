package net.badlion.a;
import mc.*;

import mc.io.netty.channel.ChannelHandler;
import mc.io.netty.channel.embedded.EmbeddedChannel;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aR extends ahV {
   private static final Logger LOGGER = LogManager.getLogger(aR.class);
   private EmbeddedChannel fk;

   public aR(afR var1) {
      this.jC = var1;
   }

   @Override
   public void dQ() {
      LOGGER.info("Start world called: open: {}", this.bga);
      if (!this.bga) {
         ek var1 = new ek(fg.b);
         var1.a(new bcx(var1, ave.A(), null));
         this.fk = new EmbeddedChannel(new ChannelHandler[]{var1});
         this.fk.pipeline().fireChannelActive();
         this.bga = true;
         this.bgb = false;
      }
   }

   @Override
   public void dR() {
      LOGGER.info("End world called: open: {}", this.bga);
      if (this.bga) {
         this.bgf.clear();
         this.fk.close();
         if (ave.A().f != null) {
            ave.A().f.H();
         }

         ave.A().a(null);
         this.p(1.0F);
         ave.A().a(new aPT(yQ.Aj()));
         this.bga = false;
         LOGGER.info("End world finished");
      }
   }

   @Override
   public void dS() {
      LOGGER.info("restart world called: open: {}", this.bga);
      this.fk.close();
      this.bga = false;
      ave.A().o();
      ave.A().a(null);
      ave.A().a(new ct());
      ave.A().clearScheduledTasks();
      this.dQ();
      ave.A().getLoadingScreenManager().abJ();
   }

   @Override
   public void b(afZ var1) {
      Object var2 = ((aN)var1).dD();
      if (var2 instanceof gt) {
         gt var3 = (gt)var2;
         var2 = new gt(-100, var3.c(), var3.b(), var3.d(), var3.e(), var3.f(), var3.g(), var3.h());
      }

      if (var2 instanceof fi) {
         if (this.bgb) {
            return;
         }

         this.bgb = true;
      }

      if (var2 instanceof he) {
         this.bgb = false;
      }

      if (!(var2 instanceof hp)) {
         if (!(var2 instanceof gc) && !(var2 instanceof ga) && !(var2 instanceof gb) && !(var2 instanceof gf) && !(var2 instanceof gd) && !(var2 instanceof ge)
            )
          {
            this.fk.writeInbound(new Object[]{var2});
         }
      }
   }

   @Override
   public void p(float var1) {
      ave.A().getTimer().d = var1;
   }
}
