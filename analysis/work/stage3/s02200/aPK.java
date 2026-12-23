package net.badlion.a;
import mc.*;

import org.joml.Matrix4f;
import org.joml.Vector3d;
import org.joml.Vector3dc;
import org.joml.Vector4f;

public class aPK implements Wf {
   private static final Vector3d cVP = new Vector3d();
   private static final Vector4f cVQ = new Vector4f();
   private final bfd cVR = bfx.a().c();
   private Wf.a cVS;

   @Override
   public void RH() {
      bfx.a().b();
   }

   @Override
   public Vector3dc afe() {
      return cVP.set(bhc.b, bhc.c, bhc.d);
   }

   @Override
   public void a(int var1, Wf.a var2) {
      this.cVR.a(var1, this.a(this.cVS = var2));
   }

   @Override
   public Wf A(double var1, double var3, double var5) {
      this.cVR.b(var1, var3, var5);
      return this;
   }

   @Override
   public Wf b(double var1, double var3) {
      Matrix4f var5 = net.badlion.clientcommon.util.aF.getMatrix(5890);
      if ((var5.properties() & 4) != 0) {
         this.cVR.a(var1, var3);
      } else {
         var5.transform((float)var1, (float)var3, 0.0F, 1.0F, cVQ);
         this.cVR.a((double)cVQ.x, (double)cVQ.y);
      }

      return this;
   }

   @Override
   public Wf di(int var1) {
      return this;
   }

   @Override
   public Wf u(float var1, float var2, float var3) {
      this.cVR.c(var1, var2, var3);
      return this;
   }

   @Override
   public Wf B(float var1, float var2, float var3, float var4) {
      this.cVR.a(var1, var2, var3, var4);
      return this;
   }

   @Override
   public Wf p(int var1, int var2, int var3, int var4) {
      this.cVR.b(var1, var2, var3, var4);
      return this;
   }

   @Override
   public Wf dk(int var1) {
      if (this.cVS == Wf.a.POSITION_COLOR_LIGHTMAP) {
         return this;
      } else {
         this.cVR.a(var1 >> 16, var1 & 65535);
         return this;
      }
   }

   @Override
   public void endVertex() {
      this.cVR.d();
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   private bmu a(Wf.a var1) {
      switch (var1) {
         case POSITION_TEX:
            return bms.g;
         case POSITION_TEX_COLOR:
            return bms.i;
         case ENTITY:
            return bms.j;
         case POSITION_COLOR:
            return bms.f;
         case POSITION_TEX_COLOR_LIGHTMAP:
            return bms.d;
         case POSITION_COLOR_LIGHTMAP:
            return bms.f;
         case POSITION:
         default:
            return bms.e;
      }
   }
}
