package net.badlion.a;
import mc.*;


import java.util.HashSet;
import java.util.Map.Entry;

class ajJ implements Runnable {
    final ajI bpY;
   ajJ(ajI var1) {
      this.bpY = var1;
   }

   @Override
   public void run() {
      long var1 = System.currentTimeMillis();
      HashSet var3 = new HashSet();

      for (Entry var5 : (Iterable<Entry>) ajI.a(this.bpY).entrySet()) {
         long var6 = ((ajH)var5.getValue()).end - var1;
         if (var6 < -120000L) {
            var3.add(var5.getKey());
         }
      }

      var3.removeAll(ajI.b(this.bpY));
      db.minecraft.q(new ajK(this, var3));
   }
}
