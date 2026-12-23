package net.badlion.a;
import mc.*;

@aBN
public class aDh {
   private aDh.a hand = aDh.a.RIGHT;

   public aDh.a bua() {
      return this.hand;
   }

   public void a(aDh.a var1) {
      this.hand = var1;
   }

   public static enum a {
      LEFT(LC.cW("Left")),
      RIGHT(LC.cW("Right"));

      private final String name;

      private a(String var3) {
         this.name = var3;
      }

      public String getName() {
         return LC.translate(this.name);
      }
   }
}
