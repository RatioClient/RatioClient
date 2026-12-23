package net.badlion.a;
import mc.*;

public interface WE {
   boolean aib();

   boolean aic();

   boolean aid();

   boolean aie();

   boolean aif();

   void aig();

   boolean aih();

   boolean aii();

   WE.a aij();

   boolean aik();

   int ail();

   default boolean aim() {
      return this.aie() || this.aih();
   }

   public static enum a {
      ALL,
      DECREASED,
      MINIMAL;

      public static final WE.a[] VALUES = values();
   }
}
