package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Map.Entry;
import java.util.concurrent.CompletableFuture;
import java.util.concurrent.ConcurrentHashMap;
import java.util.concurrent.atomic.AtomicBoolean;
import java.util.function.Consumer;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Vector2d;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;

public class aeC {
   private static final Logger LOGGER = LogManager.getLogger(aeC.class);
   public static int aZQ;
   private final aeG aXv;
   private final adU distantHorizons;
   private final aeF aZR;
   private final aer aZS;
   private final Map<adV, adW> aZT = new HashMap<>();
   private final Map<adV, aeA> aZU = new HashMap<>();
   private final Map<adV, aeB> aZV = new ConcurrentHashMap<>();
   private final List<aeB> aZW = new ArrayList<>();
   private final List<CompletableFuture<Void>> aZX = new ArrayList<>();
   private final boolean aZF;
   private final AtomicBoolean aZY = new AtomicBoolean(false);
   private final aez aZZ = new aez();
   private net.badlion.clientcommon.manager.buffer.g aZv;
   private aew baa;
   private volatile boolean bab;
   private Vector3dc bac;
   private int renderDistance;

   public aeC(aeG var1, adU var2, boolean var3) {
      this.aXv = var1;
      this.distantHorizons = var2;
      this.aZR = new aeF(this, var1);
      this.aZS = new aer(this, var1);
      this.aZF = var3;
   }

   public void KO() {
      if (db.minecraft.kA() != null && db.minecraft.UP() != null && db.minecraft.Vt()) {
         if (!this.bab) {
            this.bab = true;
            adT.aXj.execute(() -> {
               try {
                  this.avE();
               } catch (Exception var5) {
                  LOGGER.throwing(var5);
               } finally {
                  this.bab = false;
               }
            });
         }

         Vector3d var1 = db.minecraft.UP().Zm();
         this.aZW.sort(Comparator.comparingDouble(var1x -> var1x.f(var1)));
      }
   }

   public void a(eL var1) {
      db.jp.b(() -> {
         adV var2 = adV.bh(var1.kx().getX(), var1.kx().getZ());
         this.aXv.aa(db.minecraft.kA().ani().getId(), var2.auT(), var2.auU());
      }, 25L);
   }

   private void avE() {
      int var1 = this.auH();
      Vector3d var2 = db.minecraft.UP().Zm();
      this.renderDistance = var1;
      this.bac = var2;
      ArrayList var3 = new ArrayList();

      for (Entry var5 : this.aZU.entrySet()) {
         if (((adV)var5.getKey()).c(var2) > var1 * var1 * 16 * 16) {
            var3.add(var5.getKey());
         }
      }

      for (adV var20 : var3) {
         this.aZT.remove(var20);
         aeA var6 = this.aZU.remove(var20);
         adV var7 = var20.es(8);
         aeB var8 = this.aZV.get(var7);
         if (var8 != null) {
            db.jp.m(() -> {
               var6.delete();
               var8.c(var6);
               if (var8.avB()) {
                  this.aZW.remove(var8);
                  this.aZV.remove(var7);
               }
            });
         }
      }

      this.aZR.d(var2);
      this.aZS.d(var2);
      long var19 = System.currentTimeMillis();

      while (System.currentTimeMillis() - var19 < 1000L) {
         if (this.isShuttingDown()) {
            return;
         }

         this.aZR.avb();
         this.aZS.avb();

         try {
            Thread.sleep(50L);
         } catch (InterruptedException var17) {
            throw new RuntimeException(var17);
         }
      }

      int var21 = (int)(var2.x() / 64.0);
      int var22 = (int)(var2.z() / 64.0);
      int var23 = var1 / 4;
      double var9 = Double.MAX_VALUE;

      for (int var11 = -var23 + var21; var11 < var23 + var21; var11++) {
         for (int var12 = -var23 + var22; var12 < var23 + var22; var12++) {
            adV var13 = adV.bg(var11 * 4, var12 * 4);
            if (var13.c(var2) > var1 * var1 * 16 * 16) {
               double var14 = var13.c(var2);
               var9 = Math.min(var9, var14);
            } else {
               aeA var25 = this.aZU.get(var13);
               if (var25 == null) {
                  double var15 = var13.c(var2);
                  var9 = Math.min(var9, var15);
               } else if (var25.getScale() == 0 || var25.avw() == null) {
                  double var26 = var13.c(var2);
                  var9 = Math.min(var9, var26);
               }
            }
         }
      }

      double var24 = Math.sqrt(var9) - 48.0;
      db.jp.m(() -> {
         this.distantHorizons.aXy.d(Math.min((double)adU.aef(), var24), 0L);
         this.distantHorizons.aXy.d(var24, 500L);
         this.distantHorizons.aXx = new Vector2d(var2.x(), var2.z());
      });
   }

