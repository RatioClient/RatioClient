package net.badlion.a;
import mc.*;

public class aPm implements VD {
   private bgg cVd;

   public aPm(bgg var1) {
      this.cVd = var1;
   }

   @Override
   public int[] acO() {
      return this.cVd.a();
   }

   @Override
   public Xe acP() {
      return Xe.fromMinecraftFacing(this.cVd.d());
   }

   @Override
   public String acQ() {
      return null;
   }

   @Override
   public Object acR() {
      return this.cVd;
   }
}
