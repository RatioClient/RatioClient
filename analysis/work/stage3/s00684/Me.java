package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Iterator;
import java.util.LinkedList;
import java.util.Map;
import java.util.Map.Entry;
import org.joml.Vector3i;
import org.lwjgl.opengl.GL20;
import org.lwjgl.opengl.GL30;

public class Me {
   private static final int aup = 100000;
   private static final net.badlion.clientcommon.util.aJ auq = new net.badlion.clientcommon.util.aJ(80000);
   public static final int aur = LW.atU * LW.atU * LW.atU;
   private static final int aus = LW.atU * LW.atU;
   public final Me.d aut = new Me.d();
   private Vector3i auu = new Vector3i();
   private Vector3i auv = new Vector3i();
   public final Map<Vector3i, Me.c>[] auw = new HashMap[LZ.VALUES.length];
   private final int aux = 32;
   private final Runnable auy;
   private boolean auz = false;
   public static final Runnable auA = () -> {
      byte var0 = 32;
      GL20.glEnableVertexAttribArray(0);
      GL20.glVertexAttribPointer(0, 3, 5126, false, var0, 0L);
      GL20.glEnableVertexAttribArray(1);
      GL20.glVertexAttribPointer(1, 4, 5121, true, var0, 12L);
      GL20.glEnableVertexAttribArray(2);
      GL20.glVertexAttribPointer(2, 2, 5126, false, var0, 16L);
      byte var1 = 0;
      if (db.getInstance().ft()) {
         var1 = 1;
      }

      GL20.glEnableVertexAttribArray(3 + var1);
      GL30.glVertexAttribIPointer(3 + var1, 2, 5122, var0, 24L);
      GL20.glEnableVertexAttribArray(4 + var1);
      GL20.glVertexAttribPointer(4 + var1, 4, 5120, true, var0, 28L);
   };

   public Me() {
      this.auy = auA;
   }

   public void a(Vector3i var1, LZ var2, ByteBuffer var3, int[] var4) {
      if (!db.minecraft.isMainThread()) {
         throw new RuntimeException("World Optimisation upload must be on main thread");
      } else if (var3.remaining() != 0) {
         Object var5 = this.auw[var2.ordinal()];
         if (var5 == null) {
            var5 = new HashMap();
            this.auw[var2.ordinal()] = (Map<Vector3i, Me.c>)var5;
         }

         Vector3i var6 = Mf.i(var1.x, var1.y, var1.z, LW.atU);
         Me.c var7 = (Me.c)var5.get(var6);
         if (var7 == null) {
            var7 = new Me.c(
               new net.badlion.clientcommon.manager.buffer.g("world-opti-storage-vertex-" + var2, LZ.getSizeForLayer(var2, var6), this.auy),
               var2 == LZ.TRANSLUCENT ? new net.badlion.clientcommon.manager.buffer.g("world-opti-storage-indices-" + var2, 100000L, null) : null,
               var6
            );
            var5.put(var6, var7);
         }

         int var8 = var1.x - var6.x * 16 * LW.atU;
         int var9 = var1.y - var6.y * 16 * LW.atU;
         int var10 = var1.z - var6.z * 16 * LW.atU;
         Me.b var11 = var7.auH.s(var1.x, var1.y, var1.z);
         int var12 = var3.limit() / 32;
         ByteOrder var13 = var3.order();
         var3.order(ByteOrder.LITTLE_ENDIAN);

         for (int var14 = 0; var14 < var12; var14++) {
            int var15 = var14 * 32;
            float var16 = var3.getFloat(var15);
            float var17 = var3.getFloat(var15 + 4);
            float var18 = var3.getFloat(var15 + 8);
            var3.putFloat(var15, var16 + var8);
            var3.putFloat(var15 + 4, var17 + var9);
            var3.putFloat(var15 + 8, var18 + var10);
         }

         var3.order(var13);
         if (var11 != null) {
            var11.e(var4);
            net.badlion.clientcommon.manager.buffer.g var20 = var7.auF;
            var20.a(var11.auD);
            var11.g(var20.c(var3));
         } else {
            var11 = new Me.b(var4, var7.auF.c(var3), null);
            var7.auH.a(var1.x, var1.y, var1.z, var11);
         }

         this.auz = true;
      }
   }

