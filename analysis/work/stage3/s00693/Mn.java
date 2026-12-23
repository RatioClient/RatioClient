package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.ArrayDeque;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.List;
import java.util.Map;
import java.util.Queue;
import java.util.Map.Entry;
import java.util.concurrent.ConcurrentLinkedQueue;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;
import java.util.concurrent.locks.ReentrantLock;
import java.util.function.Consumer;
import java.util.function.Function;
import net.badlion.clientcommon.util.Internals;
import net.badlion.clientcommon.util.Pair;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;
import org.joml.Matrix3f;
import org.joml.Vector3f;
import org.joml.Vector3i;
import org.joml.Vector4f;
import org.joml.Vector4i;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;
import org.lwjgl.opengl.GL33;
import org.lwjgl.opengl.GL43;
import org.lwjgl.opengl.GL45;

public class Mn implements LX {
   public static final Logger LOGGER = LogManager.getLogger(Mn.class);
   public static final int avx = 8;
   public static final int avy = 8;
   public static final float avz = 0.001953125F;
   public static int avA = -1;
   public boolean initialized = false;
   public net.badlion.clientcommon.manager.buffer.g avB;
   private final Map<Vector3i, Mn.b>[] auw = new HashMap[LZ.VALUES.length];
   private final int[] avC = new int[LZ.VALUES.length];
   private final List<Mn.d>[] avD = new List[LZ.VALUES.length];
   private final net.badlion.clientcommon.util.aJ avE = new net.badlion.clientcommon.util.aJ();
   private final Consumer<Boolean> atA;
   private boolean auz = false;
   private ExecutorService avF;
   private final Queue<Mm> avG = new ConcurrentLinkedQueue<>();
   private int[] avH;
   private final Queue<Mo> avI = new ArrayDeque<>();
   private final List<Mo> avJ = new ArrayList<>();
   private int avK = 0;
   private Vector3i auu = new Vector3i();
   private Vector3i auv = new Vector3i();

   public Mn(Consumer<Boolean> var1) {
      if (avA == -1) {
         avA = GL11.glGetInteger(35883);
         LOGGER.info("Max texture buffer size {}", avA);
      }

      this.atA = var1;
      int var2 = 0;

      for (int var3 = this.auw.length; var2 < var3; var2++) {
         this.auw[var2] = new HashMap<>();
         this.avD[var2] = new ArrayList<>();
      }
   }

   public void init() {
      if (!this.initialized) {
         this.avH = new int[14336];
         int[] var1 = this.avH;
         int var2 = 0;

         for (int var3 = var1.length; var2 < var3; var2++) {
            if (var2 % 4 == 0) {
               var1[var2] = 4;
            }
         }

         this.avF = Executors.newFixedThreadPool(Math.max(Runtime.getRuntime().availableProcessors() - 1, 1));
         this.avB = new net.badlion.clientcommon.manager.buffer.g("", 1000000L, () -> {
            GL20.glEnableVertexAttribArray(0);
            GL30.glVertexAttribIPointer(0, 2, 5125, 8, 0L);
            GL33.glVertexAttribDivisor(0, 1);
         });
         var2 = 0;

         for (int var5 = this.avC.length; var2 < var5; var2++) {
            this.avC[var2] = GL45.glCreateBuffers();
         }

         this.initialized = true;
      }
   }

   @Override
   public void a(Vector3i var1, LZ var2, ByteBuffer var3, ByteBuffer var4, int var5, int[] var6) {
      if (var3 != null) {
         this.init();
         long var7 = Internals.UNSAFE.allocateMemory(var3.remaining());
         Internals.UNSAFE.copyMemory(aJv.getAddress(var3), var7, var3.remaining());
         ByteBuffer var9 = aJv.e(var7, var3.remaining());
         ByteBuffer var10 = null;
         if (var4 != null) {
            long var11 = Internals.UNSAFE.allocateMemory(var4.remaining());
            Internals.UNSAFE.copyMemory(aJv.getAddress(var4), var11, var4.remaining());
            var10 = aJv.e(var11, var4.remaining());
         }

         Object var13 = var10 == null ? new Mn.a(var3) : new Mn.g(var10, var5);
         Mi var12 = new Mi(var9, var10);
         this.a(var1, var2, var12, var6, (Mn.e)var13);
      }
   }

