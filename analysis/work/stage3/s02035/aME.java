package net.badlion.a;
import mc.*;

import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Locale;
import java.util.Map;
import java.util.Set;
import java.util.Map.Entry;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class aME {
   private static final Logger LOGGER = LogManager.getLogger(aME.class);
   private final Map<String, aMF> properties = new HashMap<>();
   private final Map<String, List<WJ>> cgr = new HashMap<>();
   private final Set<WJ> cQS = new HashSet<>();
   private final List<WJ> cQT = new ArrayList<>();
   private volatile boolean active = false;
   private volatile boolean cNC = false;
   private final Map<Object, aMD> cQU = new HashMap<>();

   public void update(boolean var1) {
      this.active = var1;
      this.clearCache();
   }

   public boolean isActive() {
      return this.active;
   }

   public WJ a(String var1, UI var2) {
      if (this.cNC) {
         return null;
      } else {
         aMD var3 = this.cQU.get(var2);
         if (var3 == null && var2.kA().ea(var2.Wy()) == null) {
            var3 = new aMD(var2);
         }

         if (var3 == null) {
            this.cQU.put(var2, var3 = new aMD(var2));
         }

         if (var3.bGu()) {
            return var3.bGt();
         } else {
            aMF var4 = this.properties.get(var1);
            List var5 = this.cgr.get(var1);
            if (var4 == null) {
               return var3.a(var5, null);
            } else {
               int var6 = var4.bGx();
               if (var6 <= 0) {
                  return var3.a(var5, null);
               } else {
                  for (int var7 = 1; var7 <= var6; var7++) {
                     WJ var8 = var4.a(var7, var3);
                     if (var8 != null) {
                        if (this.D(var8)) {
                           return var8;
                        }

                        var3.bGv();
                        return null;
                     }
                  }

                  var3.bGv();
                  return null;
               }
            }
         }
      }
   }

   public boolean D(WJ var1) {
      return this.cQS.contains(var1);
   }

   public void KO() {
      Iterator var1 = this.cQU.entrySet().iterator();

      while (var1.hasNext()) {
         Entry var2 = (Entry)var1.next();
         aMD var3 = (aMD)var2.getValue();
         if (var3.qw.isDead()) {
            var1.remove();
         }
      }
   }

   public void clearCache() {
      this.cQU.clear();
   }

   public List<WJ> bGw() {
      return this.cQT;
   }

   public void KN() {
      this.cNC = true;

      try {
         ArrayList var1 = new ArrayList();
         var1.addAll(aMb.a("random", true, null));
         var1.addAll(aMb.a("mob", true, null));
         HashMap var2 = new HashMap();

         for (aMb.a var4 : var1) {
            aMF var5 = aMb.a(var4, aMF.class);
            if (var5 != null) {
               String var6 = var4.bGp() + var4.getFileName();
               boolean var7 = var6.contains("/painting/");
               if (var6.startsWith("mob/")) {
                  var6 = var6.substring("mob/".length());
                  if (!var7) {
                     var6 = "entity/" + var6;
                  }
               }

               if (var6.startsWith("random/")) {
                  var6 = var6.substring("random/".length());
               }

               if (var7) {
                  var2.put("minecraft:" + var6.replace("painting/", ""), var5);
               } else {
                  var2.put("minecraft:textures/" + var6 + ".png", var5);
               }
            }
         }

         this.properties.clear();
         this.properties.putAll(var2);
         HashMap var16 = new HashMap();
         ArrayList var17 = new ArrayList();
         var17.addAll(aMb.mW("random"));
         var17.addAll(aMb.mW("mob"));

         for (Pair var20 : var17) {
            Path var23 = (Path)var20.getA();
            Path var8 = (Path)var20.getB();
            if (var8.toString().endsWith(".png")) {
               this.a(var23, var8, var16);
            }
         }

         List var19 = (List)var16.remove("paintings");

         label125:
         for (String var24 : var16.keySet()) {
            List var26 = (List)var16.get(var24);
            if (!var26.isEmpty()) {
               for (WJ var10 : var26) {
                  String var11 = var10.toString();
                  int var12 = var11.indexOf("1.png");
                  if (var12 != -1 && !Character.isDigit(var11.charAt(var12 - 1))) {
                     continue label125;
                  }
               }

               var26.add(null);
            }
         }

         this.cgr.clear();
         this.cgr.putAll(var16);
         this.cQS.clear();

         for (List var25 : this.cgr.values()) {
            this.cQS.addAll(var25);
         }

         this.cQT.clear();
         if (var19 != null) {
            this.cQT.addAll(var19);
         }
      } finally {
         this.cNC = false;
      }
   }

   private void a(Path var1, Path var2, Map<String, List<WJ>> var3) {
      String var4 = var1.toString().toLowerCase(Locale.ROOT).replace(File.separator, "/");
      int var5 = var4.indexOf("assets/minecraft/optifine/");
      if (var5 != -1) {
         boolean var6 = var4.startsWith("assets/minecraft/optifine/mob/");
         String var7 = var1.relativize(var2).toString().toLowerCase(Locale.ROOT).replace(File.separator, "/");
         if (var7.endsWith(".png")) {
            boolean var8 = var7.startsWith("painting/");
            var7 = var7.substring(0, var7.length() - ".png".length());

            while (Character.isDigit(var7.charAt(var7.length() - 1))) {
               var7 = var7.substring(0, var7.length() - 1);
            }

            if (!var8) {
               if (var6) {
                  var7 = "entity/" + var7;
               }

               var7 = "minecraft:textures/" + var7 + ".png";
            } else {
               var7 = "minecraft:" + var7.replace("painting/", "");
            }

            Object var9 = (List)var3.get(var7);
            if (var9 == null) {
               var3.put(var7, var9 = new ArrayList());
            }

            String var10 = var2.toString().replace(File.separator, "/");
            var10 = var10.substring(var10.indexOf("/minecraft/optifine/") + "/minecraft/optifine/".length());
            WJ var11 = aMb.ak("minecraft/optifine", var10);
            var9.add(var11);
            if (var8) {
               var9 = (List)var3.get("paintings");
               if (var9 == null) {
                  var3.put("paintings", var9 = new ArrayList());
               }

               var9.add(var11);
            }
         }
      }
   }
}
