package net.badlion.a;
import mc.*;

import java.util.Objects;
import org.apache.commons.lang3.mutable.MutableLong;

public abstract class agS {
   public final MutableLong start = new MutableLong();
   public final MutableLong end = new MutableLong();
   protected final aCN effectFrameColor = new aCN(-23296);

   public agS(long var1, long var3) {
      this.start.setValue(var1);
      this.end.setValue(var3);
   }

   public abstract zu<?> getSettings(boolean var1);

   public abstract void applyEffect(long var1);

   protected boolean isNotInRange(long var1) {
      return var1 < this.start.longValue() || var1 > this.end.longValue();
   }

   protected aCN getColor() {
      return this.effectFrameColor;
   }

   public void deserialize(String var1) {
   }

   public String getEffectSettings() {
      return "";
   }

   public String getClassName() {
      return this.getClass().getName();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         agS var2 = (agS)var1;
         return Objects.equals(this.start, var2.start) && Objects.equals(this.end, var2.end) && Objects.equals(this.effectFrameColor, var2.effectFrameColor);
      } else {
         return false;
      }
   }

   @Override
   public int hashCode() {
      return Objects.hash(this.start, this.end, this.effectFrameColor);
   }
}
