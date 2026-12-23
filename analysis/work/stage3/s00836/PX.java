package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class PX implements Iterable<PY> {
   private static final Logger LOGGER = LogManager.getLogger(PX.class);
   private final Map<Integer, PY> aHa = new HashMap<>();
   private final List<PW> aHb = new ArrayList<>();

   public void b(PY var1) {
      var1.cz(this.aHa.size());
      this.aHa.put(var1.getId(), var1);
   }

   @NotNull
   @Override
   public Iterator<PY> iterator() {
      return this.aHa.values().iterator();
   }

   public <T> T a(int var1, Class<T> var2) {
      PY var3 = this.aHa.get(var1);
      if (!var2.isInstance(var3)) {
         LOGGER.warn("BuildableGuiElement with id {} and type {} doesn't have a valid parent in element list", var1, var2.getSimpleName());
         return null;
      } else {
         return (T)this.aHa.get(var1);
      }
   }

   public PY cy(int var1) {
      return this.aHa.get(var1);
   }

   public <T extends PY> void a(Class<T> var1, net.badlion.clientcommon.util.ac<T> var2) {
      for (PY var4 : this) {
         if (var1.isInstance(var4)) {
            var2.accept(var4);
         }
      }
   }

   public PY Tt() {
      return this.aHa.size() == 0 ? null : this.aHa.get(this.aHa.size() - 1);
   }

   public void b(PW var1) {
      this.aHb.add(var1);
   }

   public void d(net.badlion.clientcommon.util.ac<PW> var1) {
      for (PW var3 : this.aHb) {
         var1.accept(var3);
      }
   }
}
