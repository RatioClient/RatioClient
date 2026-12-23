package net.badlion.a;
import mc.*;

import com.google.common.collect.ArrayListMultimap;
import com.google.common.collect.ListMultimap;
import com.google.common.collect.Lists;
import com.google.common.collect.Queues;
import com.google.common.collect.Sets;
import com.google.gson.JsonParseException;
import java.awt.image.BufferedImage;
import java.io.FileNotFoundException;
import java.io.InputStreamReader;
import java.io.Reader;
import java.io.StringReader;
import java.nio.charset.StandardCharsets;
import java.util.ArrayDeque;
import java.util.Collections;
import java.util.HashSet;
import java.util.List;
import java.util.Map;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.lwjgl.util.vector.Vector3f;

public class cy {
   private static final boolean hP = false;
   private static final Vector3f hQ = new Vector3f(0.0F, 0.0F, 0.0F);
   private static final Vector3f hR = new Vector3f(16.0F, 16.0F, 16.0F);
   private static final List<bov> hS = Lists.newArrayList();
   private static final ListMultimap<jy, bgm> hT = ArrayListMultimap.create();
   private static final ListMultimap<jy, bgl> hU = ArrayListMultimap.create();
   private static final Object lock = new Object();
   private static final Logger LOGGER = LogManager.getLogger();

   @aBP
   public static void processTexture(BufferedImage[] var0, jy var1) {
   }

   @aBP
   public static void clearData() {
   }

   @aBP
   public static void registerDefinition(jy var0, List<bgm> var1) {
   }

   @aBP
   public static void registerState(bov var0) {
   }

   @aBP
   public static void loadModels(bni var0) {
   }

   private static void d(bni var0) {
      ArrayDeque var1 = Queues.newArrayDeque();
      HashSet var2 = Sets.newHashSet();

      for (jy var4 : hU.keySet()) {
         var2.add(var4);

         for (bgl var6 : hU.get(var4)) {
            if (var6 != null) {
               jy var7 = var6.e();
               if (var7 != null) {
                  var1.add(var7);
               }
            }
         }
      }

      while (!var1.isEmpty()) {
         jy var9 = (jy)var1.pop();

         try {
            if (!hU.get(var9).isEmpty()) {
               continue;
            }

            b(var0, var9);

            for (bgl var11 : hU.get(var9)) {
               if (var11 != null) {
                  jy var12 = var11.e();
                  if (var12 != null && !var2.contains(var12)) {
                     var1.add(var12);
                  }
               }
            }
         } catch (Exception var8) {
            LOGGER.warn("Unable to load model: '" + var9 + "'", var8);
         }

         var2.add(var9);
      }
   }

   @aBP
   public static void mergeData(Map<bov, bgm.d> var0, Map<jy, bgl> var1) {
   }

   private static bgl a(jy var0, jy var1) {
      net.badlion.a.cq var2 = null;
      int var3 = Integer.MAX_VALUE;

      while (true) {
         jy var4 = var1;
         net.badlion.a.cq var5 = null;
         int var6 = 0;

         while (var4 != null) {
            net.badlion.a.cq var7 = b(var4, var3);
            if (var7 == null) {
               return null;
            }

            if (var2 == null) {
               var2 = var7;
            }

            if (var5 != null) {
               var5.a(var7);
            }

            var5 = var7;
            var6 = Math.max(var7.eq(), var6);
            var4 = var7.e();
         }

         if (var2 == null) {
            return null;
         }

         if (var6 < 1 || !a(var2, var0)) {
            return var2;
         }

         var3 = var6 - 1;
         var2 = null;
      }
   }

   private static boolean a(bgl var0, jy var1) {
      if ("grass".equals(var1.a())) {
         return true;
      } else {
         for (bgh var3 : var0.a()) {
            if (!hQ.equals(var3.a)) {
               return true;
            }

            if (!hR.equals(var3.b)) {
               return true;
            }

            for (cq var7 : cq.values()) {
               bgi var8 = (bgi)var3.c.get(var7);
               if (var8 == null) {
                  return true;
               }

               if (var8.b != null && var8.b != var7) {
                  return true;
               }
            }
         }

         return false;
      }
   }

   private static net.badlion.a.cq b(jy var0, int var1) {
      List var2 = hU.get(var0);

      for (int var3 = Math.min(var2.size() - 1, var1); var3 >= 0; var3--) {
         bgl var4 = (bgl)var2.get(var3);
         if (var4 != null) {
            return new net.badlion.a.cq(var4, var3);
         }
      }

      return null;
   }

   private static void b(bni var0, jy var1) {
      String var2 = var1.a();
      switch (var2) {
         case "builtin/generated":
            hU.put(var1, bot.o);
            return;
         case "builtin/compass":
            hU.put(var1, bot.p);
            return;
         case "builtin/clock":
            hU.put(var1, bot.q);
            return;
         case "builtin/entity":
            hU.put(var1, bot.r);
            return;
         default:
            Object var3;
            if (var2.startsWith("builtin/")) {
               String var4 = var2.substring("builtin/".length());
               String var16 = bot.d.get(var4);
               if (var16 == null) {
                  throw new FileNotFoundException(var1.toString());
               }

               var3 = Collections.singletonList(new StringReader(var16));
            } else {
               List var14 = var0.b(i(var1));
               var3 = Lists.newArrayList();

               for (bnh var6 : var14) {
                  int var7 = var6.getResourcePackPosition();

                  while (var3.size() <= var7) {
                     var3.add(null);
                  }

                  InputStreamReader var8 = new InputStreamReader(var6.b(), StandardCharsets.UTF_8);
                  var3.set(var7, var8);
               }
            }

            List var15 = hU.get(var1);
            var15.addAll(Collections.nCopies(var3.size(), null));

            for (int var18 = 0; var18 < var3.size(); var18++) {
               Reader var19 = (Reader)var3.get(var18);
               if (var19 != null) {
                  try {
                     bgl var20 = bgl.a(var19);
                     var20.b = var1.toString();
                     var15.set(var18, var20);
                  } catch (JsonParseException var12) {
                     var12.printStackTrace();
                  } finally {
                     var19.close();
                  }
               }
            }
      }
   }

   private static jy h(jy var0) {
      return new jy(var0.b(), "blockstates/" + var0.a() + ".json");
   }

   private static jy i(jy var0) {
      return new jy(var0.b(), "models/" + var0.a() + ".json");
   }
}