   private int auH() {
      return this.distantHorizons.auH();
   }

   public void b(aev var1) {
      if (!this.isShuttingDown()) {
         net.badlion.clientcommon.manager.buffer.g var2 = this.Nr();
         GL30.glBindVertexArray(var2.MC());
         GL15.glBindBuffer(34962, var2.Mx());

         for (aeB var4 : this.aZW) {
            if (var4.b(var2)) {
               this.baa = null;
            }
         }

         aew var9 = aew.avl();
         boolean var10 = adU.auL() && var9.a(this.baa);
         if (!var10) {
            this.baa = var9;
         }

         Wj.aLJ.setup();
         this.aZZ.eO(var10);
         this.aZZ.eP(this.aZF);
         GL30.glBindVertexArray(var2.MC());
         GL15.glBindBuffer(34962, var2.Mx());
         int var5;
         if (!this.aZZ.auJ()) {
            int var6 = this.aZW.stream().mapToInt(aeB::avq).max().orElse(0);
            Pair var7 = db.jh.dc(var6);
            GL15.glBindBuffer(34963, (Integer)var7.getA());
            var5 = (Integer)var7.getB();
         } else {
            var5 = 0;
         }

         if (!var10) {
            Vector3dc var11 = db.ja.afe();

            for (aeB var8 : this.aZW) {
               var8.a(this.aZZ.c(var8.avC()), var11);
            }

            this.aZZ.avu();
         }

         GL30.glBindVertexArray(var2.MC());
         GL15.glBindBuffer(34962, var2.Mx());
         Wj.aLM.setup();
         this.aZZ.a(var5, var1);
         Wj.aLM.clear();
         Wj.aLL.setup();
         this.aZZ.b(var5, var1);
         Wj.aLL.clear();
         GL30.glBindVertexArray(db.iW.aeI());
         Wj.aLJ.clear();
      }
   }

   private net.badlion.clientcommon.manager.buffer.g Nr() {
      if (this.aZv == null) {
         this.aZv = new net.badlion.clientcommon.manager.buffer.g("distanthorizons-vertex", 200000000L, () -> {
            this.baa = null;
            aZQ++;
            int var1 = this.aZF ? 17 : 10;
            GL20.glEnableVertexAttribArray(0);
            GL30.glVertexAttribIPointer(0, 3, 5122, var1, 3L);
            GL20.glEnableVertexAttribArray(1);
            GL20.glVertexAttribPointer(1, 3, 5121, true, var1, 0L);
            GL20.glEnableVertexAttribArray(2);
            GL30.glVertexAttribIPointer(2, 1, 5120, var1, 9L);
            if (this.aZF) {
               GL33.glVertexAttribDivisor(0, 1);
               GL33.glVertexAttribDivisor(1, 1);
               GL20.glEnableVertexAttribArray(2);
               GL30.glVertexAttribIPointer(2, 4, 5120, var1, 20L);
               GL33.glVertexAttribDivisor(2, 1);
            }
         });
      }

      return this.aZv;
   }

   public boolean isShuttingDown() {
      return this.aZY.get();
   }

   public void delete() {
      this.aZY.set(true);

      for (aeB var2 : this.aZW) {
         var2.delete();
      }

      this.baa = null;
      this.aZW.clear();
      this.aZT.clear();
      this.aZU.clear();
      this.aZV.clear();
      if (this.aZv != null) {
         this.aZv.delete();
         this.aZv = null;
      }

      this.aZZ.delete();
   }

   public aeA e(adV var1) {
      adW var2 = this.aZT.computeIfAbsent(var1, adW::new);
      return this.aZU.computeIfAbsent(var1, var2x -> {
         adV var3 = var2x.es(8);
         adV var4 = var3.es(63);
         aeB var5 = this.aZV.computeIfAbsent(var3, var2xx -> {
            aeB var3x = new aeB(var4);
            db.jp.m(() -> this.aZW.add(var3x));
            return var3x;
         });
         aeA var6 = new aeA(var2, var4);
         db.jp.m(() -> var5.b(var6));
         return var6;
      });
   }

   public void d(Consumer<aeA> var1) {
      int var2 = (int)(this.bac.x() / 64.0);
      int var3 = (int)(this.bac.z() / 64.0);
      int var4 = this.renderDistance / 4;

      for (int var5 = -var4 + var2; var5 < var4 + var2; var5++) {
         for (int var6 = -var4 + var3; var6 < var4 + var3; var6++) {
            adV var7 = adV.bg(var5 * 4, var6 * 4);
            if (!(var7.c(this.bac) > this.renderDistance * this.renderDistance * 16 * 16)) {
               var1.accept(this.e(var7));
            }
         }
      }
   }

   public boolean auJ() {
      return this.aZF;
   }
}
