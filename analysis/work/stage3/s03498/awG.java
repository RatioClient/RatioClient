package net.badlion.a;
import mc.*;

public class awG extends Exception {
   public awG(String var1, Throwable var2) {
      super(var1, var2);
   }

   public awG(UT var1, Throwable var2) {
      super(String.valueOf(var1), var2);
   }

   public awG(UI var1, Throwable var2) {
      super(String.valueOf(var1), var2);
   }
}
