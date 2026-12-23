package net.badlion.a;
import mc.*;

import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class aMd {
   private static final Logger LOGGER = LogManager.getLogger(aMd.class);
   private aMb.a cQe;
   private final Map<String, aMe<?>> cQf = new HashMap<>();

   protected abstract void bEC();

   protected final <V> void a(String var1, aMe<V> var2, aMo<V> var3) {
      if (var3 == aMp.cQA) {
         var1 = "nbt.";
      }

      this.cQf.put(var1, var2);
      var2.cQi = var3;
   }

   public <T extends aMd> T c(aMb.a var1) {
      this.cQe = var1;
      return (T)this;
   }

   protected void bGm() {
      if (this.cQe == null) {
         throw new IllegalStateException("Can't load wrapper fields before setting the parent properties!");
      } else {
         for (Entry var2 : this.cQf.entrySet()) {
            String var3 = (String)var2.getKey();
            aMe var4 = (aMe)var2.getValue();
            Map var5 = this.cQe.getProperties();
            String var6 = (String)var5.get(var3);

            try {
               if (var3.endsWith(".")) {
                  var6 = var3;
               } else if (!var5.containsKey(var3)) {
                  continue;
               }

               var4.j(var6, this.cQe);
            } catch (Exception var9) {
               String var8 = String.format(
                  "Error while parsing Optifine properties '%s' value '%s' (%s)",
                  this.cQe.bGp() + this.cQe.getFileName(),
                  var3,
                  var6 == null ? "value doesn't exist" : "invalid value '" + var6 + "'"
               );
               LOGGER.error(var8, var9);
            }
         }
      }
   }

   public Map<String, aMe<?>> bGq() {
      return this.cQf;
   }

   public final aMb.a bGr() {
      return this.cQe;
   }
}
