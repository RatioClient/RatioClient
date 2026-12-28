package net.badlion.a;
import mc.*;


import java.util.Collections;
import java.util.List;

public class acm extends acg {
   @aBP
   private List<acm.a> tips;

   public acm() {
   }

   public acm(boolean var1) {
      super(var1);
   }

   private acm(List<acm.a> var1) {
      this.tips = var1;
   }

   public static acm asK() {
      return new acm(Collections.singletonList(new acm.a("all", null, null)));
   }

   public List<acm.a> asL() {
      return this.tips;
   }

   @Override
   public ace asD() {
      return ace.TIP;
   }

   @aBN
   public static class a {
      private String gamemode;
      private String username;

      private a() {
      }

      private a(String var1, String var2) {
         this.gamemode = var1;
         this.username = var2;
      }

      a(String var1, String var2, acn var3) {
         this(var1, var2);
      }

      public String asM() {
         return this.gamemode;
      }

      public String getUsername() {
         return this.username != null ? this.username : "";
      }

      public String asN() {
         return "/tip " + this.toString();
      }

      @Override
      public String toString() {
         return (this.username != null && !this.username.isEmpty() ? this.username + " " : "") + this.gamemode;
      }
   }
}
