package net.badlion.a;
import mc.*;

import org.apache.http.client.methods.HttpUriRequest;

public class acs implements aco<ack> {
   @aBP
   private final acf sessionKey;
   private final int aVX;

   private acs(acf var1, int var2) {
      this.sessionKey = var1;
      this.aVX = var2;
   }

   public static acs a(acf var0, int var1) {
      return new acs(var0, var1);
   }

   public static acs b(acf var0) {
      return new acs(var0, -1);
   }

   public ack asT() {
      HttpUriRequest var1 = acc.a(this).f("key", this.sessionKey).build();
      acg var2 = acd.a(this, var1.getURI());
      return var2 == null ? new ack(false) : (ack)var2;
   }

   @Override
   public ace asP() {
      return ace.LOGOUT;
   }
}
