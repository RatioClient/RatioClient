package net.badlion.a;
import mc.*;

import net.minecraft.client.model.ModelBed;

public class aQr extends bhd<aQq> {
   private ModelBed cXi = new ModelBed();
   private int version = this.cXi.getModelVersion();

   public void a(aQq var1, double var2, double var4, double var6, float var8, int var9) {
      if (this.version != this.cXi.getModelVersion()) {
         this.cXi = new ModelBed();
         this.version = this.cXi.getModelVersion();
      }

      boolean var10 = var1.z() != null;
      boolean var11 = !var10 || var1.bJF();
      zd var12 = var1.bJE();
      int var13 = var10 ? var1.u() & 3 : 0;
      if (var9 >= 0) {
         this.a(bhd.a[var9]);
         bfl.n(5890);
         bfl.E();
         bfl.a(4.0F, 4.0F, 1.0F);
         bfl.b(0.0625F, 0.0625F, 0.0625F);
         bfl.n(5888);
      } else {
         jy var14 = aQp.cXf[var12.a()];
         if (var14 != null) {
            this.a(var14);
         }
      }

      if (var10) {
         this.a(var11, var2, var4, var6, var13, var8);
      } else {
         bfl.E();
         this.a(true, var2, var4, var6, var13, var8);
         this.a(false, var2, var4, var6 - 1.0, var13, var8);
         bfl.F();
      }

      if (var9 >= 0) {
         bfl.n(5890);
         bfl.F();
         bfl.n(5888);
      }
   }

   private void a(boolean var1, double var2, double var4, double var6, int var8, float var9) {
      this.cXi.preparePiece(var1);
      bfl.E();
      float var10 = 0.0F;
      float var11 = 0.0F;
      float var12 = 0.0F;
      if (var8 == cq.c.b()) {
         var10 = 0.0F;
      } else if (var8 == cq.d.b()) {
         var10 = 180.0F;
         var11 = 1.0F;
         var12 = 1.0F;
      } else if (var8 == cq.e.b()) {
         var10 = -90.0F;
         var12 = 1.0F;
      } else if (var8 == cq.f.b()) {
         var10 = 90.0F;
         var11 = 1.0F;
      }

      bfl.b((float)var2 + var11, (float)var4 + 0.5625F, (float)var6 + var12);
      bfl.b(90.0F, 1.0F, 0.0F, 0.0F);
      bfl.b(var10, 0.0F, 0.0F, 1.0F);
      bfl.B();
      bfl.E();
      this.cXi.render();
      bfl.F();
      bfl.c(1.0F, 1.0F, 1.0F, var9);
      bfl.F();
   }

   public boolean a() {
      return true;
   }
}
