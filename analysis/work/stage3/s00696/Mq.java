package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import org.joml.Vector3f;

public class Mq {
   public float[] amn;
   private Vector3f awk;
   public Mn.f awl;
   public int awm = 6;

   public Mq(float[] var1) {
      this.amn = var1;
   }

   public Vector3f NR() {
      if (this.awk != null) {
         return this.awk;
      } else {
         float var1 = this.amn[3] - this.amn[0];
         float var2 = this.amn[4] - this.amn[1];
         float var3 = this.amn[5] - this.amn[2];
         float var4 = this.amn[6] - this.amn[0];
         float var5 = this.amn[7] - this.amn[1];
         float var6 = this.amn[8] - this.amn[2];
         float var7 = var2 * var6 - var3 * var5;
         float var8 = var3 * var4 - var1 * var6;
         float var9 = var1 * var5 - var2 * var4;
         this.awk = new Vector3f(var7, var8, var9);
         this.awk.normalize();
         return this.awk;
      }
   }

   @Override
   public int hashCode() {
      return Arrays.hashCode(this.amn);
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof Mq) ? false : Arrays.equals(this.amn, ((Mq)var1).amn);
   }

   public Mq NS() {
      Mq var1 = new Mq((float[])this.amn.clone());
      var1.awl = this.awl;
      return var1;
   }

   public static class a extends Mq {
      public List<Mq> awn = new ArrayList<>();
      private final float width;
      private final float height;
      private final float dR;

      public a(Mq var1) {
         super(new float[12]);
         this.e(var1);
         float[] var2 = var1.amn;
         float var3 = Math.min(Math.min(var2[0], var2[3]), Math.min(var2[6], var2[9]));
         float var4 = Math.min(Math.min(var2[1], var2[4]), Math.min(var2[7], var2[10]));
         float var5 = Math.min(Math.min(var2[2], var2[5]), Math.min(var2[8], var2[11]));
         float var6 = Math.max(Math.max(var2[0], var2[3]), Math.max(var2[6], var2[9]));
         float var7 = Math.max(Math.max(var2[1], var2[4]), Math.max(var2[7], var2[10]));
         float var8 = Math.max(Math.max(var2[2], var2[5]), Math.max(var2[8], var2[11]));
         this.width = var6 - var3;
         this.height = var7 - var4;
         this.dR = var8 - var5;
      }

      public void e(Mq var1) {
         if (var1 instanceof Mq.a) {
            this.awn.addAll(((Mq.a)var1).awn);
         } else {
            this.awn.add(var1);
         }
      }

      @Override
      public boolean equals(Object var1) {
         if (this == var1) {
            return true;
         } else if (!(var1 instanceof Mq.a)) {
            return false;
         } else if (!super.equals(var1)) {
            return false;
         } else {
            Mq.a var2 = (Mq.a)var1;
            return Float.compare(this.width, var2.width) == 0 && Float.compare(this.height, var2.height) == 0 && Float.compare(this.dR, var2.dR) == 0;
         }
      }

      @Override
      public int hashCode() {
         return Objects.hash(super.hashCode(), this.width, this.height, this.dR);
      }
   }
}