   public void a(Vector3i var1, LZ var2, Mi var3, int[] var4, Mn.e var5) {
      int var6 = var1.x >> 4;
      int var7 = var1.y >> 4;
      int var8 = var1.z >> 4;
      int var9 = (int)Math.floor(var6 / 8.0F);
      int var10 = (int)Math.floor(var7 / 8.0F);
      int var11 = (int)Math.floor(var8 / 8.0F);
      Mn.b var12 = this.auw[var2.ordinal()].computeIfAbsent(new Vector3i(var9, var10, var11), var1x -> new Mn.b(this::NK));
      int var13 = var6 - var9 * 8;
      int var14 = var7 - var10 * 8;
      int var15 = var8 - var11 * 8;
      if (var3.auX.remaining() == 0) {
         net.badlion.clientcommon.manager.buffer.g.a var18 = var12.A(var13, var14, var15);
         if (var18 != null) {
            this.avB.a(var18);
         }
      } else {
         int var16 = var5.NB();
         if (var16 == 0) {
            net.badlion.clientcommon.manager.buffer.g.a var19 = var12.A(var13, var14, var15);
            if (var19 != null) {
               this.avB.a(var19);
            }
         } else {
            Ml var17 = new Ml(var13, var14, var15, var3, var12, var5, this.avG, var2);
            this.avF.submit(var17);
            this.avK++;
         }
      }
   }

   public void NJ() {
      if (!this.avG.isEmpty()) {
         if (this.avG.size() >= this.avK / 2 || this.avG.size() >= 25) {
            LinkedList var2 = new LinkedList();

            Mm var1;
            while ((var1 = this.avG.poll()) != null) {
               if (var1.NI()) {
                  try {
                     var1.a(this);
                     this.auz = true;
                  } finally {
                     var1.free();
                     this.avK--;
                  }
               } else {
                  var2.add(var1);
               }
            }

            this.avG.addAll(var2);
         }
      }
   }

   @Override
   public void a(Vector3i var1, LZ var2) {
      int var3 = var1.x >> 4;
      int var4 = var1.y >> 4;
      int var5 = var1.z >> 4;
      int var6 = (int)Math.floor(var3 / 8.0F);
      int var7 = (int)Math.floor(var4 / 8.0F);
      int var8 = (int)Math.floor(var5 / 8.0F);
      Mn.b var9 = this.auw[var2.ordinal()].get(new Vector3i(var6, var7, var8));
      if (var9 != null) {
         int var10 = var3 - var6 * 8;
         int var11 = var4 - var7 * 8;
         int var12 = var5 - var8 * 8;
         net.badlion.clientcommon.manager.buffer.g.a var13 = var9.A(var10, var11, var12);
         if (var13 != null) {
            this.avB.a(var13);
         }
      }
   }

   @Override
   public void MP() {
      if (this.initialized) {
         this.avB.delete();
         int var1 = 0;

         for (int var2 = this.auw.length; var1 < var2; var1++) {
            for (Mn.b var4 : this.auw[var1].values()) {
               var4.free();
            }

            this.auw[var1] = new HashMap<>();
         }

         for (List var15 : this.avD) {
            var15.clear();
         }

         for (int var16 : this.avC) {
            GL15.glDeleteBuffers(var16);
         }

         for (Runnable var14 : this.avF.shutdownNow()) {
            if (var14 instanceof Ml) {
               ((Ml)var14).free();
            }
         }

         Mm var11;
         while ((var11 = this.avG.poll()) != null) {
            var11.free();
         }

         this.avH = null;
         this.initialized = false;
         this.avK = 0;
      }
   }

