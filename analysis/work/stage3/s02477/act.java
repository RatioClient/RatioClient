package net.badlion.a;
import mc.*;

import org.apache.http.client.methods.HttpUriRequest;

public class act implements aco<acl> {
   @aBP
   private final adQ version = aaN.aTx;

   private act() {
   }

   public static act asU() {
      return new act();
   }

   public acl asV() {
      HttpUriRequest var1 = acc.a(this).f("v", this.version.get()).build();
      acg var2 = acd.a(this, var1.getURI());
      return var2 == null ? new acl(false) : (acl)var2;
   }

   @Override
   public ace asP() {
      return ace.SETTINGS;
   }
}
