package net.badlion.a;
import mc.*;

import com.google.gson.Gson;
import com.google.gson.GsonBuilder;
import java.io.BufferedReader;
import java.io.FileNotFoundException;
import java.io.IOException;
import java.io.InputStream;
import java.util.ArrayList;
import java.util.Collections;
import java.util.HashMap;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import java.util.Objects;
import java.util.Random;
import java.util.Set;
import net.badlion.clientcommon.emotes.emotes.Emote;
import org.apache.commons.lang3.exception.ExceptionUtils;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class ek {
   private static final Logger LOGGER = LogManager.getLogger(net.badlion.a.ek.class);
   public static final int oO = 5;
   public el oP;
   public el oQ;
   public net.badlion.a.ex oR;
   public net.badlion.a.ex oS;
   public Set<String> oT = new HashSet<>();
   private final Map<String, List<Integer>> oU = new HashMap<>();
   private final Map<Integer, Emote> oV = new HashMap<>();
   private final Map<String, Integer> oW = new HashMap<>();
   private final Set<String> oX = new HashSet<>();
   private final Random random = new Random();

   public void load() {
      db.jp.a(() -> {
         try {
            GsonBuilder var1 = new GsonBuilder();
            aBS var2 = db.getInstance().fr();
            var1.registerTypeAdapter(net.badlion.a.eq.class, new es());
            var1.registerTypeAdapter(net.badlion.a.ex.class, new et());
            var1.registerTypeAdapter(net.badlion.a.ey.class, new ev());
            Gson var3 = var1.create();
            InputStream var4 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/cosmetics/emotes.json");

            aDr var5;
            try (BufferedReader var6 = net.badlion.clientcommon.util.x.j(var4)) {
               var5 = (aDr)db.iR.fromJson(var6, aDr.class);
               LOGGER.info("Loaded Emotes JSON!");
            } catch (FileNotFoundException var76) {
               LOGGER.info("ERROR: Unable to load emotes json file! " + var76.getMessage());
               return;
            } catch (IOException var77) {
               LOGGER.info("ERROR: Unable to load emotes json file! " + var77.getMessage());
               LOGGER.catching(var77);
               return;
            }

            eF.a var79 = af("/assets/minecraft/common/models/actions.bobj");
            eF.a var80 = af("/assets/minecraft/common/models/armor.bobj");
            eF.a var8 = af("/assets/minecraft/common/models/" + (var2 == aBS.v1_7 ? "steve" : "default") + ".bobj");
            eF.a var9 = af("/assets/minecraft/common/models/slim.bobj");
            List var10 = a(var5);
            InputStream var11 = net.badlion.clientcommon.util.x.getResourceAsStream("/assets/minecraft/common/models/default.json");
            if (var11 == null) {
               db.jZ = "Failed to load steve config: stream is null";
               throw new RuntimeException("Failed to load steve config: stream is null");
            }

            net.badlion.a.ek var12 = this;

            net.badlion.a.ex var13;
            try (BufferedReader var14 = net.badlion.clientcommon.util.x.j(var11)) {
               var13 = (net.badlion.a.ex)var3.fromJson(var14, net.badlion.a.ex.class);
            }

            var11 = net.badlion.clientcommon.util.x.getResourceAsStream("/assets/minecraft/common/models/slim.json");
            if (var11 == null) {
               db.jZ = "Failed to load alex config: stream is null";
               throw new RuntimeException("Failed to load alex config: stream is null");
            }

            net.badlion.a.ex var82;
            try (BufferedReader var83 = net.badlion.clientcommon.util.x.j(var11)) {
               var82 = (net.badlion.a.ex)var3.fromJson(var83, net.badlion.a.ex.class);
            }

            this.oR = var13;
            this.oS = var82;
            eF.a(var8, Collections.singletonList(var80));
            eF.a(var9, Collections.singletonList(var80));

            for (eF.a var86 : var10) {
               var79.qa.putAll(var86.qa);
            }

            var8.qa.putAll(var79.qa);
            var9.qa.putAll(var79.qa);
            el var85 = new el("default", var8);
            this.oP = var85;
            el var87 = new el("slim", var9);
            this.oQ = var87;
            var85.b(var8);
            var87.b(var9);
            el[] var17 = new el[]{var85, var87};
            ArrayList var18 = new ArrayList();

            for (el var22 : var17) {
               var18.clear();

               for (int var23 = 0; var23 < var22.oZ.size(); var23++) {
                  em var24 = var22.oZ.get(var23);
                  if (var24.name.endsWith("wear")) {
                     var18.add(var23);
                  }
               }

               for (Integer var102 : var18) {
                  var22.oZ.add(var22.oZ.get(var102));
               }

               for (int var100 = var18.size() - 1; var100 > -1; var100--) {
                  var22.oZ.remove(((Integer)var18.get(var100)).intValue());
               }
            }

            if (var2.is1_14AndUp()) {
               WJ var88 = db.jd.dY("blc/textures/water_still.png");
               WJ var91 = db.jd.dY("textures/block/ice.png");
               WJ var94 = db.jd.dY("textures/entity/snow_golem.png");
               Map var97 = var13.meshes;
               Map var101 = var82.meshes;
               ((net.badlion.a.eq)var97.get("prop_water")).texture = var88;
               ((net.badlion.a.eq)var101.get("prop_water")).texture = var88;
               ((net.badlion.a.eq)var97.get("prop_iceberg")).texture = var91;
               ((net.badlion.a.eq)var101.get("prop_iceberg")).texture = var91;
               ((net.badlion.a.eq)var97.get("prop_iceberg_2")).texture = var91;
               ((net.badlion.a.eq)var101.get("prop_iceberg_2")).texture = var91;
               ((net.badlion.a.eq)var97.get("prop_ice_outer")).texture = var91;
               ((net.badlion.a.eq)var101.get("prop_ice_outer")).texture = var91;
               ((net.badlion.a.eq)var97.get("prop_ice_inner")).texture = var91;
               ((net.badlion.a.eq)var101.get("prop_ice_inner")).texture = var91;
               ((net.badlion.a.eq)var97.get("prop_snowman_head")).texture = var94;
               ((net.badlion.a.eq)var97.get("prop_snowman_body")).texture = var94;
               ((net.badlion.a.eq)var97.get("prop_snowman_butt")).texture = var94;
               ((net.badlion.a.eq)var101.get("prop_snowman_head")).texture = var94;
               ((net.badlion.a.eq)var101.get("prop_snowman_body")).texture = var94;
               ((net.badlion.a.eq)var101.get("prop_snowman_butt")).texture = var94;
            }

            var85.oY.qb.get("Armature").enabled = true;
            var87.oY.qb.get("Armature").enabled = true;

            for (String var92 : var79.qa.keySet()) {
               if (var92.startsWith("emote_") && !var92.endsWith("_IK")) {
                  String var95 = var92.substring(6);
                  int var98 = var95.indexOf(58);
                  if (var98 != -1) {
                     var95 = var95.substring(0, var98);
                  }

                  var12.oT.add(var95);
               }
            }

            for (aDq var93 : var5.buF()) {
               if (var12.oT.contains(var93.bci().id)) {
                  List var96 = var12.oU.computeIfAbsent(var93.bci().id, var0 -> new ArrayList<>());
                  var96.add(var93.bru());
                  var12.a(var93.bci());
                  var12.oV.put(var93.bru(), var93.bci());
                  var12.oW.put(var93.bci().id, var93.bci().looping);
               } else {
                  LOGGER.info("No emote registered for '" + var93.bci().id + "' !");
               }
            }
         } catch (Exception var78) {
            LOGGER.info("Error registering emotes: " + var78.getMessage());
            LOGGER.catching(var78);
            db.jZ = "Error registering emotes: " + ExceptionUtils.getStackTrace(var78);
         }
      }, "emote-model-manager");
   }

   public void fw() {
      db.jp.cU("emote-model-manager");
   }

   private void a(Emote var1) {
      var1.icon = new net.badlion.clientcommon.emotes.emotes.a(db.jd.dY("blc/textures/slideout/emotes/icons/" + var1.id + ".png"), 100, 100);
   }

   public String ab(String var1) {
      Emote var2 = this.ad(var1);
      return var2 == null ? var1 : var2.title;
   }

   public int ac(String var1) {
      List var2 = this.oU.get(var1);
      if (var2 != null && !var2.isEmpty()) {
         return var2.size() > 1 ? (Integer)var2.get(this.random.nextInt(var2.size())) : (Integer)var2.get(0);
      } else {
         return -1;
      }
   }

   public Emote Z(int var1) {
      return this.oV.get(var1);
   }

   public Emote ad(String var1) {
      return this.Z(this.ac(var1));
   }

   public List<Integer> ae(String var1) {
      return this.oU.get(var1);
   }

   public int b(Emote var1) {
      return this.oW.get(var1.id);
   }

   private static eF.a af(String var0) {
      eF.a var3;
      try (InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream(var0)) {
         var3 = eF.c(var1);
      }

      return var3;
   }

   private static List<eF.a> a(aDr var0) {
      ArrayList var1 = new ArrayList();
      int var2 = 0;

      while (true) {
         eF.a var3 = ag(Integer.toString(var2));
         if (var3 == null) {
            var0.buF().stream().map(var0x -> "emote_" + var0x.bci().id).map(net.badlion.a.ek::ag).filter(Objects::nonNull).forEach(var1::add);
            return var1;
         }

         var1.add(var3);
         var2++;
      }
   }

   private static eF.a ag(String var0) {
      String var1 = "/assets/minecraft/common/models/emotes/";

      try (InputStream var2 = net.badlion.clientcommon.util.x.getResourceAsStream(var1 + var0 + ".bobj")) {
         return var2 != null ? eF.c(var2) : null;
      } catch (Exception var17) {
         LOGGER.error("Failed to load new emote from path: {}", var1, var17);
         return null;
      }
   }

   public void ah(String var1) {
      if (!this.oX.contains(var1)) {
         LOGGER.info("Loading prop {}", var1);

         try {
            eF.a var2 = af("assets/minecraft/common/models/props_separated/" + var1 + ".bobj");

            for (eF.b var4 : var2.oZ) {
               var4.pc = this.oP.oY.qb.get(var4.qd);
            }

            this.oP.b(var2);

            for (eF.b var7 : var2.oZ) {
               var7.pc = this.oQ.oY.qb.get(var7.qd);
            }

            this.oQ.b(var2);
            this.oX.add(var1);
            var2.oZ.clear();
            var2.release();
         } catch (Exception var5) {
            LOGGER.error("Error loading prop {}", var1, var5);
         }
      }
   }
}
