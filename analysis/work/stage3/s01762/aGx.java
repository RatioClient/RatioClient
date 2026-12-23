package net.badlion.a;
import mc.*;

import java.util.Map;

@aBN
public class aGx {
   private final aGx.a reply;
   private final boolean keepAlive;

   public aGx(aGx.a var1, boolean var2) {
      this.reply = var1;
      this.keepAlive = var2;
   }

   public static class a {
      private final Map<String, aGx.a.aR> uuidToState;

      public a(Map<String, aGx.a.aR> var1) {
         this.uuidToState = var1;
      }

      public static class aR {
         private final int state;
         private final String name;
         private final int czB;
         private final boolean playing;
         private final boolean favorite;

         public aR(int var1, String var2, int var3, boolean var4, boolean var5) {
            this.state = var1;
            this.name = var2;
            this.czB = var3;
            this.playing = var4;
            this.favorite = var5;
         }
      }
   }
}