   @Override
   public void MQ() {
      UI var1 = db.minecraft.Vj();
      if (var1 != null) {
         int var2 = XG.w(var1.lO()) >> 4;
         int var3 = XG.w(var1.lQ()) >> 4;
         int var4 = db.minecraft.getGameSettings().agq() + 2;
         Vector3i var5 = new Vector3i(var2 - var4, 0, var3 - var4);
         Vector3i var6 = new Vector3i(var2 + var4, 0, var3 + var4);
         if (!this.auu.equals(var5) || !this.auv.equals(var6)) {
            this.auu = var5;
            this.auv = var6;
            Vector3i var7 = new Vector3i();
            ArrayList var8 = new ArrayList();
            int var9 = 0;

            for (int var10 = LZ.VALUES.length; var9 < var10; var9++) {
               Iterator var11 = this.auw[var9].entrySet().iterator();

               while (var11.hasNext()) {
                  Entry var12 = (Entry)var11.next();
                  Vector3i var13 = (Vector3i)var12.getKey();
                  Vector3i var14 = new Vector3i();
                  var13.mul(8, var14);
                  Mn.b var15 = (Mn.b)var12.getValue();
                  net.badlion.clientcommon.manager.buffer.g.a[] var16 = var15.avO;
                  var8.clear();
                  int var17 = 0;

                  for (int var18 = var15.avO.length; var17 < var18; var17++) {
                     if (var16[var17] != null) {
                        Mn.b.b(var7, var17);
                        var7.add(var14);
                        if (var5.x >= var7.x || var6.x <= var7.x || var5.z >= var7.z || var6.z <= var7.z) {
                           var8.add(var17);
                        }
                     }
                  }

                  if (var15.size == var8.size()) {
                     var11.remove();
                     var15.free();
                  } else {
                     for (Integer var21 : var8) {
                        net.badlion.clientcommon.manager.buffer.g.a var19 = var15.bI(var21);
                        this.avB.a(var19);
                     }
                  }
               }
            }
         }
      }
   }

