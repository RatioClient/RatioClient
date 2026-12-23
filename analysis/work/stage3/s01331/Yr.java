package net.badlion.a;
import mc.*;

import java.util.Collection;
import java.util.concurrent.Phaser;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public final class Yr {
   private static final Logger LOGGER = LogManager.getLogger(Yr.class);
   private final Phaser aRf = new Phaser(1);
   private final gj aRg;

   public Yr(gj var1) {
      this.aRg = var1;
   }

   public void a(gn var1) {
      this.aRg.a(var1);
   }

   public void f(Collection<gn> var1) {
      this.aRg.f(var1);
   }

   public void a(gn... var1) {
      if (var1.length == 0) {
         if (LOGGER.isDebugEnabled()) {
            LOGGER.debug("Attempt to register an empty array of keybinds", new Exception("Stack trace"));
         }
      } else {
         this.aRg.a(var1);
      }
   }

   public void a(gn var1, gn var2) {
      gj var3 = this.aRg;
      var3.a(var1);
      var3.a(var2);
   }

   public void anA() {
      this.aRf.register();
   }

   public void anB() {
      this.aRf.arriveAndDeregister();
   }

   public void anC() {
      this.aRf.arriveAndAwaitAdvance();
      this.aRg.mc();
   }
}
