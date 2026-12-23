package net.badlion.clientcommon.util;
import mc.*;

import com.google.common.base.Joiner;
import java.io.BufferedReader;
import java.io.File;
import java.io.InputStreamReader;
import java.lang.ProcessBuilder.Redirect;
import java.net.URL;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import javax.swing.JFileChooser;
import javax.swing.JOptionPane;
import net.badlion.a.aBP;
import net.badlion.a.aBS;
import net.badlion.a.db;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class AWTUtils {
   private static final Logger LOGGER = LogManager.getLogger(AWTUtils.class);

   private AWTUtils() {
   }

   @aBP
   public static void main(String[] var0) {
      String var1 = var0[0];
      switch (var1) {
         case "error":
            JOptionPane.showMessageDialog(null, var0[1], "Badlion Client", 0);
            break;
         case "file":
            String[] var3 = var0[1].split("\\|");
            JFileChooser var4 = new JFileChooser();
            var4.setFileFilter(new a(var3, var0));
            if ("true".equals(var0[3])) {
               var4.setMultiSelectionEnabled(true);
            }

            int var5 = var4.showOpenDialog(null);
            switch (var5) {
               case -1:
                  System.exit(2);
                  break;
               case 0:
                  if ("true".equals(var0[3])) {
                     for (File var9 : var4.getSelectedFiles()) {
                        System.out.println(var9.getAbsolutePath());
                     }
                  } else {
                     System.out.println(var4.getSelectedFile().getAbsolutePath());
                  }

                  return;
               case 1:
                  System.exit(1);
            }
      }
   }

   public static void lU(String var0) {
      if (db.getInstance().fr().ordinal() >= aBS.v1_14.ordinal()) {
         try {
            String var1 = bzS();
            ProcessBuilder var2 = new ProcessBuilder(System.getProperty("java.home") + "/bin/java", "-cp", var1, AWTUtils.class.getName(), "error", var0);
            LOGGER.warn("Showing popup with command : " + var2.command());
            var2.environment();
            var2.redirectOutput(Redirect.INHERIT);
            var2.redirectError(Redirect.INHERIT);
            Process var3 = var2.start();
            int var4 = var3.waitFor();
            if (var4 != 0) {
               throw new Exception("Returned " + var4);
            }
         } catch (Exception var5) {
            LOGGER.error("Failed to show error popup : " + var5.getMessage(), var5);
         }
      } else {
         JOptionPane.showMessageDialog(null, var0, "Badlion Client", 0);
      }
   }

   public static File c(List<String> var0, String var1) {
      List var2 = b(var0, var1, false);
      return var2.isEmpty() ? null : (File)var2.get(0);
   }

   public static List<File> d(List<String> var0, String var1) {
      return b(var0, var1, true);
   }

   private static List<File> b(List<String> var0, String var1, boolean var2) {
      try {
         String var3 = bzS();
         ProcessBuilder var4 = new ProcessBuilder(
            System.getProperty("java.home") + "/bin/java", "-cp", var3, AWTUtils.class.getName(), "file", Joiner.on("|").join(var0), var1, String.valueOf(var2)
         );
         LOGGER.warn("Showing file chooser with command : " + var4.command());
         var4.environment();
         var4.redirectError(Redirect.INHERIT);
         Process var5 = var4.start();
         int var6 = var5.waitFor();
         if (var6 > 0) {
            return Collections.emptyList();
         } else {
            ArrayList var11;
            try (BufferedReader var7 = new BufferedReader(new InputStreamReader(var5.getInputStream()))) {
               ArrayList var10 = new ArrayList();

               String var9;
               while ((var9 = var7.readLine()) != null) {
                  var10.add(new File(var9));
               }

               var11 = var10;
            }

            return var11;
         }
      } catch (Exception var23) {
         LOGGER.error("Failed to show file chooser : " + var23.getMessage(), var23);
         return Collections.emptyList();
      }
   }

   private static String bzS() {
      URL var0 = AWTUtils.class.getProtectionDomain().getCodeSource().getLocation();
      String var1 = new URL(var0.toExternalForm()).getPath();
      if (var1.startsWith("file:/")) {
         var1 = var1.substring(6);
      }

      String var2 = AWTUtils.class.getName().replace('.', '/') + ".class";
      int var3;
      if ((var3 = var1.replace('\\', '/').lastIndexOf(var2)) != -1) {
         var1 = var1.substring(0, var3);
      }

      if (var1.endsWith(".jar!/")) {
         var1 = var1.substring(0, var1.length() - 2);
      }

      LOGGER.warn("Located the current jar at " + var1 + " (" + var0 + ")");
      return var1;
   }
}