   public void a(Vector3i var1, ByteBuffer var2, int var3) {
      if (var2.remaining() != 0) {
         Vector3i var4 = Mf.i(var1.x, var1.y, var1.z, LW.atU);
         Me.c var5 = this.auw[LZ.TRANSLUCENT.ordinal()].get(var4);
         if (var5 == null) {
            var5 = new Me.c(
               new net.badlion.clientcommon.manager.buffer.g("world-opti-storage-vertex-" + LZ.TRANSLUCENT, LZ.getSizeForLayer(LZ.TRANSLUCENT, var4), this.auy),
               new net.badlion.clientcommon.manager.buffer.g("world-opti-storage-indices-" + LZ.TRANSLUCENT, 100000L, null),
               var4
            );
            this.auw[LZ.TRANSLUCENT.ordinal()].put(var4, var5);
         }

         Me.b var6 = var5.auH.s(var1.x, var1.y, var1.z);
         var2 = b(var2, var3);
         if (var6 == null) {
            var6 = new Me.b(null, null, var5.auG.c(var2));
            var5.auH.a(var1.x, var1.y, var1.z, var6);
         } else {
            if (var6.auE != null) {
               var5.auG.a(var6.auE);
            }

            var6.h(var5.auG.c(var2));
         }

         this.auz = true;
      }
   }

   public static ByteBuffer b(ByteBuffer var0, int var1) {
      if (var1 == 5125) {
         return var0;
      } else {
         int var2 = var0.remaining();
         int var3 = bH(var1);
         net.badlion.clientcommon.util.aJ var4 = auq;
         ByteOrder var5 = var0.order();
         var0.order(ByteOrder.LITTLE_ENDIAN);
         var4.clear();
         int var6 = var0.position();

         for (int var7 = 0; var7 < var2; var7 += var3) {
            int var8 = 0;
            switch (var3) {
               case 1:
                  var8 = var0.get(var7 + var6) & 255;
                  break;
               case 2:
                  var8 = var0.getShort(var7 + var6) & '\uffff';
            }

            var4.putInt(var8);
         }

         var0.order(var5);
         var4.flip();
         return var4.getByteBuffer();
      }
   }

   public void a(Vector3i var1, LZ var2) {
      if (!db.minecraft.isMainThread()) {
         throw new RuntimeException("World Optimisation delete must be on main thread");
      } else {
         Map var3 = this.auw[var2.ordinal()];
         if (var3 != null) {
            Vector3i var4 = Mf.i(var1.x, var1.y, var1.z, LW.atU);
            Me.c var5 = (Me.c)var3.get(var4);
            if (var5 != null) {
               Me.a var6 = var5.auH;
               Me.b var7 = var6.s(var1.x, var1.y, var1.z);
               if (var7 == null) {
                  return;
               }

               this.auz = true;
               net.badlion.clientcommon.manager.buffer.g.a var8 = var7.auD;
               var5.auF.a(var8);
               if (var5.auG != null) {
                  var5.auG.a(var7.auE);
               }

               var6.t(var1.x, var1.y, var1.z);
               if (var6.size == 0) {
                  if (var5.auG != null) {
                     var5.auG.delete();
                  }

                  var5.auF.delete();
                  var3.remove(var4);
               }
            }
         }
      }
   }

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
            ArrayList var7 = new ArrayList();
            Vector3i var8 = new Vector3i();

