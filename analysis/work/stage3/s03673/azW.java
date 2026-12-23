package net.badlion.a;
import mc.*;

import java.io.BufferedReader;
import java.io.File;
import java.io.IOException;
import java.io.InputStreamReader;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class azW implements azX {
   private static final Logger LOGGER = LogManager.getLogger(azW.class);
   private final Map<String, Object> cpA = new ConcurrentHashMap<>();
   private final File file;
   private final boolean cpB;
   private final String cpC;
   private boolean cpD = false;

   public azW(File var1, boolean var2, String var3) {
      this.file = var1;
      this.cpB = var2;
      this.cpC = var3;
   }

   public azW(File var1, boolean var2) {
      this(var1, var2, null);
   }

   @Override
   public synchronized void load() {
      if (!this.file.exists()) {
         LOGGER.warn("Tried to load options from {}, but file does not exist!", this.file.getName());
      } else {
         this.cpA.clear();

         String var3;
         try (BufferedReader var1 = new BufferedReader(new InputStreamReader(Files.newInputStream(this.file.toPath()), StandardCharsets.UTF_8))) {
            while ((var3 = var1.readLine()) != null) {
               var3 = var3.trim();
               if (!var3.startsWith("#")) {
                  try {
                     String var4 = this.cpC;
                     if (var4 == null) {
                        var4 = var3.contains(":") ? ":" : "=";
                     }

                     String[] var5 = var3.split(var4);
                     if (var5.length == 2) {
                        this.cpA.put(var5[0], var5[1]);
                     }
                  } catch (Exception var15) {
                     LOGGER.info("Skipping bad option: {}", var3, var15);
                  }
               }
            }
         } catch (IOException var18) {
            LOGGER.error("Could not read options from file!", var18);
         }
      }
   }

   @Override
   public synchronized void save() {
      try {
         if (this.file.createNewFile()) {
            LOGGER.info("Created new options file: {} ", this.file.getName());
         }
      } catch (IOException var18) {
         LOGGER.error("Could not create options file {}", this.file.getName(), var18);
         return;
      }

      try (PrintWriter var1 = new PrintWriter(
            new OutputStreamWriter(Files.newOutputStream(this.file.toPath(), StandardOpenOption.TRUNCATE_EXISTING), StandardCharsets.UTF_8)
         )) {
         if (this.cpB) {
            var1.println("#" + new Date().toString());
         }

         String var3 = this.cpC;
         if (var3 == null) {
            var3 = ":";
         }

         for (Entry var5 : this.cpA.entrySet()) {
            var1.println((String)var5.getKey() + var3 + var5.getValue());
         }
      } catch (IOException var17) {
         LOGGER.error("Could not save options to file!", var17);
      }
   }

   @Override
   public String ac(String var1, String var2) {
      Object var3 = this.cpA.get(var1);
      if (var3 == null) {
         this.l(var1, var2);
         return var2;
      } else {
         return String.valueOf(var3);
      }
   }

   @Override
   public Integer C(String var1, int var2) {
      Object var3 = this.cpA.get(var1);
      if (var3 == null) {
         this.l(var1, var2);
         return var2;
      } else if (!(var3 instanceof Number)) {
         try {
            var3 = Integer.parseInt((String)var3);
            this.cpA.put(var1, var3);
            return (Integer)var3;
         } catch (Exception var5) {
            return var2;
         }
      } else {
         return ((Number)var3).intValue();
      }
   }

   @Override
   public Double c(String var1, double var2) {
      Object var4 = this.cpA.get(var1);
      if (var4 == null) {
         this.l(var1, var2);
         return var2;
      } else if (!(var4 instanceof Number)) {
         try {
            var4 = Double.parseDouble((String)var4);
            this.cpA.put(var1, var4);
            return (Double)var4;
         } catch (Exception var6) {
            return var2;
         }
      } else {
         return ((Number)var4).doubleValue();
      }
   }

   @Override
   public Float f(String var1, float var2) {
      Object var3 = this.cpA.get(var1);
      if (var3 == null) {
         this.l(var1, var2);
         return var2;
      } else if (!(var3 instanceof Number)) {
         try {
            var3 = Float.parseFloat((String)var3);
            this.cpA.put(var1, var3);
            return (Float)var3;
         } catch (Exception var5) {
            return var2;
         }
      } else {
         return ((Number)var3).floatValue();
      }
   }

   @Override
   public Boolean q(String var1, boolean var2) {
      Object var3 = this.cpA.get(var1);
      if (var3 == null) {
         this.l(var1, var2);
         return var2;
      } else if (!(var3 instanceof Boolean)) {
         try {
            var3 = Boolean.parseBoolean((String)var3);
            this.cpA.put(var1, var3);
            return (Boolean)var3;
         } catch (Exception var5) {
            return var2;
         }
      } else {
         return (Boolean)var3;
      }
   }

   @Override
   public void k(String var1, Object var2) {
      this.cpA.put(var1, var2);
   }

   @Override
   public void clear() {
      this.cpA.clear();
   }

   @Override
   public boolean ln(String var1) {
      return this.cpA.containsKey(var1);
   }

   @Override
   public int boH() {
      return this.cpA.size();
   }

   private void l(String var1, Object var2) {
      if (this.cpD) {
         if (this.cpA.put(var1, var2) == null) {
            this.save();
         }
      }
   }

   public Map<String, String> boI() {
      HashMap var1 = new HashMap();

      for (Entry var3 : this.cpA.entrySet()) {
         var1.put(var3.getKey(), String.valueOf(var3.getValue()));
      }

      return var1;
   }

   public azW gY(boolean var1) {
      this.cpD = var1;
      return this;
   }
}