   @Override
   public void a(Mo[] var1) {
      this.init();
      int var2;
      int var3;
      int var4;
      if (db.minecraft.getGameSettings().ahf() > 0) {
         var2 = XG.w(net.badlion.clientcommon.util.T.cDX / 16.0);
         var3 = XG.w(net.badlion.clientcommon.util.T.cDY / 16.0);
         var4 = XG.w(net.badlion.clientcommon.util.T.cDZ / 16.0);
      } else {
         UI var5 = db.minecraft.Vj();
         float var6 = db.getInstance().getWrapper().getActiveModProfile().getAnimations().Zq();
         var2 = XG.w(var5.lO() / 16.0);
         var3 = XG.w((var5.lP() + var6) / 16.0);
         var4 = XG.w(var5.lQ() / 16.0);
      }

      Vector3i var40 = new Vector3i();
      Ms var41 = new Ms();
      int var7 = 0;

      label90:
      for (int var8 = LZ.VALUES.length; var7 < var8; var7++) {
         var41.clear();
         Mo var9 = var1[var7];
         List var10 = this.avD[var7];
         var10.clear();
         if (var9.size() != 0) {
            int[] var11 = var9.data();
            float var12 = 0.125F;
            byte var13 = 0;
            int var14 = var9.size();

            while (true) {
               int var15;
               int var16;
               int var17;
               int var18;
               int var19;
               int var20;
               Mn.c var21;
               while (true) {
                  if (var13 >= var14) {
                     net.badlion.clientcommon.util.aJ var42 = this.avE;
                     Ms.a var43 = var41.NW();
                     var42.clear();

                     while (var43.hasNext()) {
                        Vector3i var44 = var43.NX();
                        Mn.c var45 = (Mn.c)var43.next();
                        var17 = var45.avY.size();
                        if (var17 != 0) {
                           var18 = var42.getByteBuffer().position();
                           var42.g(var45.avY.data(), 0, var17);
                           ((Buffer)var42.getByteBuffer()).position(var18 + var17 * 4);
                           Mn.d var48 = new Mn.d(var18, var17 / 4, new Vector3i(var44), var45.avo);
                           var10.add(var48);
                        }
                     }

                     var42.flip();
                     GL45.glNamedBufferData(this.avC[var7], var42.getByteBuffer(), 35044);
                     this.avI.addAll(this.avJ);
                     this.avJ.clear();
                     continue label90;
                  }

                  var15 = var11[var13] >> 4;
                  var16 = var11[var13 + 1] >> 4;
                  var17 = var11[var13 + 2] >> 4;
                  var13 += 3;
                  var18 = (int)Math.floor(var15 * var12);
                  var19 = (int)Math.floor(var16 * var12);
                  var20 = (int)Math.floor(var17 * var12);
                  var21 = (Mn.c)var41.F(var18, var19, var20);
                  if (var21 != null) {
                     break;
                  }

                  Mn.b var22 = this.auw[var7].get(var40.set(var18, var19, var20));
                  if (var22 != null) {
                     Mo var23 = this.avI.poll();
                     if (var23 == null) {
                        var23 = new Mo(16);
                     } else {
                        var23.clear();
                     }

                     this.avJ.add(var23);
                     var21 = new Mn.c(var22, var23);
                     var41.a(var18, var19, var20, var21);
                     break;
                  }
               }

               int var49 = var15 - var18 * 8;
               int var50 = var16 - var19 * 8;
               int var24 = var17 - var20 * 8;
               Mn.b var25 = var21.avo;
               net.badlion.clientcommon.manager.buffer.g.a var26 = var25.B(var49, var50, var24);
               if (var26 != null) {
                  int[] var27 = var25.C(var49, var50, var24);
                  Mo var28 = var21.avY;
                  if (var27 != null) {
                     int var29 = ~(var16 - var3 >>> 31) & 1;
                     int var30 = (~(var3 - var16 >>> 31) & 1) << 1;
                     int var31 = (~(var17 - var4 >>> 31) & 1) << 2;
                     int var32 = (~(var4 - var17 >>> 31) & 1) << 3;
                     int var33 = (~(var15 - var2 >>> 31) & 1) << 4;
                     int var34 = (~(var2 - var15 >>> 31) & 1) << 5;
                     int var35 = var29 | var30 | var31 | var32 | var33 | var34;
                     int var36 = (int)(var26.getAddress() / 8L);

                     for (int var37 = 0; var37 < 6 && var35 > 0; var37++) {
                        int var38 = var35 & 1;
                        int var39 = var27[var37];
                        if (var38 * var39 > 0) {
                           var28.l(4, var39, 0, var36);
                        }

                        var36 += var39;
                        var35 >>= 1;
                     }

                     if (var27[6] != 0) {
                        var28.l(4, var27[6], 0, var36);
                     }
                  } else {
                     var28.l(4, (int)(var26.getSize() / 8L), 0, (int)(var26.getAddress() / 8L));
                  }
               }
            }
         }
      }
   }

   @Override
   public void a(LZ var1, int var2, double var3, double var5, double var7, boolean var9) {
      this.init();
      if (var1 == LZ.SOLID) {
         this.NJ();
         if (this.auz) {
            this.atA.accept(false);
            this.auz = false;
         }
      }

      List var10 = this.avD[var1.ordinal()];
      if (!var10.isEmpty()) {
         GL15.glBindBuffer(36671, this.avC[var1.ordinal()]);
         GL30.glBindVertexArray(this.avB.MC());

         for (Mn.d var12 : var10) {
            Mn.b var13 = var12.avo;
            GL45.glBindTextureUnit(1, var13.avV.NT());
            GL45.glBindTextureUnit(3, var13.avU.NT());
            GL45.glBindTextureUnit(4, var13.avT.NT());
            GL45.glBindTextureUnit(5, var13.avS.NT());
            Vector3i var14 = var12.avZ;
            int var15 = var14.x * 16 * 8;
            int var16 = var14.y * 16 * 8;
            int var17 = var14.z * 16 * 8;
            GL20.glUniform3f(var2, (float)(var15 - var3), (float)(var16 - var5), (float)(var17 - var7));
            GL43.glMultiDrawArraysIndirect(5, var12.offset, var12.atL, 16);
         }

         GL30.glBindVertexArray(db.iW.aeI());
         GL15.glBindBuffer(36671, 0);
         GL45.glBindTextureUnit(1, 0);
         GL45.glBindTextureUnit(3, 0);
         GL45.glBindTextureUnit(4, 0);
         GL45.glBindTextureUnit(5, 0);
      }
   }

