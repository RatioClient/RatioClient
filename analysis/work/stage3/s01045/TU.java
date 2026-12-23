package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class TU {
   private static final Logger LOGGER = LogManager.getLogger(TU.class);
   private final List<TS> aKy = new ArrayList<>();
   private final TT aKz;

   public TU(TT var1) {
      this.aKz = var1;
   }

   public void a(TS var1) {
      this.aKy.add(var1);
   }

   public void j(Wr var1) {
      try {
         TW var2 = this.aKz.i(var1);

         for (TS var4 : this.aKy) {
            var4.a(var2);
         }

         this.aKz.a(var2, var1);
      } catch (Exception var5) {
         LOGGER.throwing(var5);
      }
   }
}
