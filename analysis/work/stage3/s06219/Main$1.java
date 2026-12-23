package net.minecraft.client.main;
import mc.*;

import java.net.Authenticator;
import java.net.PasswordAuthentication;

final class Main$1 extends Authenticator {
   Main$1(String var1, String var2) {
      this.val$s1 = var1;
      this.val$s2 = var2;
   }

   @Override
   protected PasswordAuthentication getPasswordAuthentication() {
      return new PasswordAuthentication(this.val$s1, this.val$s2.toCharArray());
   }
}
