package net.badlion.a;
import mc.*;

public class TV<D extends TV.b> {
   public static final TV.b aKA = new TV.b();
   public final TV.c aKB;
   public final D aKC;

   TV(TV.c var1, D var2) {
      this.aKB = var1;
      this.aKC = (D)var2;
   }

   public static class a extends TV.b {
      public final PY[] aGO;

      public a(PY... var1) {
         this.aGO = var1;
      }
   }

   public static class b {
   }

   public static enum c {
      REMOVE,
      INSERT,
      REPLACE,
      INSERT_BEFORE,
      INSERT_AFTER;
   }
}