   @Override
   public List<String> MR() {
      return Collections.emptyList();
   }

   public static float bD(float var0) {
      return Math.round(var0 / 0.001953125F) * 0.001953125F;
   }

   public static byte bE(float var0) {
      return (byte)((int)(XG.v(var0, -1.0F, 1.0F) * 127.0F) & 0xFF);
   }

   public static void a(IntBuffer var0, int var1, int var2, int var3, int var4) {
      var2 &= 63;
      var3 &= 63;
      var2 <<= 26;
      var3 <<= 26;
      var1 &= 67108863;
      var4 &= 67108863;
      var0.put(var2 | var1);
      var0.put(var3 | var4);
   }

   public void NK() {
      dF var1 = db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig();
      var1.getExperimentalWorldOptimizations().setValue(false);
      db.jr.onSettingsChanged();
      db.minecraft.Vg();
      db.getInstance()
         .fJ()
         .a(new aHI().lM(LC.b("Experimental chunk optimizations disabled!")).lN(LC.b("Color or texture buffers overflowed!")).a(aHH.a.INFO).byS());
   }

   public static void a(IntBuffer var0, Mn.f var1, int var2, int var3) {
      var2 &= 32767;
      var3 &= 65535;
      int var4 = var1.awe[0] != var1.awe[2] ? 1 : 0;
      int var5 = var4 << 31 | var2 << 16 | var3;
      var0.put(var5);
      var0.put(var1.asr);
   }

   public static int a(Pair<Float, Float> var0, Mq var1, Matrix3f var2, Vector3f var3, int var4) {
      float var5 = (Float)var0.getA();
      float var6 = (Float)var0.getB();
      float[] var7 = var1.amn;
      var3.set(var7[0], var7[1], var7[2]);
      var2.transform(var3);
      int var8 = Math.round(Math.abs(var3.x - var5));
      int var9 = Math.round(Math.abs(var3.y - var6));
      int var10 = var9 * var4 + var8;
      var3.set(var7[3], var7[4], var7[5]);
      var2.transform(var3);
      var8 = Math.round(Math.abs(var3.x - var5));
      var9 = Math.round(Math.abs(var3.y - var6));
      int var11 = var9 * var4 + var8;
      var3.set(var7[6], var7[7], var7[8]);
      var2.transform(var3);
      var8 = Math.round(Math.abs(var3.x - var5));
      var9 = Math.round(Math.abs(var3.y - var6));
      int var12 = var9 * var4 + var8;
      var3.set(var7[9], var7[10], var7[11]);
      var2.transform(var3);
      var8 = Math.round(Math.abs(var3.x - var5));
      var9 = Math.round(Math.abs(var3.y - var6));
      int var13 = var9 * var4 + var8;
      return Math.min(Math.min(var10, var11), Math.min(var12, var13));
   }

   public static Pair<Float, Float> a(Mq var0, Matrix3f var1, Vector3f var2, int var3) {
      float[] var4 = var0.amn;
      int var5 = var3 * 3;
      var2.set(var4[var5], var4[var5 + 1], var4[var5 + 2]);
      var1.transform(var2);
      return Pair.of(var2.x, var2.y);
   }

   public static int a(Mq.a var0, Matrix3f var1, Vector3f var2) {
      float var3 = 0.0F;
      float var4 = 0.0F;
      float var5 = 0.0F;
      float var6 = 0.0F;
      boolean var7 = false;
      float[] var8 = var0.amn;

      for (int var9 = 0; var9 < 4; var9++) {
         int var10 = var9 * 3;
         var2.set(var8[var10], var8[var10 + 1], var8[var10 + 2]);
         var1.transform(var2);
         if (!var7) {
            var3 = var2.x;
            var4 = var2.y;
            var5 = var2.x;
            var6 = var2.y;
            var7 = true;
         } else {
            var3 = Math.min(var2.x, var3);
            var4 = Math.min(var2.y, var4);
            var5 = Math.max(var2.x, var5);
            var6 = Math.max(var2.y, var6);
         }
      }

      float var21 = 0.0F;
      float var22 = 0.0F;
      float var11 = 0.0F;
      float var12 = 0.0F;
      boolean var13 = false;
      var8 = var0.awn.get(0).amn;

      for (int var14 = 0; var14 < 4; var14++) {
         int var15 = var14 * 3;
         var2.set(var8[var15], var8[var15 + 1], var8[var15 + 2]);
         var1.transform(var2);
         if (!var13) {
            var21 = var2.x;
            var22 = var2.y;
            var11 = var2.x;
            var12 = var2.y;
            var13 = true;
         } else {
            var21 = Math.min(var2.x, var21);
            var22 = Math.min(var2.y, var22);
            var11 = Math.max(var2.x, var11);
            var12 = Math.max(var2.y, var12);
         }
      }

      float var23 = var5 - var3;
      float var24 = var6 - var4;
      float var16 = var11 - var21;
      float var17 = var12 - var22;
      int var18 = Math.round(var23 / var16);
      int var19 = Math.round(var24 / var17);
      return (var18 & 65535) << 16 | var19 & 65535;
   }

