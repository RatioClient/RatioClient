package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import java.io.File;
import java.nio.file.Path;
import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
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
import org.jetbrains.annotations.NotNull;
import org.jetbrains.annotations.Nullable;

public class aKQ {
   private static final Logger LOGGER = LogManager.getLogger(aKQ.class);
   private static final Comparator<aKP> COMPARATOR = new aKR();
   private volatile boolean active = false;
   private volatile Map<String, List<aKP>> properties = new HashMap<>();
   private volatile boolean cLS = true;

   public void update(boolean var1) {
      this.active = var1;
      this.clearCaches();
   }

   public void bEN() {
      this.cLS = false;
      this.clearCaches();
      if (!this.active) {
         this.hF(false);
         this.properties.clear();
      } else {
         HashMap var1 = new HashMap();

         for (aMb.a var3 : aMb.a("cit", true, null)) {
            aKP var4 = aMb.a(var3, aKP.class);
            if (var4 == null) {
               LOGGER.warn("Null CIT wrapper {}", var3.toString());
            } else if (var4.cLC.get() != aKT.ENCHANTMENT) {
               aMv var5 = var4.cLD.get();
               if (var5 != null) {
                  for (String var7 : var5.names) {
                     Object var8 = (List)var1.get(var7);
                     if (var8 == null) {
                        var1.put(var7, var8 = new ArrayList());
                     }

                     var8.add(var4);
                  }
               } else {
                  Object var6 = (List)var1.get(null);
                  if (var6 == null) {
                     var1.put(null, var6 = new ArrayList());
                  }

                  var6.add(var4);
               }
            }
         }

         Iterator var15 = aMb.mW("cit").iterator();

         while (true) {
            String var23;
            aKP var25;
            while (true) {
               if (!var15.hasNext()) {
                  for (List var18 : var1.values()) {
                     Collections.sort(var18, COMPARATOR);
                  }

                  this.properties = var1;
                  this.hF(true);
                  return;
               }

               Pair var17 = (Pair)var15.next();
               Path var19 = (Path)var17.getB();
               if (var19.toString().endsWith(".png")) {
                  String var20 = var19.toString().toLowerCase(Locale.ROOT).replace(File.separator, "/");
                  if (var20.contains("/cit/potion/")) {
                     var20 = var20.substring(var20.indexOf("/minecraft/optifine/") + "/minecraft/optifine/".length());
                     var23 = var20.contains("/normal/")
                        ? "potion"
                        : (var20.contains("/splash/") ? "splash_potion" : (var20.contains("/linger/") ? "lingering_potion" : null));
                     if (var23 != null) {
                        WJ var24 = aMb.ak("minecraft/optifine", var20);
                        var25 = new aKP();
                        var25.c(aMb.a.mZ(var20.replace(".png", ".properties")));
                        var25.bEC();
                        var25.cLF.Y(var24);

                        try {
                           if (var20.endsWith("/empty.png")) {
                              var23 = "glass_bottle";
                              break;
                           }

                           ArrayList var9 = new ArrayList();
                           if (var20.endsWith("/other.png")) {
                              var25.cLR.Y(-1);

                              for (String var11 : db.minecraft.Ve().acq()) {
                                 if (!db.minecraft.Ve().ea(var11)) {
                                    var9.add(var11);
                                 }
                              }
                           } else {
                              String var27 = var20.substring(var20.lastIndexOf("/") + 1).replace(".png", "");
                              var9.add(var27);
                           }

                           ArrayList var28 = new ArrayList();

                           for (String var12 : var9) {
                              HashMap var13 = new HashMap();
                              var13.put("Potion", "minecraft:" + var12);
                              var28.add(new aMx(var13));
                           }

                           var25.cLQ.Y(var28);
                           break;
                        } catch (Exception var14) {
                           LOGGER.error("Failed to load potion CIT {}", var20, var14);
                        }
                     }
                  }
               }
            }

            Object var26 = (List)var1.get(var23);
            if (var26 == null) {
               var1.put(var23, var26 = new ArrayList());
            }

            var26.add(var25);
         }
      }
   }

   public void bEO() {
      this.cLS = true;
      db.minecraft.q(new aKS(this));
   }

   private void clearCaches() {
      for (List var2 : this.properties.values()) {
         for (aKP var4 : var2) {
            var4.bEK();
         }
      }
   }

   private void hF(boolean var1) {
      for (String var3 : this.properties.keySet()) {
         for (aKP var6 : this.properties.get(var3)) {
            WJ var7 = var6.cLF.get();
            if (var7 != null) {
               if (var1) {
                  aKB.z(var7);
               } else {
                  aKB.A(var7);
               }
            }

            Map var8 = var6.cLH.get();
            if (var8 != null) {
               for (WJ var10 : var8.values()) {
                  if (var1) {
                     aKB.z(var10);
                  } else {
                     aKB.A(var10);
                  }
               }
            }

            JsonObject var15 = var6.cLG.get();
            if (var15 != null) {
               for (WJ var11 : this.a(var15, var6)) {
                  if (var1) {
                     aKB.z(var11);
                  } else {
                     aKB.A(var11);
                  }
               }
            }

            Map var17 = var6.cLI.get();
            if (var17 != null) {
               for (JsonObject var12 : var17.values()) {
                  for (WJ var14 : this.a(var12, var6)) {
                     if (var1) {
                        aKB.z(var14);
                     } else {
                        aKB.A(var14);
                     }
                  }
               }
            }
         }
      }
   }

   private Set<WJ> a(JsonObject var1, aKP var2) {
      try {
         HashSet var3 = new HashSet();
         JsonObject var4 = var1.getAsJsonObject("textures");

         for (Entry var6 : var4.entrySet()) {
            String var7 = ((JsonElement)var6.getValue()).getAsString();
            if (var7.endsWith(".png")) {
               var3.add(db.jd.dY(var7));
            }
         }

         return var3;
      } catch (Exception var8) {
         LOGGER.error("Failed to get textures from model {}", var2.bGr().toString(), var8);
         return Collections.emptySet();
      }
   }

   @Nullable
   public aKP b(aKT var1, @NotNull Vg var2, boolean var3) {
      if (this.isActive() && this.cLS) {
         List var4 = this.properties.get(var2.aaF());
         if (var4 != null) {
            for (aKP var6 : var4) {
               if (var6.a(var1, var2, var3)) {
                  return var6;
               }
            }
         }

         var4 = this.properties.get(null);
         if (var4 != null) {
            for (aKP var9 : var4) {
               if (var9.a(var1, var2, var3)) {
                  return var9;
               }
            }
         }

         return null;
      } else {
         return null;
      }
   }

   @Nullable
   public WJ a(Vg var1, String var2, boolean var3, @Nullable String var4) {
      aKP var5 = this.b(aKT.ARMOR, var1, false);
      if (var5 == null) {
         return null;
      } else {
         Map var6 = var5.cLH.get();
         if (var6 == null) {
            return var5.cLF.get();
         } else {
            if (var4 == null) {
               var4 = "";
            } else if (!var4.isEmpty()) {
               var4 = "_" + var4;
            }

            String var7 = var2 + "_layer_" + (var3 ? "2" : "1") + var4;
            WJ var8 = (WJ)var6.get(var7);
            return var8 == null ? var5.cLF.get() : var8;
         }
      }
   }

   public boolean isActive() {
      return this.active;
   }
}
