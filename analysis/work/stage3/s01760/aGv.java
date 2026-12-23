package net.badlion.a;
import mc.*;

import java.util.Map;

@aBN
public class aGv {
   private final Map<String, aGv.a> uuidToState;
   private final aGv.b user;

   public aGv(Map<String, aGv.a> var1, aGv.b var2) {
      this.uuidToState = var1;
      this.user = var2;
   }

   public static class a {
      private final int state;
      private final String name;
      private final int czB;
      private final boolean playing;
      private final boolean favorite;
      private final String server;

      public a(int var1, String var2, int var3, boolean var4, boolean var5, String var6) {
         this.state = var1;
         this.name = var2;
         this.czB = var3;
         this.playing = var4;
         this.favorite = var5;
         this.server = var6;
      }
   }

   public static class b {
      private final String username;
      private final int czB;
      private final int czC;

      public b(String var1, int var2, int var3) {
         this.username = var1;
         this.czB = var2;
         this.czC = var3;
      }

      public b() {
         this.username = "";
         this.czB = 4;
         this.czC = 0;
      }
   }
}