   public static List<String> Nf() {
      ArrayList var0 = new ArrayList();
      if (!db.iW.aeG()) {
         var0.add(LC.b("Your machine does not support opengl 4.5"));
      }

      if (!db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getWorldOptimization().getValue()) {
         var0.add(LC.b("Chunk Optimizations must be enabled."));
      }

      if (db.getInstance().getWrapper().getActiveModProfile().getShaders().isEnabled()) {
         var0.add(LC.b("BLC Shaders is active"));
      }

      if (WF.aid()) {
         var0.add(LC.b("Render Regions is active"));
      }

      if (WF.aif()) {
         var0.add(LC.b("Shaders is active"));
      }

      if (WF.aie()) {
         var0.add(LC.b("Antialiasing is active"));
      }

      if (WF.aih()) {
         var0.add(LC.b("Anisotropic Filtering is active"));
      }

      return var0;
   }

   public static class a implements Mn.e {
      int offset;
      int avL;

      public a(ByteBuffer var1) {
         int var2 = var1.remaining() / 32;
         this.avL = var2 / 4;
      }

      @Override
      public int getOffset() {
         return this.offset;
      }

      @Override
      public void NL() {
         this.offset += 128;
      }

      @Override
      public int NB() {
         return this.avL;
      }
   }

   public static class b {
      public static final int avM = 64;
      public static final int avN = 512;
      private final net.badlion.clientcommon.manager.buffer.g.a[] avO = new net.badlion.clientcommon.manager.buffer.g.a[512];
      private final int[][] avP = new int[512][];
      private final int[] avQ = new int[512];
      private final int[] avR = new int[512];
      public final Mr avS;
      public final Mr avT;
      public final Mr avU;
      public final Mr avV;
      private final Map<Vector4f, Integer> avW = new HashMap<>();
      private final Map<Vector4i, Integer> avX = new HashMap<>();
      private final ReentrantLock arC = new ReentrantLock();
      public long avw = 0L;
      public long ie = 0L;
      public int size = 0;

      public b(Runnable var1) {
         this.avS = new Mr(33340, 131072, Mn.avA, var1);
         this.avT = new Mr(34837, 393216, Mn.avA, var1);
         this.avV = new Mr(34836, 1048576, 1048576, var1);
         this.avU = new Mr(36208, 524288, 524288, var1);
         Arrays.fill(this.avQ, -1);
         Arrays.fill(this.avR, -1);
      }

      public int j(int var1, int var2, int var3, int var4) {
         int var5 = D(var1, var2, var3);
         int var6 = this.avQ[var5];
         if (var6 != -1) {
            this.avS.bM(var6);
         }

         int var7 = this.avS.bK(var4 * 8);
         this.avQ[var5] = var7;
         return var7;
      }

      public int k(int var1, int var2, int var3, int var4) {
         int var5 = D(var1, var2, var3);
         int var6 = this.avR[var5];
         if (var6 != -1) {
            this.avT.bM(var6);
         }

         int var7 = this.avT.bK(var4 * 48);
         this.avR[var5] = var7;
         return var7;
      }

      public net.badlion.clientcommon.manager.buffer.g.a A(int var1, int var2, int var3) {
         return this.bI(D(var1, var2, var3));
      }

