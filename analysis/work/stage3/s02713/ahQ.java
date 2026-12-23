package net.badlion.a;
import mc.*;

import com.google.common.base.Preconditions;
import java.util.Collection;
import java.util.Collections;
import java.util.List;
import org.joml.Quaternionf;
import org.joml.Vector3d;
import org.joml.Vector3dc;

public class ahQ {
   private agC OL;
   private List<ahD> pS = Collections.emptyList();
   private ahT OU = ahT.QUADRATIC;
   private boolean bfR = true;
   private boolean bfS = false;
   private boolean bfT = false;

   public ahQ b(agC var1) {
      this.OL = var1;
      return this;
   }

   public ahQ P(List<ahD> var1) {
      this.pS = var1;
      return this;
   }

   public ahQ a(ahT var1) {
      this.OU = var1;
      return this;
   }

   public ahQ eV(boolean var1) {
      this.bfR = var1;
      return this;
   }

   public ahQ eW(boolean var1) {
      this.bfS = var1;
      return this;
   }

   public ahQ eX(boolean var1) {
      this.bfT = var1;
      return this;
   }

   public Collection<ahD> aAX() {
      return this.pS;
   }

   public ahT aBy() {
      return this.OU;
   }

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public void aBz() {
      switch (this.OU) {
         case QUADRATIC:
         default:
            this.aBA();
      }
   }

   private void aBA() {
      this.bm(0, this.pS.size() - 1);
   }

   private void bm(int var1, int var2) {
      ahD var3 = this.pS.get(var1);
      ahD var4 = this.pS.get(var2);
      Vector3d var5 = var3.d(agD.bdV).get();
      Vector3d var6 = var4.d(agD.bdV).get();
      agu var7 = var3.d(agD.bdW).get();
      agu var8 = var4.d(agD.bdW).get();
      long var9 = var3.getTime();
      long var11 = var4.getTime();
      Vector3d var13 = new Vector3d(var5.x, var5.y, var5.z);
      Vector3d var14 = new Vector3d(var6.x, var6.y, var6.z);
      Quaternionf var15 = new Quaternionf(var7.aAc(), var7.aAd(), var7.aAe(), 1.0F);
      Quaternionf var16 = new Quaternionf(var8.aAc(), var8.aAd(), var8.aAe(), 1.0F);
      double var17 = -Double.MAX_VALUE;
      Vector3dc var19 = null;

      for (int var20 = var1; var20 <= var2; var20++) {
         ahD var21 = this.pS.get(var20);
         Vector3dc var22 = (Vector3dc)var21.d(agD.bdV).get();
         double var23 = var22.distance(var13) + var22.distance(var14);
         if (var21 != var3 && var21 != var4 && var23 > var17) {
            var17 = var23;
            var19 = var22;
         }
      }

      Preconditions.checkNotNull(var19);
      float var35 = 1.0F / (this.pS.size() - 1);
      float var36 = 0.0F;

      for (int var37 = var1; var37 <= var2; var37++) {
         ahD var38 = this.pS.get(var37);
         Vector3dc var24 = (Vector3dc)var38.d(agD.bdV).get();
         agu var25 = var38.d(agD.bdW).get();
         Integer var26 = var38.d(agD.bdY).orElse(-1);
         Integer var27 = var38.d(agD.bdZ).orElse(0);
         Quaternionf var28 = new Quaternionf(var25.aAc(), var25.aAe(), var25.aAd(), 1.0F);
         long var29 = var38.getTime();
         if (this.bfR) {
            var24 = ahS.a(var13, var19, var14, var36);
         }

         if (this.bfS) {
            var28 = new Quaternionf(var15).slerp(var16, var36);
         }

         if (this.bfT) {
            long var31 = var11 - var9;
            long var33 = (long)((float)var31 * var36);
            var29 = var9 + var33;
         }

         this.OL.b(this.OL.aAo(), var38);
         this.OL.a(var29, new agw(new Vector3d(var24), new agu(var28.x, var28.y, var28.z)), var26, var27);
         var36 += var35;
      }
   }
}
