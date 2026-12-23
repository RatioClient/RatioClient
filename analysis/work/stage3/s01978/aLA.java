package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.opengl.GL11;

public class aLA {
   private static final Logger LOGGER = LogManager.getLogger(aLA.class);
   private final Map<WJ, aLB> cNB = new HashMap<>();
   private boolean cNC = false;

   public int b(WJ var1, int var2) {
      if (this.cNB.isEmpty()) {
         return var2;
      } else {
         aLB var3 = this.cNB.get(var1);
         return var3 == null ? var2 : var3.bFE();
      }
   }

   public void bFz() {
      if (!this.cNC) {
         for (aLB var2 : this.cNB.values()) {
            var2.bex();
         }
      }
   }

   public void bFA() {
      this.cNC = true;

      for (Entry var2 : this.cNB.entrySet()) {
         aLB var3 = (aLB)var2.getValue();
         GL11.glDeleteTextures(var3.bFE());
      }

      this.cNB.clear();
      LOGGER.info("Updating custom animations properties");
      if (aKC.bEy() && db.getInstance().fK().q("ofAnimatedTextures", true)) {
         for (aMb.a var8 : aMb.a("anim", true, null)) {
            aLB var4 = aMb.a(var8, aLB.class);
            if (var4 != null) {
               WJ var5 = var4.bFD().get();
               if (var5 != null && var4.init()) {
                  this.cNB.put(var5, var4);
               }
            }
         }
      }

      LOGGER.info("Loaded {} custom animations properties", this.cNB.size());
   }
}
