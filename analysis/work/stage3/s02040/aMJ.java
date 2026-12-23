package net.badlion.a;
import mc.*;

import java.io.File;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.List;
import java.util.Locale;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class aMJ {
   private static final Logger LOGGER = LogManager.getLogger(aMJ.class);
   private static final Comparator<aMQ> cRk = new aMK();
   public static final aMQ cRl = new aMQ("OFF");
   public static final aMQ cRm = new aMQ("(internal)");
   private final List<aMQ> cRn = new ArrayList<>();
   private final aML cRo = new aML(this);
   private File cRp;
   private aMQ cRq = cRl;

   public void nb(String var1) {
      aMQ var2 = this.nc(var1);
      if (var2 == null) {
         var2 = cRl;
      }

      this.cRq = var2;
      db.getInstance().fM().k("shaderPack", var2.cRw);
   }

   @Nullable
   public aMQ nc(String var1) {
      for (aMQ var3 : this.cRn) {
         if (var3.cRw.equals(var1)) {
            return var3;
         }
      }

      return null;
   }

   public void tick() {
      try {
         this.cRo.tick();
      } catch (Exception var2) {
         LOGGER.error("Shader WatchService loop", var2);
      }
   }

   public void reload() {
      LOGGER.info("Reloading BF Shader Manager");
      this.cRn.clear();
      this.cRn.add(cRl);
      this.cRn.add(cRm);
      if (this.cRp == null) {
         this.cRp = new File(db.minecraft.UE(), "shaderpacks");
      }

      this.cRo.setup();
      File[] var1 = this.cRp.listFiles();
      if (var1 != null) {
         for (File var5 : var1) {
            this.E(var5);
         }
      }

      this.bGy();
      if (this.cRq != null) {
         this.cRq.bGG();
      }

      this.nb(db.getInstance().fM().ac("shaderPack", "OFF"));

      try {
         this.cRq.bGF();
      } catch (Exception var6) {
         LOGGER.error("Error while reloading {}", this.cRq.cRw, var6);
      }

      LOGGER.info("BF Shader Manager Reload Finished, loaded {}", this.cRn.size());
   }

   void bGy() {
      Collections.sort(this.cRn, cRk);
   }

   void E(File var1) {
      try {
         if (!var1.isDirectory() && var1.getName().toLowerCase(Locale.ROOT).endsWith(".zip")) {
            aMQ var18 = new aMQ(var1, true);

            try (aMM var3 = var18.bGD()) {
               for (String var6 : var3.bGC()) {
                  if (!var6.equals("shaders/") && var6.startsWith("shaders/")) {
                     this.cRn.add(var18);
                     break;
                  }
               }
            }
         } else if (var1.isDirectory()) {
            File var2 = new File(var1, "shaders");
            if (var2.exists() && var2.isDirectory()) {
               this.cRn.add(new aMQ(var1, false));
            }
         }
      } catch (Exception var17) {
         LOGGER.error("Error while loading {}", var1.getName(), var17);
      }
   }

   void a(aMQ var1) {
      this.cRn.remove(var1);
      if (this.b(var1)) {
         var1.bGG();
         this.nb("OFF");
      }
   }

   public boolean b(aMQ var1) {
      return this.bGz().equals(var1);
   }

   @NotNull
   public aMQ bGz() {
      return this.cRq;
   }

   public List<aMQ> bGA() {
      return this.cRn;
   }

   public File bGB() {
      return this.cRp;
   }
}
