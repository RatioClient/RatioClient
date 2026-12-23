package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.ByteBuffer;
import java.nio.IntBuffer;
import java.util.List;
import java.util.stream.Stream;
import org.joml.Vector3dc;
import org.lwjgl.opengl.GL15;

public class aex {
   private final int aZq;
   private final aex.a[] aZr = new aex.a[UA.VALUES.length];
   private final aex.a[] aZs = new aex.a[UA.VALUES.length];
   private net.badlion.clientcommon.manager.buffer.g.a aZt;
   private ByteBuffer aYf;
   private final Xi aZu;
   private net.badlion.clientcommon.manager.buffer.g aZv;
   private boolean aZw;

   public aex(List<aex.a> var1, ByteBuffer var2, Xi var3) {
      int var4 = 0;

      for (aex.a var6 : var1) {
         var4 += var6.aXF;
         if (var6.transparent) {
            this.aZr[var6.direction] = var6;
         } else {
            this.aZs[var6.direction] = var6;
         }
      }

      this.aZq = var4;
      this.aYf = var2;
      this.aZu = var3;
   }

   public boolean b(net.badlion.clientcommon.manager.buffer.g var1) {
      if (!aeD.bae) {
         return this.avm();
      } else if (this.aZt != null) {
         if (this.aZt.MG()) {
            return true;
         } else {
            if (this.aYf != null) {
               this.aYf = null;
            }

            return false;
         }
      } else if (this.aZq == 0) {
         return false;
      } else {
         this.aZv = var1;
         if (adU.auK()) {
            this.aZt = var1.d(this.aYf);
         } else {
            this.aZt = var1.c(this.aYf);
         }

         return true;
      }
   }

   private boolean avm() {
      if (this.aZw) {
         return false;
      } else {
         for (aex.a var4 : this.aZs) {
            var4.f(this.aYf);
         }

         for (aex.a var8 : this.aZr) {
            var8.f(this.aYf);
         }

         this.aZw = true;
         return true;
      }
   }

   public void delete() {
      if (this.aZt != null) {
         this.aZv.a(this.aZt);
         this.aZt = null;

         for (aex.a var4 : this.aZs) {
            var4.delete();
         }

         for (aex.a var8 : this.aZr) {
            var8.delete();
         }
      }
   }

   public boolean a(int var1, Vector3dc var2) {
      return aex.a.a(var1, var2, this.aZu);
   }

   public void a(int var1, aeD var2) {
      aex.a var3 = this.aZs[var1];
      if (aeD.bae) {
         var3.a(var2, this.aZt.getAddress());
      } else {
         var3.a(var2);
      }
   }

   public void b(int var1, aeD var2) {
      aex.a var3 = this.aZr[var1];
      if (aeD.bae) {
         var3.a(var2, this.aZt.getAddress());
      } else {
         var3.a(var2);
      }
   }

   public void a(int var1, IntBuffer var2, boolean var3) {
      aex.a var4 = this.aZs[var1];
      var4.a(var2, this.aZt.getAddress(), var3);
   }

   public void b(int var1, IntBuffer var2, boolean var3) {
      aex.a var4 = this.aZr[var1];
      var4.a(var2, this.aZt.getAddress(), var3);
   }

   public Xi avn() {
      return this.aZu;
   }

   public int avo() {
      return this.aZq;
   }

   public boolean avp() {
      return db.minecraft
         .getRenderManager()
         .c((float)this.aZu.aje(), (float)this.aZu.ajf(), (float)this.aZu.ajg(), (float)this.aZu.ajh(), (float)this.aZu.aji(), (float)this.aZu.ajj());
   }

   public boolean JV() {
      return !aeD.bae ? this.aZw : this.aZt != null && !this.aZt.MG();
   }

   public int avq() {
      int var1 = Stream.of(this.aZs).mapToInt(var0 -> var0.aXF * 6).max().orElse(0);
      int var2 = Stream.of(this.aZs).mapToInt(var0 -> var0.aXF * 6).max().orElse(0);
      return Math.max(var1, var2);
   }

   public static class a {
      private final int direction;
      private final boolean transparent;
      private final int aXF;
      private final int aZx;
      private final int[] data;
      private final int[] aZy;
      private int aZz;

      public a(UA var1, boolean var2, int var3, int var4) {
         this.direction = var1.ordinal();
         this.transparent = var2;
         this.aXF = var3;
         this.aZx = var4;
         this.data = new int[]{var3 * 6, 1, 0, 0, 0};
         this.aZy = new int[]{4, this.aXF, 0, 0};
      }

      public static boolean a(int var0, Vector3dc var1, Xi var2) {
         switch (var0) {
            case 0:
               return var1.y() < var2.aji();
            case 1:
               return var1.y() > var2.ajf();
            case 2:
               return var1.z() < var2.ajj();
            case 3:
               return var1.z() > var2.ajg();
            case 4:
               return var1.x() < var2.ajh();
            case 5:
               return var1.x() > var2.aje();
            default:
               return false;
         }
      }

      public static boolean b(int var0, Vector3dc var1, Xi var2) {
         switch (var0) {
            case 0:
               return var1.y() < var2.aji();
            case 1:
               return var1.y() > var2.ajf();
            case 2:
               return var1.z() < var2.ajg();
            case 3:
               return var1.z() > var2.ajj();
            case 4:
               return var1.x() < var2.aje();
            case 5:
               return var1.x() > var2.ajh();
            default:
               return false;
         }
      }

      public void a(aeD var1, long var2) {
         if (this.aXF != 0) {
            if (var1.auJ()) {
               this.aZy[3] = (int)(var2 / 17L) + this.aZx;
               var1.g(this.aZy);
            } else {
               this.data[3] = (int)(var2 / 10L) + this.aZx * 4;
               var1.g(this.data);
            }
         }
      }

      public void a(IntBuffer var1, long var2, boolean var4) {
         if (this.aXF != 0) {
            if (var4) {
               this.aZy[3] = (int)(var2 / 17L) + this.aZx;
               var1.put(this.aZy);
            } else {
               this.data[3] = (int)(var2 / 10L) + this.aZx * 4;
               var1.put(this.data);
            }
         }
      }

      public void f(ByteBuffer var1) {
         if (this.aXF != 0) {
            int var2 = this.aZx * 4 * 10;
            int var3 = this.aXF * 4 * 10;
            ByteBuffer var4 = var1.asReadOnlyBuffer();
            ((Buffer)var4).position(var2);
            ((Buffer)var4).limit(var3 + var2);
            this.aZz = GL15.glGenBuffers();
            GL15.glBindBuffer(34962, this.aZz);
            GL15.glBufferData(34962, var4, 35044);
         }
      }

      public void a(aeD var1) {
         if (this.aXF != 0 && this.aZz != 0) {
            var1.bk(this.aZz, this.aXF * 6);
         }
      }

      public void delete() {
         if (this.aXF != 0 && this.aZz != 0) {
            GL15.glDeleteBuffers(this.aZz);
            this.aZz = 0;
         }
      }
   }
}
