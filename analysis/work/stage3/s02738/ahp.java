package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Set;

public class ahp implements ahD {
   private long time;
   private final Map<ahL, Object> properties = new HashMap<>();

   public ahp(long var1) {
      this.time = var1;
   }

   @Override
   public long getTime() {
      return this.time;
   }

   @Override
   public void setTime(long var1) {
      throw new IllegalStateException("Keyframes can not have their time set after they have been created!");
   }

   @Override
   public <T> aim<T> d(ahL<T> var1) {
      return this.properties.containsKey(var1) ? aim.F((T)this.properties.get(var1)) : aim.aCm();
   }

   @Override
   public <T> void b(ahL<T> var1, T var2) {
      this.properties.put(var1, var2);
   }

   @Override
   public void e(ahL var1) {
      this.properties.remove(var1);
   }

   @Override
   public Set<ahL> aAV() {
      return Collections.unmodifiableSet(this.properties.keySet());
   }
}
