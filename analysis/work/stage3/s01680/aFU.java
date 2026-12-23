package net.badlion.a;
import mc.*;

@aBN
public class aFU {
   private long id;
   private aFU.a type;

   public aFU(long var1, aFU.a var3) {
      this.id = var1;
      this.type = var3;
   }

   public static enum a {
      VIEW,
      DOWNLOAD,
      LIKE,
      UNLIKE;
   }
}
