package net.badlion.a;
import mc.*;

public class ze {
   private float x;
   private float y;
   private float Vd;
   private float Ve;
   private float Vf;
   private float Vg;
   private float Vh;
   private float Vi;
   private net.badlion.clientcommon.util.U color;

   ze(float var1, float var2, float var3, net.badlion.clientcommon.util.U var4) {
      this.x = var1;
      this.y = var2;
      this.Vf = (float)(Math.random() + 0.1F) * 0.5F * 0.75F * var3;
      this.Vg = (float)(Math.random() + 0.1F) * 0.5F * 0.75F * var3;
      this.Vd = ((float)Math.random() - 0.5F) * 200.0F;
      this.Ve = 240.0F + ((float)Math.random() - 0.5F) * 200.0F;
      this.Vh = (float) (Math.PI * 2) * (float)Math.random();
      this.Vi = (float) (Math.PI * 2) * (float)(Math.random() + 0.2F) * 10.0F;
      this.color = var4;
   }

   public float getX() {
      return this.x;
   }

   public float getY() {
      return this.y;
   }

   public float At() {
      return this.Vd;
   }

   public float Au() {
      return this.Ve;
   }

   public float Av() {
      return this.Vf;
   }

   public float Aw() {
      return this.Vg;
   }

   public float getRotation() {
      return this.Vh;
   }

   public float Ax() {
      return this.Vi;
   }

   public net.badlion.clientcommon.util.U Ay() {
      return this.color;
   }

   public void setX(float var1) {
      this.x = var1;
   }

   public void setY(float var1) {
      this.y = var1;
   }

   public void ag(float var1) {
      this.Vd = var1;
   }

   public void ah(float var1) {
      this.Ve = var1;
   }

   public void ai(float var1) {
      this.Vh = var1;
   }
}
