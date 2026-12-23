package net.badlion.a;
import mc.*;

import org.joml.Vector3d;

public class Av extends Ay<Av> {
   private boolean toggled;
   private final float Ym;
   private final float Yn;
   private final int tv = 20;
   private long Vl = System.nanoTime();
   private float Yo;
   private float Yp;

   public Av(At.a var1) {
      this(-180.0F, var1);
   }

   public Av(float var1, At.a var2) {
      this(var1, false, var2);
   }

   public Av(float var1, boolean var2, At.a var3) {
      this(var1, 0.0F, var2, var3);
   }

   public Av(float var1, float var2, boolean var3, At.a var4) {
      this.Ym = var1;
      this.Yn = var2;
      this.f(var4);
      if (var3) {
         this.Yp = var1;
         this.Yo = var1;
      } else {
         this.Yp = var2;
         this.Yo = var2;
      }

      this.toggled = var3;
      this.c(new String[]{"white-color", "no-outline"});
   }

   @Override
   public void a(IR var1) {
      long var2 = System.nanoTime();
      float var4 = (float)(var2 - this.Vl) / 1000000.0F;
      this.Vl = var2;
      this.Yp = this.Yp + (this.Yo - this.Yp) / Math.max(1.0F, 20.0F / var4);
      if (Math.abs(this.Yp - this.Yo) <= 1.0E-6) {
         this.Yp = this.Yo;
      }

      aCN var5 = new aCN().K(this.nv().getColor());
      var5.dL(this.opacity);
      JK var6 = gI.te.JN();
      if (var6.JV()) {
         int var7 = (int)this.width / 2;
         int var8 = (int)this.height / 2;
         Vector3d var9 = new Vector3d((int)this.x + var7, 0.0, (int)this.y + var8);
         Vector3d var10 = new Vector3d(-var7, 0.0, -var8);
         Vector3d var11 = new Vector3d(-var7, 0.0, var8);
         Vector3d var12 = new Vector3d(var7, 0.0, var8);
         Vector3d var13 = new Vector3d(var7, 0.0, -var8);
         float var14 = (float)Math.toRadians(this.Yp);
         aKA.a(var10, var14);
         aKA.a(var11, var14);
         aKA.a(var12, var14);
         aKA.a(var13, var14);
         int var15 = (int)Math.round(var9.x() + var10.x());
         int var16 = (int)Math.round(var9.z() + var10.z());
         int var17 = (int)Math.round(var9.x() + var11.x());
         int var18 = (int)Math.round(var9.z() + var11.z());
         int var19 = (int)Math.round(var9.x() + var12.x());
         int var20 = (int)Math.round(var9.z() + var12.z());
         int var21 = (int)Math.round(var9.x() + var13.x());
         int var22 = (int)Math.round(var9.z() + var13.z());
         var6.a(
            new JH(
               var15,
               var16,
               var17,
               var18,
               var19,
               var20,
               var21,
               var22,
               gI.tc,
               this.width,
               this.height,
               0.0F,
               0.0F,
               0.0F,
               0.0F,
               var5,
               var5,
               var5,
               var5,
               0.0F,
               true,
               null,
               gP.uW.nz(),
               0.0F,
               0.0F,
               1.0F,
               1.0F
            )
         );
      } else {
         db.iW.color(var5.bqZ(), var5.bra(), var5.brb(), var5.getAlpha());
         db.iW.matrixMode(5888);
         db.iW.aes();
         db.iW.s((int)(this.x + this.width / 2.0F), (int)(this.y + this.height / 2.0F), 0.0F);
         db.iW.A(this.Yp, 0.0F, 0.0F, 1.0F);
         db.iW.s((int)(-this.x - this.width / 2.0F), (int)(-this.y - this.height / 2.0F), 0.0F);
         gI.a(this.x, this.y, this.width, this.height, gP.uW.nz());
         db.iW.aet();
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
      }
   }

   @Override
   public void onClick() {
      super.onClick();
      this.toggle();
   }

   public void toggle() {
      this.bC(!this.toggled);
   }

   public void bC(boolean var1) {
      this.toggled = var1;
      this.ar(this.toggled ? this.Ym : this.Yn);
   }

   public boolean BY() {
      return this.toggled;
   }

   public void ar(float var1) {
      this.Yo = var1;
   }
}
