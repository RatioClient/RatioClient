package net.badlion.a;
import mc.*;

import java.io.File;
import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public abstract class UC {
   protected static final Logger LOGGER = LogManager.getLogger(UC.class);

   protected void a(List<UD> var1, File var2, String var3) {
      String var4 = var3 == null ? var2.getName() : var3 + "/" + var2.getName();
      boolean var5 = var2.isDirectory();
      this.a(var1, var4, var5);
      if (var5) {
         File[] var6 = var2.listFiles();
         if (var6 != null) {
            for (File var10 : var6) {
               this.a(var1, var10, var4);
            }
         }
      }
   }

   protected void a(List<UD> var1, String var2, boolean var3) {
      UD.a var4 = this.a(var3, var2);
      String[] var5 = var2.split("/");
      List var6 = var1;
      int var7 = 0;

      for (String var11 : var5) {
         boolean var12 = false;

         for (UD var14 : var6) {
            if (var14.Wp() == UD.a.DIRECTORY && var14.getName().equals(var11)) {
               var6 = var14.getChildren();
               var12 = true;
               break;
            }
         }

         if (!var12) {
            if (var7 != var5.length - 1) {
               UD var15 = new UD(var11, UD.a.DIRECTORY);
               var6.add(var15);
               var6 = var15.getChildren();
            } else {
               UD var16 = new UD(var11, var4);
               var6.add(var16);
            }
         }

         var7++;
      }
   }

   public UD.a a(boolean var1, String var2) {
      if (var1) {
         return UD.a.DIRECTORY;
      } else if (var2.endsWith(".mcfunction")) {
         return UD.a.MC_FUNCTION;
      } else if (var2.endsWith(".json")) {
         return UD.a.JSON;
      } else if (var2.endsWith(".png")) {
         return UD.a.PNG;
      } else {
         return var2.endsWith(".mcmeta") ? UD.a.MCMETA : UD.a.UNKNOWN;
      }
   }

   public abstract List<UE> Wn();

   public abstract List<UD> d(UE var1);

   public abstract String a(UE var1, String var2);

   public abstract boolean a(UE var1, String var2, String var3);

   public abstract boolean a(UE var1, UD var2, String var3);

   public abstract boolean b(UE var1, UD var2);

   public abstract void reload();
}