      public net.badlion.clientcommon.manager.buffer.g.a bI(int var1) {
         net.badlion.clientcommon.manager.buffer.g.a var2 = this.avO[var1];
         if (var2 != null) {
            this.size--;
         }

         this.avO[var1] = null;
         this.avP[var1] = null;
         int var3 = this.avQ[var1];
         if (var3 != -1) {
            this.avQ[var1] = -1;
            this.avS.bM(var3);
         }

         int var4 = this.avR[var1];
         if (var4 != -1) {
            this.avR[var1] = -1;
            this.avT.bM(var4);
         }

         return var2;
      }

      public net.badlion.clientcommon.manager.buffer.g.a B(int var1, int var2, int var3) {
         int var4 = D(var1, var2, var3);
         return this.avO[var4];
      }

      public void a(int var1, int var2, int var3, net.badlion.clientcommon.manager.buffer.g.a var4) {
         int var5 = D(var1, var2, var3);
         boolean var6 = this.avO[var5] != null;
         this.avO[var5] = var4;
         if (!var6) {
            this.size++;
         }
      }

      public int[] C(int var1, int var2, int var3) {
         int var4 = D(var1, var2, var3);
         return this.avP[var4];
      }

      public void a(int var1, int var2, int var3, int[] var4) {
         int var5 = D(var1, var2, var3);
         this.avP[var5] = var4;
      }

      private static int D(int var0, int var1, int var2) {
         return var1 * 64 + var2 * 8 + var0;
      }

      public static void b(Vector3i var0, int var1) {
         int var2 = var1 % 64;
         var0.x = var2 % 8;
         var0.y = var1 / 64;
         var0.z = var2 / 8;
      }

      public void free() {
         this.avS.delete();
         this.avT.delete();
         this.avU.delete();
         this.avV.delete();
         this.avW.clear();
         this.avX.clear();
      }

      public Map<Vector4i, Integer> NM() {
         return this.avX;
      }

      public Map<Vector4f, Integer> NN() {
         return this.avW;
      }

      public void lock() {
         this.arC.lock();
      }

      public void release() {
         this.arC.unlock();
      }
   }

   public static class c {
      public Mn.b avo;
      public Mo avY;

      public c(Mn.b var1, Mo var2) {
         this.avo = var1;
         this.avY = var2;
      }
   }

   public static class d {
      public final long offset;
      public final int atL;
      public final Vector3i avZ;
      public Mn.b avo;

      public d(long var1, int var3, Vector3i var4, Mn.b var5) {
         this.offset = var1;
         this.atL = var3;
         this.avZ = var4;
         this.avo = var5;
      }
   }

   public interface e {
      int getOffset();

      void NL();

      int NB();
   }

   public static class f {
      public int awa;
      public int awb;
      public int awc;
      public int awd;
      public int asr;
      public float[] awe;

      public f(int var1, int var2, int var3, int var4, int var5, float[] var6) {
         this.awa = var1;
         this.awb = var2;
         this.awc = var3;
         this.awd = var4;
         this.asr = var5;
         this.awe = var6;
      }
   }

   public static class g implements Mn.e {
      private final Function<Integer, Integer> awf;
      int avL;
      int awg;

      public g(ByteBuffer var1, int var2) {
         switch (var2) {
            case 5121:
               this.awf = var1x -> var1.get(var1x) & 0xFF;
               this.avL = var1.remaining() / 6;
               break;
            case 5122:
            case 5124:
            default:
               throw new RuntimeException("Invalid index type " + var2);
            case 5123:
               this.awf = var1x -> var1.getShort(var1x * 2) & 65535;
               this.avL = var1.remaining() / 12;
               break;
            case 5125:
               this.awf = var1x -> var1.getInt(var1x * 4);
               this.avL = var1.remaining() / 24;
         }
      }

      @Override
      public int getOffset() {
         int var1 = this.awf.apply(this.awg * 6);
         return var1 * 32;
      }

      @Override
      public void NL() {
         this.awg++;
      }

      @Override
      public int NB() {
         return this.avL;
      }
   }
}
