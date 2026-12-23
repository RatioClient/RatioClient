package net.badlion.a;
import mc.*;

import org.apache.http.client.methods.HttpUriRequest;

public class acu implements aco<acm> {
   @aBP
   private final acf sessionKey;

   private acu(acf var1) {
      this.sessionKey = var1;
   }

   public static acu c(acf var0) {
      return new acu(var0);
   }

   public acm asW() {
      HttpUriRequest var1 = acc.a(this).f("key", this.sessionKey).build();
      acg var2 = acd.a(this, var1.getURI());
      return var2 == null ? acm.asK() : (acm)var2;
   }

   @Override
   public ace asP() {
      return ace.TIP;
   }
}
