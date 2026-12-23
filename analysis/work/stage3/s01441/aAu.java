package net.badlion.a;
import mc.*;

import java.util.EnumMap;
import java.util.Map;

public class aAu {
   private static final int cqx = 20;
   private final Map<Wa.a, aAH> cqy = new EnumMap<>(Wa.a.class);
   private volatile boolean completed = false;
   private int cqz;

   public boolean c(Wa.a var1) {
      return this.cqy.containsKey(var1);
   }

   public aAH d(Wa.a var1) {
      return this.cqy.get(var1);
   }

   public aAH e(Wa.a var1) {
      aAH var2 = new aAH();
      this.cqy.put(var1, var2);
      return var2;
   }

   public boolean isCompleted() {
      return this.completed;
   }

   public void finish() {
      this.completed = true;
   }

   public boolean bpk() {
      return this.cqz > 400;
   }

   public boolean bpl() {
      this.cqz++;
      return this.bpk();
   }

   public void bpm() {
      this.cqz = 0;
   }

   public void clearIdentifiers() {
      for (Wa.a var4 : Wa.a.BODY_PARTS) {
         aAH var5 = this.d(var4);
         if (var5 != null) {
            var5.clearIdentifiers();
         }
      }
   }
}
