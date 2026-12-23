package net.badlion.a;
import mc.*;

import org.joml.Vector3f;

public class Jc {
   private final Vector3f amg = new Vector3f(1.0F, 0.9F, 0.6F);
   private float amh = 5.0F;
   private float radius = 25.0F;
   private Jd ami = Jd.INFINITE;

   public Vector3f If() {
      return this.amg;
   }

   public Jc h(float var1, float var2, float var3) {
      this.amg.set(var1, var2, var3);
      return this;
   }

   public float Ig() {
      return this.amh;
   }

   public Jc aT(float var1) {
      this.amh = var1;
      return this;
   }

   public float getRadius() {
      return this.radius;
   }

   public Jc aU(float var1) {
      this.radius = var1;
      return this;
   }

   public Jd Ih() {
      return this.ami;
   }

   public Jc a(Jd var1) {
      this.ami = var1;
      return this;
   }

   public boolean Ii() {
      return this.ami != Jd.INFINITE;
   }
}
