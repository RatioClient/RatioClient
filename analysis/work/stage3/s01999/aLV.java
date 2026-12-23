package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentHashMap;
import org.joml.Vector3d;

public class aLV extends aMd {
   private static final aLV cPO = new aLV();
   private static final aMo<aLV.a> cPP = new aLW();
   public static final Map<UI, aLU> cPQ = new ConcurrentHashMap<>();
   private static long tL = -1L;
   private static volatile int cLf = 0;
   private final aMe<List<aLV.a>> cPR = new aMe<>();
   private final aMe<List<aLV.a>> cLD = new aMe<>();
   private final Map<String, Integer> cPS = new HashMap<>();

   public aLV() {
      this.cPR.Y(Collections.emptyList());
      this.cLD.Y(Collections.emptyList());
   }

   @Override
   protected void bEC() {
      this.a("entities", this.cPR, aMp.a(cPP));
      this.a("items", this.cLD, aMp.a(cPP));
   }

   public static void update(int var0) {
      cLf = var0;
   }

   private void bGh() {
      this.cPS.put("minecraft:lava_bucket", 15);
      this.cPS.put("minecraft:blaze_rod", 10);
      this.cPS.put("minecraft:blaze_powder", 10);
      this.cPS.put("minecraft:glowstone_dust", 8);
      this.cPS.put("minecraft:prismarine_crystals", 8);
      this.cPS.put("minecraft:magma_cream", 8);
      this.cPS.put("minecraft:glow_ink_sac", 8);
      this.cPS.put("minecraft:nether_star", 8);

      for (aLV.a var2 : this.cPR.get()) {
         this.cPS.put(var2.cPT + ":" + var2.name, var2.cPU);
      }

      for (aLV.a var4 : this.cLD.get()) {
         this.cPS.put(var4.cPT + ":" + var4.name, var4.cPU);
      }
   }

   private int mT(String var1) {
      if (this.cPS.isEmpty()) {
         this.bGh();
      }

      if (var1 == null) {
         return 0;
      } else {
         Integer var2 = this.cPS.get(var1);
         if (var2 == null) {
            var2 = 0;
         }

         return var2;
      }
   }

   public static void ao(UI var0) {
      if (var0 != null && (!var0.Wz() || var0.lb())) {
         int var1;
         if (var0.WW()) {
            var1 = h(var0.WX());
         } else if (var0.lb()) {
            UP var2 = (UP)var0;
            Vg var3 = var2.a(UF.MAINHAND);
            Vg var4 = var2.a(UF.OFFHAND);
            var1 = Math.max(h(var3.kC()), h(var4.kC()));
         } else {
            var1 = bGk().mT(var0.XN());
         }

         aLU var5 = cPQ.get(var0);
         if (var1 > 0) {
            if (var5 != null) {
               if (var5.jc(var1)) {
                  var5.forceUpdate();
               }
            } else {
               cPQ.put(var0, new aLU(var0, var1));
            }
         } else if (var5 != null) {
            var5.kill();
         }
      }
   }

   public static void bGi() {
      long var0 = System.currentTimeMillis();
      boolean var2 = cLf == 2;
      if (tL == -1L || var0 - tL >= (var2 ? 50 : 500)) {
         tL = var0;
         Iterator var3 = cPQ.entrySet().iterator();

         while (var3.hasNext()) {
            Entry var4 = (Entry)var3.next();
            if (((aLU)var4.getValue()).isDead()) {
               var3.remove();
            }
         }

         ao(db.minecraft.UP());

         for (aLU var5 : cPQ.values()) {
            var5.update(var2);
         }
      }
   }

   public static int au(int var0, int var1, int var2) {
      if (!bGj()) {
         return 0;
      } else {
         int var3 = 0;

         for (aLU var5 : cPQ.values()) {
            Vector3d var6 = var5.bGg();
            double var7 = var5.bGf() / 2.0;
            double var9 = Math.abs(var6.x() - var0) + Math.abs(var6.z() - var2) + Math.abs(var6.y() - var1);
            if (!(var9 > var7)) {
               var3 = (int)Math.max((double)var3, (var7 - var9) * 2.0);
            }
         }

         return var3;
      }
   }

   public static boolean bGj() {
      return cLf != 0;
   }

   private static int h(Ve var0) {
      if (var0 == null) {
         return 0;
      } else {
         aLV var1 = bGk();
         int var2 = var1.mT(var0.XN());
         if (var2 == 0) {
            Yc var3 = db.minecraft.kA();
            if (var3 != null) {
               XW var4 = var3.c(var0);
               var2 = var1.mT(var4.akY());
               if (var2 == 0) {
                  var2 = var4.all().amq();
               }
            }
         }

         return var2;
      }
   }

   private static aLV bGk() {
      aLV var0 = aMb.b("dynamic_lights.properties", aLV.class);
      if (var0 == null) {
         var0 = cPO;
      }

      return var0;
   }

   private static class a {
      private final String cPT;
      private final String name;
      private final int cPU;

      public a(String var1, String var2, int var3) {
         this.cPT = var1;
         this.name = var2;
         this.cPU = var3;
      }
   }
}
