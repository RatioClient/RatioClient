package net.badlion.a;
import mc.*;

public class auW implements Comparable<auW> {
   private final Vg cii;
   private long timestamp;
   private int count;

   public auW(auW var1) {
      this(var1.biO(), var1.getCount());
   }

   public auW(Vg var1) {
      this(var1, var1.getStackSize());
   }

   public auW(Vg var1, int var2) {
      this.cii = var1.aaL();
      this.count = var2;
   }

   public Vg biO() {
      return this.cii;
   }

   public long getTimestamp() {
      return this.timestamp;
   }

   public void ao(long var1) {
      this.timestamp = var1;
   }

   public int getCount() {
      return this.count;
   }

   public void hm(int var1) {
      this.count = var1;
   }

   public int a(auW var1) {
      int var2 = this.cii.kC().aap() - var1.cii.kC().aap();
      if (var2 != 0) {
         return var2;
      } else {
         var2 = this.cii.aaI() - var1.cii.aaI();
         if (var2 != 0 && !this.cii.aaT()) {
            return var2;
         } else {
            var2 = this.biO().getDisplayName().compareTo(var1.cii.getDisplayName());
            return var2 != 0 ? var2 : Integer.signum(this.getCount()) - Integer.signum(var1.getCount());
         }
      }
   }
}
