package net.badlion.clientcommon.util;
import mc.*;


import java.awt.image.BufferedImage;
import java.io.BufferedReader;
import java.io.BufferedWriter;
import java.io.Closeable;
import java.io.File;
import java.io.FileInputStream;
import java.io.FileNotFoundException;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.InputStream;
import java.io.InputStreamReader;
import java.io.OutputStream;
import java.io.OutputStreamWriter;
import java.io.Reader;
import java.io.Writer;
import java.net.URL;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.Path;
import java.security.AccessController;
import java.security.KeyManagementException;
import java.security.KeyStore;
import java.security.KeyStoreException;
import java.security.NoSuchAlgorithmException;
import java.security.NoSuchProviderException;
import java.security.PrivilegedAction;
import java.security.Security;
import java.security.cert.CertificateException;
import java.security.cert.CertificateFactory;
import java.security.cert.X509Certificate;
import javax.imageio.ImageIO;
import javax.net.ssl.SSLContext;
import javax.net.ssl.TrustManager;
import javax.net.ssl.TrustManagerFactory;
import org.apache.commons.io.input.BoundedInputStream;
import org.apache.http.client.methods.CloseableHttpResponse;
import org.apache.http.client.methods.HttpGet;
import org.apache.http.conn.ssl.SSLConnectionSocketFactory;
import org.apache.http.impl.client.CloseableHttpClient;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class x {
   private static final Logger LOGGER = LogManager.getLogger(x.class);
   private static final aY<CloseableHttpClient> cDr = new y();
   private static final int BUFFER_SIZE = 8192;
   private static final ClassLoader cDs = x.class.getClassLoader();
   private static final String[] cDt = new String[]{"blc/certs/ISRGRootX2.crt"};

   public static BufferedWriter a(Writer var0, int var1) {
      return var0 instanceof BufferedWriter ? (BufferedWriter)var0 : new BufferedWriter(var0, var1);
   }

   public static BufferedWriter a(Writer var0) {
      return a(var0, 8192);
   }

   public static BufferedWriter b(OutputStream var0, int var1) {
      return new BufferedWriter(new OutputStreamWriter(var0, StandardCharsets.UTF_8), var1);
   }

   public static BufferedWriter a(OutputStream var0) {
      return b(var0, 8192);
   }

   public static BufferedWriter a(File var0, int var1) throws FileNotFoundException {
      return b(new FileOutputStream(var0), var1);
   }

   public static BufferedWriter v(File var0) throws FileNotFoundException {
      return a(var0, 8192);
   }

   public static BufferedReader a(Reader var0, int var1) {
      return var0 instanceof BufferedReader ? (BufferedReader)var0 : new BufferedReader(var0, var1);
   }

   public static BufferedReader e(Reader var0) {
      return a(var0, 8192);
   }

   public static BufferedReader a(InputStream var0, int var1) {
      return new BufferedReader(new InputStreamReader(var0, StandardCharsets.UTF_8), var1);
   }

   public static BufferedReader j(InputStream var0) {
      return a(var0, 8192);
   }

   public static BufferedReader b(File var0, int var1) throws FileNotFoundException {
      return a(new FileInputStream(var0), var1);
   }

   public static BufferedReader w(File var0) throws FileNotFoundException {
      return b(var0, 8192);
   }

   public static BufferedReader a(File var0, long var1) throws FileNotFoundException {
      return a(new FileInputStream(var0), var1);
   }

   public static BufferedReader a(InputStream var0, long var1) {
      return a(var0, 8192, var1);
   }

   public static BufferedReader a(InputStream var0, int var1, long var2) {
      return new BufferedReader(new InputStreamReader(new BoundedInputStream(var0, var2), StandardCharsets.UTF_8), var1);
   }

   public static long b(InputStream var0, OutputStream var1) throws IOException {
      byte[] var2 = new byte[8192];
      long var3 = 0L;

      int var5;
      while ((var5 = var0.read(var2)) != -1) {
         var1.write(var2, 0, var5);
         var3 += var5;
      }

      return var3;
   }

   public static long a(InputStream var0, Path var1) throws IOException {
      long var4;
      try (OutputStream var2 = Files.newOutputStream(var1)) {
         var4 = b(var0, var2);
      }

      return var4;
   }

   public static long a(InputStream var0, File var1) throws IOException {
      return a(var0, var1.toPath());
   }

   public static void M(Object var0) {
      if (var0 instanceof Closeable) {
         try {
            ((Closeable)var0).close();
         } catch (IOException var2) {
         }
      }
   }

   public static CloseableHttpClient bAs() {
      return cDr.get();
   }

   public static long x(File var0) throws IOException {
      Path var1 = var0.exists() ? var0.toPath() : new File(".").toPath();
      return Files.getFileStore(var1).getUsableSpace() / 1024L;
   }

   public static URL getResource(String var0) {
      if (var0.isEmpty()) {
         return null;
      } else {
         var0 = ml(var0);
         return cDs.getResource(var0);
      }
   }

   public static InputStream getResourceAsStream(String var0) {
      if (var0.isEmpty()) {
         return null;
      } else {
         var0 = ml(var0);
         URL var1 = cDs.getResource(var0);
         return var1 != null ? a(var1) : null;
      }
   }

   public static InputStream a(URL var0) {
      try {
         return var0.openStream();
      } catch (IOException var2) {
         LOGGER.error("Could not open resource {}", var0, var2);
         return null;
      }
   }

   public static boolean mk(String var0) {
      return getResource(var0) != null;
   }

   public static InputStream ae(String var0, String var1) {
      return getResourceAsStream("assets/" + var0 + "/" + var1);
   }

   private static String ml(String var0) {
      return var0.charAt(0) == '/' ? var0.substring(1) : var0;
   }

   private static SSLConnectionSocketFactory bAt() {
      try {
         String var0 = AccessController.doPrivileged((PrivilegedAction<String>)(() -> Security.getProperty("javax.net.ssl.keyStoreType")));
         if (var0 == null) {
            var0 = KeyStore.getDefaultType();
         }

         String var1 = AccessController.doPrivileged((PrivilegedAction<String>)(() -> Security.getProperty("javax.net.ssl.keyStore")));
         if (var1 == null) {
            String var2 = System.getProperty("java.home");
            var1 = var2 + File.separator + "lib" + File.separator + "security" + File.separator + "cacerts";
         }

         String var39 = AccessController.doPrivileged((PrivilegedAction<String>)(() -> Security.getProperty("javax.net.ssl.keyStorePassword")));
         if (var39 == null) {
            var39 = "changeit";
         }

         String var3 = AccessController.doPrivileged((PrivilegedAction<String>)(() -> Security.getProperty("javax.net.ssl.keyStoreProvider")));
         KeyStore var4;
         if (var3 != null) {
            var4 = KeyStore.getInstance(var0, var3);
         } else {
            var4 = KeyStore.getInstance(var0);
         }

         try (FileInputStream var5 = new FileInputStream(var1)) {
            var4.load(var5, var39.toCharArray());
         }

         CertificateFactory var40 = CertificateFactory.getInstance("X.509");

         for (String var9 : cDt) {
            try (InputStream var10 = getResourceAsStream(var9)) {
               X509Certificate var12 = (X509Certificate)var40.generateCertificate(var10);
               var4.setCertificateEntry(var12.getSubjectX500Principal().getName(), var12);
            }
         }

         TrustManagerFactory var42 = TrustManagerFactory.getInstance("X.509");
         var42.init(var4);
         TrustManager[] var43 = var42.getTrustManagers();
         SSLContext var44 = SSLContext.getInstance("TLS");
         var44.init(null, var43, null);
         return new SSLConnectionSocketFactory(var44);
      } catch (NoSuchAlgorithmException | KeyStoreException | IOException | KeyManagementException | NoSuchProviderException | CertificateException var38) {
         LOGGER.error("Failed to create custom certificate factory", var38);
         return null;
      }
   }
   static SSLConnectionSocketFactory bAy() {
      return bAt();
   }


   public static BufferedImage b(URL var0) throws IOException {
      CloseableHttpResponse var1 = bAs().execute(new HttpGet(var0.toExternalForm()));
      Throwable var2 = null;

      BufferedImage var3;
      try {
         var3 = ImageIO.read(var1.getEntity().getContent());
      } catch (Throwable var12) {
         var2 = var12;
         throw var12;
      } finally {
         if (var1 != null) {
            if (var2 != null) {
               try {
                  var1.close();
               } catch (Throwable var11) {
                  var2.addSuppressed(var11);
               }
            } else {
               var1.close();
            }
         }
      }

      return var3;
   }
}
