package net.badlion.a;
import mc.*;

import com.google.common.collect.Queues;
import java.util.Queue;

public class acB {
   private static final String PREFIX = "&6A&eT &8> &7";
   private final Queue<String> aWh = Queues.newConcurrentLinkedQueue();
   private final Queue<String> aWi = Queues.newConcurrentLinkedQueue();

   public acw k(String var1, Object... var2) {
      return this.b(true, var1, var2);
   }

   public acw b(boolean var1, String var2, Object... var3) {
      return acw.a(var1, var2, var3);
   }

   public acx fv(String var1) {
      return new acx(this, var1);
   }

   public void m(String var1, Object... var2) {
      this.n(this.ab(var1), var2);
   }

   public String ab(String var1) {
      return aaN.aTI.ab(var1);
   }

   public void n(String var1, Object... var2) {
      this.o("&6A&eT &8> &7" + var1, var2);
   }

   public void a(String var1, String var2, String var3, Object... var4) {
      adI.f(net.badlion.clientcommon.util.cm.q("&6A&eT &8> &7" + var1, var4), var2, net.badlion.clientcommon.util.cm.format(var3));
   }

   public void asZ() {
      this.o("&6&m&l----------------------------------");
   }

   public void o(String var1, Object... var2) {
      var1 = net.badlion.clientcommon.util.cm.q(var1, var2);
      if (this.atc()) {
         this.ata();
         adI.f(net.badlion.clientcommon.util.ab.mr(var1));
      } else {
         this.aWh.add(var1);
         aaN.LOGGER.info("Queued chat message: " + var1);
      }
   }

   public void fw(String var1) {
      if (var1 != null) {
         if (this.atc()) {
            this.ata();
            db.minecraft.UP().dP(var1);
         } else {
            this.aWi.add(var1);
            aaN.LOGGER.info("Queued command: " + var1);
         }
      }
   }

   public void ata() {
      if (this.atc()) {
         while (!this.aWh.isEmpty()) {
            this.o(this.aWh.poll());
         }

         while (!this.aWi.isEmpty()) {
            this.fw(this.aWi.poll());
         }
      }
   }

   public void atb() {
      this.aWh.clear();
      this.aWi.clear();
   }

   private boolean atc() {
      return db.minecraft.UP() != null;
   }
}
