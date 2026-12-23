package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.OutputStreamWriter;
import java.io.PrintWriter;
import java.nio.charset.StandardCharsets;
import java.nio.file.Files;
import java.nio.file.StandardOpenOption;
import java.util.Collection;
import java.util.HashMap;
import java.util.LinkedHashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.Nullable;

public class aMQ {
   private static final Logger LOGGER = LogManager.getLogger(aMQ.class);
   public final String cRw;
   public final File file;
   public final boolean cRx;
   private aNi cRy;
   private aNf cRz;
   private aNg cRA;
   private aNh cRB;
   private aMM cRC = null;
   private Map<String, aMR> cRD = null;
   private final File cRE;
   private final azX cRF;
   private final Map<String, aNu> cRG = new HashMap<>();

   public aMQ(String var1) {
      this.cRw = var1;
      this.file = null;
      this.cRx = false;
      this.cRy = null;
      this.cRz = null;
      this.cRA = null;
      this.cRB = null;
      this.cRE = null;
      this.cRF = new azV();
   }

   public aMQ(File var1, boolean var2) {
      this.cRw = var1.getName();
      this.file = var1;
      this.cRx = var2;
      this.cRE = new File(var1.getAbsolutePath() + ".txt");
      this.cRF = new azW(this.cRE, true, "=").gY(false);
   }

   public aMM bGD() {
      if (this.cRC == null || this.cRC.isClosed()) {
         this.cRC = new aMM(this);
      }

      return this.cRC;
   }

   public void close() {
      if (this.cRC != null) {
         this.cRC.close();
         this.cRC = null;
      }
   }

   private void bGE() {
      try (aMM var1 = this.bGD()) {
         String var3 = "shaders/shaders.properties";
         if (var1.ne(var3)) {
            List var4 = this.a(var1, var3);

            try {
               this.cRy = new aNi(var3, var4);
            } catch (Exception var20) {
               LOGGER.error("Error while loading {} in {}", var3, this.cRw, var20);
               this.cRy = null;
            }
         } else {
            this.cRy = null;
         }

         var3 = "shaders/block.properties";
         if (var1.ne(var3)) {
            List var26 = this.a(var1, var3);

            try {
               this.cRz = new aNf(var3, var26);
            } catch (Exception var19) {
               LOGGER.error("Error while loading {} in {}", var3, this.cRw, var19);
               this.cRz = null;
            }
         } else {
            this.cRz = null;
         }

         var3 = "shaders/entity.properties";
         if (var1.ne(var3)) {
            List var27 = this.a(var1, var3);

            try {
               this.cRA = new aNg(var3, var27);
            } catch (Exception var18) {
               LOGGER.error("Error while loading {} in {}", var3, this.cRw, var18);
               this.cRA = null;
            }
         } else {
            this.cRA = null;
         }

         var3 = "shaders/item.properties";
         if (var1.ne(var3)) {
            List var28 = this.a(var1, var3);

            try {
               this.cRB = new aNh(var3, var28);
            } catch (Exception var17) {
               LOGGER.error("Error while loading {} in {}", var3, this.cRw, var17);
               this.cRB = null;
            }
         } else {
            this.cRB = null;
         }
      }
   }

   private List<String> a(aMM var1, String var2) {
      List var3 = var1.nf(var2);
      aMW var4 = new aMW(this.file, var1, var2, new aMV(var3), null);
      var4.cRT = true;
      var4.cRS = false;
      new aMZ().a(var4);
      return var3;
   }

   public void bGF() {
      if (this.file != null) {
         if (this.cRE.exists()) {
            this.cRF.load();
         }

         this.bGE();
         this.bGG();
         aMZ var1 = new aMZ();
         aMS var2 = new aMS();

         try (aMM var3 = this.bGD()) {
            for (String var6 : var3.bGC()) {
               if (var6.endsWith(".csh") || var6.endsWith(".vsh") || var6.endsWith(".gsh") || var6.endsWith(".fsh")) {
                  List var7 = var3.nf(var6);
                  if (var7 != null && !var7.isEmpty()) {
                     aMW var8 = new aMW(this.file, var3, var6, new aMV(var7), this.cRF instanceof azV ? null : this.cRF);
                     var1.a(var8);
                     var2.y(var8.bGT());
                  } else {
                     LOGGER.warn("Null lines for shaderpack {} file {}", this.cRw, var6);
                  }
               }
            }
         }

         Set var18 = var2.getOptions();
         this.cRD = new LinkedHashMap<>();

         for (aMR var20 : var18) {
            if (var2.c(var20)) {
               var20.hI(true);
            }

            this.cRD.put(var20.fieldName, var20);
         }
      }
   }

   public void bGG() {
      this.cRD = null;
      this.cRG.clear();
   }

   public void ng(String var1) {
      aNu var2 = this.cRG.get(var1);
      if (var2 != null) {
         var2.setEnabled(false);
      }
   }

   private void e(String var1, List<String> var2) {
      try {
         File var3 = new File(this.file.getParentFile(), "dump" + File.separator + this.cRw.replace(".", "_") + File.separator + var1);
         File var4 = var3.getParentFile();
         if (!var4.exists()) {
            var4.mkdirs();
         }

         try (PrintWriter var5 = new PrintWriter(
               new OutputStreamWriter(
                  Files.newOutputStream(var3.toPath(), StandardOpenOption.TRUNCATE_EXISTING, StandardOpenOption.CREATE), StandardCharsets.UTF_8
               )
            )) {
            for (String var8 : var2) {
               var5.println(var8);
            }
         }
      } catch (Exception var19) {
         var19.printStackTrace();
      }
   }

   public void bGH() {
      if (this.cRD != null) {
         for (aMR var2 : this.cRD.values()) {
            var2.setValue(var2.defaultValue);
         }
      }

      this.cRF.clear();
      if (this.cRE.exists() && !this.cRE.delete()) {
         this.eT(true);
      }
   }

   public void eT(boolean var1) {
      if (!(this.cRF instanceof azV) && this.cRD != null) {
         boolean var2 = false;

         for (aMR var4 : this.cRD.values()) {
            if (this.cRF.ln(var4.fieldName) || !var4.defaultValue.equals(var4.bGO())) {
               this.cRF.k(var4.fieldName, var4.bGO());
               var2 = true;
            }
         }

         if (var2 || var1) {
            this.cRF.save();
         }
      }
   }

   public azX bGI() {
      return this.cRF;
   }

   @Nullable
   public aMR nh(String var1) {
      return this.cRD.get(var1);
   }

   public Collection<aMR> bGJ() {
      return this.cRD.values();
   }

   @Nullable
   public aNi bGK() {
      return this.cRy;
   }

   @Nullable
   public aNf bGL() {
      return this.cRz;
   }

   @Nullable
   public aNg bGM() {
      return this.cRA;
   }

   @Nullable
   public aNh bGN() {
      return this.cRB;
   }
}
