package net.badlion.a;
import mc.*;

import com.google.gson.JsonElement;
import com.google.gson.JsonObject;
import com.google.gson.JsonParser;
import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.stream.Collectors;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.jetbrains.annotations.NotNull;

public class aKP extends aMd {
   private static final Logger LOGGER = LogManager.getLogger(aKP.class);
   private static final aMo<WJ> cLA = (var0, var1) -> {
      if (!var0.endsWith(".png")) {
         var0 = var0 + ".png";
      }

      if (!var0.startsWith("./") && var0.contains("/")) {
         if (!var0.startsWith("textures/")) {
            var0 = "textures/" + var0;
         }

         return aMp.cQs.parse(var0, var1);
      } else {
         return aMp.cQt.parse(var0, var1);
      }
   };
   private static final aMo<JsonObject> cLB = (var0, var1) -> {
      if (!var0.endsWith(".json")) {
         var0 = var0 + ".json";
      }

      WJ var2;
      if (var0.startsWith("./")) {
         var2 = aMp.cQt.parse(var0, var1);
      } else if (var0.contains("/")) {
         var2 = aMp.cQs.parse("models/" + var0, var1);
      } else {
         var2 = aMp.cQt.parse(var0, var1);
      }

      WI var3 = db.minecraft.UN().o(var2);
      if (var3 == null) {
         LOGGER.warn("Null resource {}", var2);
         return null;
      } else {
         JsonObject var22;
         try (BufferedReader var4 = new BufferedReader(new InputStreamReader(var3.getInputStream()))) {
            JsonObject var6 = new JsonParser().parse(var4.lines().collect(Collectors.joining(""))).getAsJsonObject();
            JsonObject var7 = var6.getAsJsonObject("textures");
            JsonObject var8 = new JsonObject();

            for (Entry var10 : var7.entrySet()) {
               String var11 = (String)var10.getKey();
               String var12 = ((JsonElement)var10.getValue()).getAsString();
               if ((var12.startsWith("item/") || var12.startsWith("block/")) && !var12.endsWith(".png")) {
                  var8.addProperty(var11, var12);
               } else {
                  var8.addProperty(var11, cLA.parse(var12, var1).toString());
               }
            }

            var6.remove("textures");
            var6.add("textures", var8);
            var22 = var6;
         }

         return var22;
      }
   };
   final aMe<aKT> cLC = new aMe<aKT>().Y(aKT.ITEM);
   final aMe<aMv> cLD = new aMe<>();
   private final aMe<aMv> cLE = new aMe<>();
   public final aMe<WJ> cLF = new aMe<>();
   public final aMe<JsonObject> cLG = new aMe<>();
   public final aMe<Map<String, WJ>> cLH = new aMe<>();
   public final aMe<Map<String, JsonObject>> cLI = new aMe<>();
   private final aMe<aMm> cLJ = new aMe<>();
   private final aMe<Integer> cLK = new aMe<>();
   private final aMe<aMj> cLL = new aMe<>();
   private final aMe<List<String>> cLM = new aMe<>();
   private final aMe<List<String>> cLN = new aMe<>();
   private final aMe<aMj> cLO = new aMe<>();
   private final aMe<aKO> cLP = new aMe<aKO>().Y(aKO.ANY);
   final aMe<List<aMx>> cLQ = new aMe<>();
   final aMe<Integer> cLR = new aMe<Integer>().Y(0);
   private Map<String, Object> cLx = new HashMap<>();

   @Override
   protected void bEC() {
      this.a("type", this.cLC, aMp.q(aKT.values()));
      this.cLD.w(this.cLE::get);
      this.a("items", this.cLD, aMp.cQx);
      this.a("matchItems", this.cLE, aMp.cQx);
      this.cLF.w(() -> {
         try {
            return aMp.cQt.parse(this.bGr().getFileName() + ".png", this.bGr());
         } catch (Exception var2) {
            var2.printStackTrace();
            return null;
         }
      });
      this.a("texture", this.cLF, cLA);
      this.a("model", this.cLG, cLB);
      this.a("texture.", this.cLH, aMp.c(cLA));
      this.a("model.", this.cLI, aMp.c(cLB));
      this.a("damage", this.cLJ, aMp.cQv);
      this.a("damageMask", this.cLK, aMp.cQo);
      this.a("stackSize", this.cLL, aMp.cQu);
      this.cLM.w(() -> this.cLN.get());
      this.a("enchantments", this.cLM, aMp.a(aMp.cQz));
      this.a("enchantmentIDs", this.cLN, aMp.a(aMp.cQz));
      this.a("enchantmentLevels", this.cLO, aMp.cQu);
      this.a("hand", this.cLP, aMp.q(aKO.values()));
      this.a("nbt.", this.cLQ, (var0, var1) -> Collections.singletonList(aMp.cQA.parse(var0, var1)));
      this.a("weight", this.cLR, aMp.cQo);
   }

   public boolean a(aKT var1, @NotNull Vg var2, boolean var3) {
      if (this.cLC.get() != var1) {
         return false;
      } else {
         aKO var4 = this.cLP.get();
         if ((var4 != aKO.OFF_HAND || var3) && (var4 != aKO.MAIN_HAND || !var3)) {
            aMm var5 = this.cLJ.get();
            if (var5 != null) {
               int var6 = var2.aaI();
               Integer var7 = this.cLK.get();
               if (var7 != null) {
                  var6 &= var7;
               }

               if (!var5.ai(var6, var2.aaH())) {
                  return false;
               }
            }

            aMj var14 = this.cLL.get();
            if (var14 != null && !var14.aa(var2.getStackSize())) {
               return false;
            } else {
               List var15 = this.cLM.get();
               aMj var8 = this.cLO.get();
               if (var15 != null || var8 != null) {
                  var2.dC(false);
               }

               Map var9 = var2.abd();
               if (var15 != null) {
                  boolean var10 = false;
                  if (var9 != null) {
                     for (String var12 : var15) {
                        if (var9.containsKey(var12)) {
                           var10 = true;
                           break;
                        }
                     }
                  }

                  if (!var10) {
                     return false;
                  }
               }

               if (var8 != null) {
                  boolean var16 = false;
                  if (var9 != null) {
                     for (Integer var20 : var9.values()) {
                        if (var8.aa(var20)) {
                           var16 = true;
                           break;
                        }
                     }
                  }

                  if (!var16) {
                     return false;
                  }
               }

               List var17 = this.cLQ.get();
               if (var17 != null) {
                  boolean var19 = false;

                  for (aMx var13 : var17) {
                     if (var13.az(var2)) {
                        var19 = true;
                        break;
                     }
                  }

                  if (!var19) {
                     return false;
                  }
               }

               return true;
            }
         } else {
            return false;
         }
      }
   }

   public Object mQ(String var1) {
      return this.cLx.get(var1);
   }

   public void m(String var1, Object var2) {
      this.cLx.put(var1, var2);
   }

   public void bEK() {
      this.cLx = new HashMap<>();
   }
}
