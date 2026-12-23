package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;

public class zD extends Ab<zD> {
   protected String textureKey;
   protected WJ WC;
   protected float radius;
   protected boolean WG;
   protected adM<Void> WH;

   public zD(BufferedImage var1) {
      if (var1 != null) {
         this.textureKey = db.jl.bAb();
         db.jl.e(this.textureKey, var1);
      }

      this.c(Kc.RENDER);
   }

   public zD(WJ var1) {
      this.WC = var1;
      this.WG = false;
      this.radius = 0.0F;
      this.c(Kc.RENDER);
   }

   public zD(String var1) {
      this.textureKey = var1;
      this.WG = false;
      this.radius = 0.0F;
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      db.iW.adT();
      db.iW.adZ();
      if (this.WH != null) {
         this.WH.accept(null);
      }

      boolean var2 = false;
      if (this.WC != null) {
         if (this.WG) {
            db.minecraft.UM().q(this.WC);
            var2 = true;
         } else {
            var2 = db.jl.a(this.WC);
         }
      } else if (this.textureKey != null) {
         var2 = db.jl.lZ(this.textureKey);
      }

      if (var2) {
         db.iW.color(1.0F, 1.0F, 1.0F, 1.0F);
         if (this.radius > 0.0F) {
            gI.c(this.x, this.y, this.width, this.height, this.radius);
         } else {
            gI.a(this.x, this.y, 0.0F, 0.0F, this.width, this.height, this.width, this.height);
         }
      }
   }

   @Override
   public void nQ() {
      if (this.WG) {
         db.minecraft.UM().r(this.WC);
      }
   }

   public zD bW(String var1) {
      this.textureKey = var1;
      return this;
   }

   public zD ap(float var1) {
      this.radius = var1;
      return this;
   }

   public zD bp(boolean var1) {
      this.WG = var1;
      return this;
   }

   public zD c(BufferedImage var1) {
      if (this.textureKey != null) {
         db.jl.mg(this.textureKey);
      }

      if (var1 != null) {
         this.textureKey = db.jl.bAb();
         db.jl.e(this.textureKey, var1);
      } else {
         this.textureKey = null;
      }

      return this;
   }

   public zD c(adM<Void> var1) {
      this.WH = var1;
      return this;
   }
}
