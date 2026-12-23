package net.badlion.a;
import mc.*;

public class agU implements agT {
   private final agS Oh;
   private final boolean bel;

   public agU(agS var1, boolean var2) {
      this.Oh = var1;
      this.bel = var2;
   }

   @Override
   public long getTime() {
      return this.bel ? this.Oh.start.longValue() : this.Oh.end.longValue();
   }

   @Override
   public void setTime(long var1) {
      if (this.bel) {
         this.Oh.start.setValue(var1);
      } else {
         this.Oh.end.setValue(var1);
      }
   }

   @Override
   public agS aAB() {
      return this.Oh;
   }

   @Override
   public aCN getColor() {
      return this.Oh.getColor();
   }
}