            for (LZ var12 : LZ.VALUES) {
               Map var13 = this.auw[var12.ordinal()];
               if (var13 != null) {
                  Iterator var14 = var13.entrySet().iterator();
                  boolean var15 = false;

                  while (var14.hasNext()) {
                     Entry var16 = (Entry)var14.next();
                     Me.c var17 = (Me.c)var16.getValue();
                     if (var17 != null) {
                        Me.a var18 = var17.auH;
                        Me.b[] var19 = var18.auB;
                        var7.clear();
                        int var20 = 0;

                        for (int var21 = var19.length; var20 < var21; var20++) {
                           Me.b var22 = var19[var20];
                           if (var22 != null) {
                              var18.a(var20, var8);
                              if (var5.x > var8.x >> 4 || var6.x < var8.x >> 4 || var5.z > var8.z >> 4 || var6.z < var8.z >> 4) {
                                 var7.add(new Vector3i(var8.x, var8.y, var8.z));
                              }
                           }
                        }

                        if (!var7.isEmpty()) {
                           var15 = true;
                           if (var7.size() == var18.size) {
                              if (var17.auG != null) {
                                 var17.auG.delete();
                              }

                              var17.auF.delete();
                              var14.remove();
                           } else {
                              for (Vector3i var24 : var7) {
                                 Me.b var25 = var18.s(var24.x, var24.y, var24.z);
                                 if (var17.auG != null) {
                                    var17.auG.a(var25.auE);
                                 }

                                 var17.auF.a(var25.auD);
                                 var18.t(var24.x, var24.y, var24.z);
                              }
                           }
                        }
                     }
                  }

                  if (var15) {
                     this.auz = true;
                  }
               }
            }
         }
      }
   }

   public void Nk() {
      for (LZ var4 : LZ.VALUES) {
         Map var5 = this.auw[var4.ordinal()];
         if (var5 != null) {
            for (Entry var7 : var5.entrySet()) {
               Me.c var8 = (Me.c)var7.getValue();
               if (var8 != null) {
                  if (var8.auG != null) {
                     var8.auG.delete();
                  }

                  var8.auF.delete();
               }
            }

            var5.clear();
         }
      }

      this.auz = true;
   }

   public void Nl() {
      this.auz = false;
   }

   public boolean isDirty() {
      return this.auz;
   }

   public static int bH(int var0) {
      switch (var0) {
         case 5121:
            return 1;
         case 5122:
         case 5124:
         default:
            throw new UnsupportedOperationException("Type not supported: " + var0);
         case 5123:
            return 2;
         case 5125:
            return 4;
      }
   }

   public static class a {
      private final Me.b[] auB = new Me.b[Me.aur];
      private final int acb;
      private final int acc;
      private final int auC;
      private int size;

      public a(Vector3i var1) {
         this.acb = var1.x * 16 * LW.atU;
         this.acc = var1.y * 16 * LW.atU;
         this.auC = var1.z * 16 * LW.atU;
      }

      public Me.b s(int var1, int var2, int var3) {
         return this.auB[this.u(var1, var2, var3)];
      }

      public void a(int var1, int var2, int var3, Me.b var4) {
         int var5 = this.u(var1, var2, var3);
         Me.b var6 = this.auB[var5];
         this.auB[var5] = var4;
         if (var6 == null && var4 != null) {
            this.size++;
         }
      }

      public void t(int var1, int var2, int var3) {
         int var4 = this.u(var1, var2, var3);
         Me.b var5 = this.auB[var4];
         this.auB[var4] = null;
         if (var5 != null) {
            var5.delete();
            this.size--;
         }
      }

      private int u(int var1, int var2, int var3) {
         int var4 = var1 - this.acb >>> 4;
         int var5 = var2 - this.acc >>> 4;
         int var6 = var3 - this.auC >>> 4;
         return Me.aus * var5 + var4 * LW.atU + var6;
      }

      public void a(int var1, Vector3i var2) {
         int var3 = var1 % LW.atU;
         int var4 = var1 / Me.aus;
         int var5 = var1 % Me.aus / LW.atU;
         var2.set(this.acb + (var5 << 4), this.acc + (var4 << 4), this.auC + (var3 << 4));
      }

      public Me.b[] Nn() {
         return this.auB;
      }
   }

   public static class b {
      private int[] faceVertexCount;
      private net.badlion.clientcommon.manager.buffer.g.a auD;
      private net.badlion.clientcommon.manager.buffer.g.a auE;
      private boolean deleted = false;

      public b(int[] var1, net.badlion.clientcommon.manager.buffer.g.a var2, net.badlion.clientcommon.manager.buffer.g.a var3) {
         this.faceVertexCount = var1;
         this.auD = var2;
         this.auE = var3;
      }

      public void e(int[] var1) {
         this.faceVertexCount = var1;
      }

      public int[] No() {
         return this.faceVertexCount;
      }

      public void g(net.badlion.clientcommon.manager.buffer.g.a var1) {
         this.auD = var1;
      }

      public net.badlion.clientcommon.manager.buffer.g.a Np() {
         return this.auD;
      }

      public void h(net.badlion.clientcommon.manager.buffer.g.a var1) {
         this.auE = var1;
      }

      public net.badlion.clientcommon.manager.buffer.g.a Nq() {
         return this.auE;
      }

      private void delete() {
         this.deleted = true;
      }

      public boolean isDeleted() {
         return this.deleted;
      }
   }

   public static class c {
      private final net.badlion.clientcommon.manager.buffer.g auF;
      private final net.badlion.clientcommon.manager.buffer.g auG;
      private final Me.a auH;

      public c(net.badlion.clientcommon.manager.buffer.g var1, net.badlion.clientcommon.manager.buffer.g var2, Vector3i var3) {
         this.auF = var1;
         this.auG = var2;
         this.auH = new Me.a(var3);
      }

      public net.badlion.clientcommon.manager.buffer.g Nr() {
         return this.auF;
      }

      public net.badlion.clientcommon.manager.buffer.g Ns() {
         return this.auG;
      }

      public Me.a Nt() {
         return this.auH;
      }
   }

   public static class d {
      private final LinkedList<Mo> auI = new LinkedList<>();

      public Mo Nu() {
         if (this.auI.isEmpty()) {
            return new Mo(16);
         } else {
            Mo var1 = this.auI.removeFirst();
            var1.clear();
            return var1;
         }
      }

      public void a(Mo var1) {
         this.auI.add(var1);
      }
   }
}
