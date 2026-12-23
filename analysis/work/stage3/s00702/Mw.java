package net.badlion.a;
import mc.*;

import java.nio.Buffer;
import java.nio.FloatBuffer;
import java.util.List;
import java.util.Map;
import org.joml.Matrix4f;
import org.lwjgl.opengl.GL15;
import org.lwjgl.opengl.GL31;

public class Mw {
   private final net.badlion.clientcommon.util.aK awE = new net.badlion.clientcommon.util.aK();
   private int asp;
   private int awF = -1;
   private int asn;
   private int awG = -1;
   private final float[] awH = new float[768];
   private final Matrix4f awI = new Matrix4f().set(new float[16]);
   private Mx awJ;
   private ME awK;
   private final int size = 100000;

   public Mw(int var1, int var2, Mx var3) {
      this.asp = var1;
      this.asn = var2;
      this.awJ = var3;
      this.awK = new ME(100000);
   }

   public void a(MD var1) {
      this.Ob();
      this.awE.clear();
      List var2 = var1.Pd();
      this.z(var2);
      this.y(var2);
      List var3 = var1.Pe();
      this.z(var3);
      this.y(var3);
      Map var4 = var1.Pf();

      for (Map var6 : var4.values()) {
         for (List var8 : var6.values()) {
            this.z(var8);
            this.y(var8);
         }
      }

      this.Oa();
   }

   private void Oa() {
      GL15.glBindBuffer(37074, this.asn);
      if (this.awG == -1) {
         GL15.glBufferData(37074, 100000L, 35048);
         this.awG = 100000;
      }

      if (this.awG != this.awK.Pm()) {
         Oc();
         int var1 = GL15.glGenBuffers();
         GL15.glBindBuffer(36663, var1);
         GL15.glBufferData(36663, this.awG, 35041);
         GL31.glCopyBufferSubData(37074, 36663, 0L, 0L, this.awG);
         GL15.glBindBuffer(36663, 0);
         GL15.glBindBuffer(36662, var1);
         GL15.glBufferData(37074, this.awK.Pm(), 35048);
         GL31.glCopyBufferSubData(36662, 37074, 0L, 0L, this.awG);
         GL15.glBindBuffer(36662, 0);
         GL15.glDeleteBuffers(var1);
         this.awG = this.awK.Pm();
         Oc();
      }

      FloatBuffer var5 = this.awK.ayG.bBz();

      for (ME.b var4 : this.awK.Pl()) {
         ((Buffer)var5).limit(var4.Po());
         ((Buffer)var5).position(var4.ayK);
         GL15.glBufferSubData(37074, var4.start, var5);
      }

      GL15.glBindBuffer(37074, 0);
      this.awK.ayG.clear();
      this.awK.ayH.clear();
      this.awE.flip();
      GL15.glBindBuffer(34962, this.asp);
      int var6 = this.awE.bBz().remaining();
      if (this.awF != -1 && var6 <= this.awF && var6 >= this.awF / 2) {
         GL15.glBufferSubData(34962, 0L, this.awE.bBz());
      } else {
         GL15.glBufferData(34962, this.awE.bBz(), 35048);
         this.awF = var6;
      }

      GL15.glBindBuffer(34962, 0);
   }

   private void y(List<MC> var1) {
      net.badlion.clientcommon.util.aK var2 = this.awE;
      var2.ensureCapacity(var1.size() * 24);

      for (MC var4 : var1) {
         var4.a(var2);
      }
   }

   private void Ob() {
      this.awJ.Oh().a(this.awK);
   }

   private void z(List<MC> var1) {
      int var2 = 0;

      for (int var3 = var1.size(); var2 < var3; var2++) {
         MC var4 = (MC)var1.get(var2);
         if (var4.OU()) {
            long var5 = var4.OH();
            int var7 = var4.On();
            Matrix4f[] var8 = var4.OO();

            for (int var9 = 0; var9 < var7; var9++) {
               if ((var5 >>> var9 & 1L) == 1L) {
                  var8[var9].get(this.awH, var9 * 16);
               } else {
                  this.awI.get(this.awH, var9 * 16);
               }
            }

            ME.a var10 = this.awK.a(this.awH, var7 * 16, var4.OV());
            var4.a(var10);
            var4.bZ(var10.start / 64);
            var4.df(false);
            var4.Ov();
         }
      }
   }

   public static void Oc() {
   }
}
