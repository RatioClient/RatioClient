package net.badlion.a;
import mc.*;


import java.math.BigInteger;
import java.nio.charset.StandardCharsets;
import java.security.MessageDigest;
import java.security.NoSuchAlgorithmException;
import java.security.SecureRandom;

public class adP {
   private static final SecureRandom aXb = new SecureRandom();

   public static String aut() {
      return new BigInteger(130, aXb).toString(32);
   }

   public static String fF(String var0) {
      try {
         byte[] var1 = x(var0, "SHA-1");
         return new BigInteger(var1).toString(16);
      } catch (NoSuchAlgorithmException var2) {
         throw new IllegalArgumentException(var2);
      }
   }

   private static byte[] x(String var0, String var1) throws NoSuchAlgorithmException {
      MessageDigest var2 = MessageDigest.getInstance(var1);
      byte[] var3 = var0.getBytes(StandardCharsets.UTF_8);
      return var2.digest(var3);
   }
}
