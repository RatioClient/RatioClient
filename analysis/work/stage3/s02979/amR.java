package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableInt;

public class amR {
   public static final long bzc = 5000L;
   private final MutableInt renderStringId = new MutableInt(-1);
   private final String displayName;
   private final VN bzd;
   private int amount;
   private long timestamp;

   public amR(String var1, VN var2, int var3) {
      this.displayName = var1;
      this.bzd = var2;
      this.amount = var3;
      this.timestamp = System.currentTimeMillis();
   }

   public void add(int var1) {
      this.amount += var1;
      if (this.amount == 0) {
         this.timestamp -= 5000L;
      } else {
         this.timestamp = System.currentTimeMillis();
      }
   }

   public String getDisplayName() {
      return this.displayName;
   }

   public VN aOx() {
      return this.bzd;
   }

   public int aOy() {
      return this.amount;
   }

   public long aOz() {
      return System.currentTimeMillis() - this.timestamp;
   }

   public MutableInt getRenderStringId() {
      return this.renderStringId;
   }
}
