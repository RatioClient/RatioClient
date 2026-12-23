package net.badlion.a;
import mc.*;

import org.joml.Matrix4f;
import org.joml.Vector4f;
import org.lwjgl.opengl.GL11;
import org.lwjgl.opengl.GL30;

public class Pg extends OR {
   private final Ph aFm = new Ph();

   public Pg() {
      super("blc/shaders/shaders/skyv.glsl", "blc/shaders/shaders/skyf.glsl");
      this.e(0, "position");
      this.RE();
      this.a(new Pr("projectionMatrix"));
      this.a(new Pr("modelViewMatrix"));
      this.a(new Pm("scale"));
      this.a(new Po("skyBox"));
      this.a(new Pv("skyColor"));
      this.a(new Pl("useTexture"));
      this.validate();
   }

   public void a(Matrix4f var1, Matrix4f var2, Vector4f var3) {
      this.enable();
      GL30.glBindVertexArray(this.aFm.SE());
      this.<Matrix4f>dr("projectionMatrix").c(var1, true);
      this.<Matrix4f>dr("modelViewMatrix").c(var2, true);
      this.<Float>dr("scale").c(db.minecraft.getGameSettings().agq() * 10.0F, true);
      this.<Vector4f>dr("skyColor").c(var3, true);
      this.<Boolean>dr("useTexture").c(false, true);
      GL11.glDrawArrays(4, 0, this.aFm.getVertexCount());
      GL30.glBindVertexArray(db.iW.aeI());
      this.disable();
   }

   public void a(Pj var1, Matrix4f var2, Matrix4f var3, double var4, float var6, float var7) {
      this.enable();
      GL30.glBindVertexArray(this.aFm.SE());

      for (Pi var9 : var1.SG()) {
         Matrix4f var10 = new Matrix4f(var3);
         var9.a(var10, var7);
         Vector4f var11 = var9.c(var4, var6);
         this.<Matrix4f>dr("projectionMatrix").c(var2, true);
         this.<Matrix4f>dr("modelViewMatrix").c(var10, true);
         this.<Float>dr("scale").c(db.minecraft.getGameSettings().agq() * 10.0F, true);
         this.<Integer>dr("skyBox").c(0, true);
         this.<Vector4f>dr("skyColor").c(var11, true);
         this.<Boolean>dr("useTexture").c(true, true);
         GL11.glDrawArrays(4, 0, this.aFm.getVertexCount());
         var9.finish();
      }

      GL30.glBindVertexArray(db.iW.aeI());
      this.disable();
   }
}
