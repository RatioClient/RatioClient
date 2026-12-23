package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ei {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.a.ei.class);
   private File file;
   private Map<String, String> values = new HashMap<>();

   public void e(File var1) {
      this.file = var1;
      this.values = this.jT();
      LOGGER.info("Vanilla configuration was loaded!");
      if (this.values != null && !db.getInstance().fr().is1_14AndUp()) {
         this.jS();
         LOGGER.info("Key codes from LWJGL3 were fixed!");
      }
   }

   private void jS() {
      boolean var1 = false;

      for (Entry var3 : this.values.entrySet()) {
         if (((String)var3.getKey()).startsWith("key")) {
            int var4 = XC.eI((String)var3.getValue());
            if (var4 != -1) {
               var3.setValue(String.valueOf(var4));
               var1 = true;
            }
         } else if (((String)var3.getKey()).equals("version") && db.getInstance().fr().compareTo(aBS.v1_12) < 0) {
            var3.setValue("0");
         }
      }

      if (var1) {
         this.d(this.values);
      }
   }

   public Map<String, String> jT() {
      if (!this.file.exists()) {
         return null;
      } else {
         HashMap var1 = new HashMap();

         try (BufferedReader var2 = net.badlion.clientcommon.util.x.a(this.file, 1048576L)) {
            String var4;
            while ((var4 = var2.readLine()) != null) {
               String[] var5 = var4.split(":", 2);
               if (var5.length == 2) {
                  var1.put(var5[0], var5[1]);
               }
            }

            return var1;
         } catch (IOException var16) {
            var16.printStackTrace();
            return null;
         }
      }
   }

   @aBP
   public void save() {
      if (this.values != null) {
         HashMap var1 = new HashMap<>(this.values);
         Map var2 = this.jT();
         if (var2 != null) {
            for (Entry var4 : var1.entrySet()) {
               if ((!db.getInstance().fr().is1_14AndUp() || !"fullscreenResolution".equals(var4.getKey())) && !var2.containsKey(var4.getKey())) {
                  var2.put(var4.getKey(), var4.getValue());
               }
            }

            this.d(var2);
            LOGGER.info("Vanilla configuration was normalized!");
         }
      }
   }

   public void d(Map<String, String> var1) {
      try {
         ArrayList var2 = new ArrayList();

         for (Entry var4 : var1.entrySet()) {
            var2.add((String)var4.getKey() + ":" + (String)var4.getValue());
         }

         Collections.sort(var2);
         Files.write(this.file.toPath(), var2, StandardCharsets.UTF_8);
      } catch (IOException var5) {
         var5.printStackTrace();
      }
   }
}
