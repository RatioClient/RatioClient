package net.badlion.a;
import mc.*;

import java.awt.image.BufferedImage;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class Ae<T extends Ae<?>> extends zu<T> implements zd {
   private static final Logger LOGGER = LogManager.getLogger(Ae.class);
   protected net.badlion.clientcommon.util.co<WJ> Xw;
   protected WJ WC;
   protected String textureKey;
   protected boolean Xx;
   protected boolean Xy = false;
   protected boolean Xz = false;
   protected boolean XA = false;
   protected Ae.a XB = Ae.a.HORIZONTAL;
   protected adM<Void> WH;
   protected net.badlion.clientcommon.util.co<aCN> XC;
   private float opacity = 1.0F;

   public Ae(BufferedImage var1) {
      if (var1 != null) {
         this.textureKey = "img-" + var1.hashCode();
         if (!db.jl.md(this.textureKey)) {
            db.jl.e(this.textureKey, var1);
         }
      }

      this.Xy = true;
      this.setup();
   }

   public Ae(net.badlion.clientcommon.util.co<WJ> var1) {
      this.Xw = var1;
      this.setup();
   }

   public Ae(WJ var1) {
      this.WC = var1;
      this.setup();
   }

   public Ae(String var1) {
      this.textureKey = var1;
      this.setup();
   }

   public Ae(gN var1) {
      this(var1 != null ? var1.nz() : null);
   }

   public void f(WJ var1) {
      this.WC = var1;
   }

   public void cb(String var1) {
      this.textureKey = var1;
   }

   public final void a(gN var1) {
      this.cb(var1.nz());
   }

   private void setup() {
      this.c(Kc.RENDER);
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      aCN var2 = this.e(var1);
      var2 = new aCN().K(var2).dL(var2.getAlpha() * this.opacity);
      if (this.WH != null) {
         this.WH.accept(null);
      }

      db.iW.adZ();
      net.badlion.clientcommon.util.j.a var3 = null;
      WJ var4 = this.WC;
      if (this.Xw != null) {
         try {
            var4 = this.Xw.get();
         } catch (Exception var14) {
            LOGGER.error("Failed to get resource location", var14);
         }
      }

      if (var4 != null) {
         if (!this.Xz) {
            if (!db.jl.b(var4)) {
               return;
            }

            var3 = db.jl.c(var4);
         }
      } else if (this.textureKey != null) {
         if (!db.jl.md(this.textureKey)) {
            return;
         }

         var3 = db.jl.mh(this.textureKey);
      }

      float var5 = this.width;
      float var6 = this.height;
      float var7 = this.x;
      float var8 = this.y;
      if (this.XA && var3 != null) {
         float var9 = var3.getWidth();
         float var10 = var3.getHeight();
         switch (this.XB) {
            case HORIZONTAL:
               float var20 = var10 / var9;
               var6 = var5 * var20;
               break;
            case VERTICAL:
               float var19 = var9 / var10;
               var5 = var6 * var19;
               break;
            case BOTH:
               float var11 = var9 / var10;
               var6 = this.height;
               var5 = var6 * var11;
               if (var5 > this.width) {
                  var11 = var10 / var9;
                  var5 = this.width;
                  var6 = var5 * var11;
               }
               break;
            case FILL:
               float var12 = var9 / var10;
               float var13 = var10 / var9;
               var6 = var5 * var13;
               if (var6 < this.height) {
                  var6 = this.height;
                  var5 = var6 * var12;
               }
         }

         var7 += (this.width - var5) / 2.0F;
         var8 += (this.height - var6) / 2.0F;
      }

      gM var16 = this.nv();
      Jg var17 = var16.op();
      Ji var21 = var16.oe();
      if (var4 != null) {
         gI.a((int)var7, (int)var8, var5, var6, var21.IG(), var21.II(), var21.IH(), var21.IJ(), var2, true, true, var4, null, 0.0F, 0.0F, 1.0F, 1.0F);
      } else if (this.textureKey != null) {
         gI.a(
            (int)var7, (int)var8, var5, var6, var21.IG(), var21.II(), var21.IH(), var21.IJ(), var2, true, false, null, this.textureKey, 0.0F, 0.0F, 1.0F, 1.0F
         );
      }

      if (var17.Iu()) {
         var17.q(var21.IC() ? var21.IG() : 0.0F, var21.ID() ? var21.IH() : 0.0F, var21.IF() ? var21.IJ() : 0.0F, var21.IE() ? var21.II() : 0.0F);
         if (var17.It()) {
            gI.a((float)((int)var7), (float)((int)var8), var5, var6, var17);
         } else {
            float var22 = var17.Ij();
            gI.a((int)var7 - var22, (int)var8 - var22, var5 + var22, var6 + var22, var17);
         }
      }
   }

   protected aCN e(IR var1) {
      if (this.XC != null) {
         aCN var2 = this.XC.get();
         if (var2 != null) {
            return var2;
         }
      }

      gM var3 = this.nv();
      return var3.getColor() != null && !gM.DEFAULT_COLOR.equals(var3.getColor()) ? var3.getColor() : new aCN();
   }

   public T bx(boolean var1) {
      this.XA = var1;
      return (T)this;
   }

   public T a(Ae.a var1) {
      this.XB = var1;
      return (T)this;
   }

   public T aq(float var1) {
      db.jl.a(this.WC);
      net.badlion.clientcommon.util.j.a var2 = db.jl.c(this.WC);
      this.p(var2.getWidth() * var1, var2.getHeight() * var1);
      return (T)this;
   }

   public T by(boolean var1) {
      this.Xz = var1;
      return (T)this;
   }

   public T d(adM<Void> var1) {
      this.WH = var1;
      return (T)this;
   }

   public T d(net.badlion.clientcommon.util.co<aCN> var1) {
      this.XC = var1;
      return (T)this;
   }

   public T d(BufferedImage var1) {
      if (!this.Xy) {
         throw new IllegalStateException("Icon is not buffered image type!");
      } else {
         if (this.textureKey != null && this.Xx) {
            db.jl.mg(this.textureKey);
         }

         if (var1 != null) {
            this.textureKey = db.jl.bAb();
            db.jl.e(this.textureKey, var1);
         } else {
            this.textureKey = null;
         }

         return (T)this;
      }
   }

   @Override
   public void setOpacity(float var1) {
      this.opacity = var1;
   }

   @Override
   public void As() {
      this.opacity = 1.0F;
   }

   public T bz(boolean var1) {
      this.Xx = var1;
      return (T)this;
   }

   public static enum a {
      HORIZONTAL,
      VERTICAL,
      BOTH,
      FILL;
   }
}
