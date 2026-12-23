package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;

public class auD {
   JsonElement[] chY;

   public auD(JsonElement[] var1) {
      this.chY = var1;
   }

   public int getInt(int var1) {
      return this.chY[var1].getAsInt();
   }

   public int c(Enum<?> var1) {
      return this.getInt(var1.ordinal());
   }

   public float getFloat(int var1) {
      return this.chY[var1].getAsFloat();
   }

   public float d(Enum<?> var1) {
      return this.getFloat(var1.ordinal());
   }

   public Number e(Enum<?> var1) {
      return this.chY[var1.ordinal()].getAsNumber();
   }
}
