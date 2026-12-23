package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableInt;
import org.joml.Vector2i;

public class IJ<T extends IJ<?>> extends Ab<IJ<T>> implements zd {
   private static final int all = 5;
   private static final int alm = 10;
   protected IJ.a aln = IJ.a.LEFT;
   protected boolean alo = false;
   protected boolean alp = true;
   protected boolean alq = false;
   protected boolean alr = false;
   protected boolean als = false;
   protected int padding = 14;
   private final Vector2i alt = new Vector2i(-1, -1);
   private final MutableInt alu = new MutableInt(0);
   private float opacity = 1.0F;

   public IJ() {
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_HOVER, Kc.TICK, Kc.MOUSE_MOVE});
      this.bT("hover-tooltip");
      this.aH(6);
      this.Wg = false;
   }

   @Override
   public void init() {
      super.init();
      if (this.alp) {
         this.GD();
      }

      if (!this.alq) {
         this.bj(true);
      }
   }

   @Override
   public void no() {
      super.no();
      if (this.alp) {
         this.GD();
      }
   }

   @Override
   public boolean a(Kc var1) {
      return var1 == Kc.TICK ? true : super.a(var1);
   }

   @Override
   public void a(IR var1) {
      if (this.aln.withMouse || this.alq) {
         this.GD();
      }

      super.a(var1);
   }

   @Override
   public void tick() {
      super.tick();
      int var1 = this.Bm();
      int var2 = this.Bn();
      boolean var3 = false;
      if (!this.alt.equals(-1, -1) && !this.als) {
         byte var4 = 100;
         var3 = this.alt.distanceSquared(var1, var2) > var4;
      }

      if (!var3 && this.aj(var1, var2)) {
         this.alu.increment();
         if ((this.alu.getValue() > 5 || this.als) && this.cE(true)) {
            this.alt.set(var1, var2);
         }
      } else {
         this.alt.set(-1, -1);
         this.alu.setValue(0);
         this.cE(false);
      }
   }

   @Override
   public void f(float var1, float var2, float var3, float var4) {
      if (this.Wj) {
         super.f(var1, var2, var3, var4);
      }
   }

   @Override
   public void x(float var1, float var2) {
   }

   @Override
   public void moveTo(float var1, float var2) {
   }

   @Override
   public void w(float var1, float var2) {
   }

   private boolean aj(int var1, int var2) {
      boolean var3 = !this.Bd().isHidden() && this.Bd().H(var1, var2);
      if (!var3 && this.alo && this.alr) {
         float var4 = this.x;
         float var5 = this.y;
         float var6 = this.width;
         float var7 = this.height;
         switch (this.aln) {
            case UP:
               var5 -= 15.0F;
               break;
            case DOWN:
               var7 += 15.0F;
               break;
            case LEFT:
               var4 -= 15.0F;
               break;
            case RIGHT:
               var6 += 15.0F;
         }

         var3 = net.badlion.clientcommon.util.ap.b(var1, var2, var4, var5, var6, var7);
      }

      return var3;
   }

   private boolean cE(boolean var1) {
      if (this.alq) {
         return false;
      } else if (this.alo != var1) {
         this.alo = var1;
         this.bj(!var1);
         if (var1) {
            if (this.alp) {
               this.GD();
            }

            this.c(new yZ(300L, 100L));
            this.c(new yX(zc.CENTER, 150L, 8));
            this.AY();
         }

         return true;
      } else {
         return false;
      }
   }

   private void GD() {
      float var1 = 0.0F;
      float var2 = 0.0F;
      int var3 = this.Bm();
      int var4 = this.Bn();
      byte var5 = 10;
      byte var6 = 22;
      float var7 = db.minecraft.UH();
      float var8 = db.minecraft.UI();
      switch (this.aln) {
         case UP:
            var1 = this.Bd().x + this.Bd().width / 2.0F - this.width / 2.0F;
            var2 = this.Bd().y + this.Bd().height + this.padding;
            break;
         case DOWN:
            var1 = this.Bd().x + this.Bd().width / 2.0F - this.width / 2.0F;
            var2 = this.Bd().y - this.height - this.padding;
            break;
         case LEFT:
            var1 = this.Bd().x + this.Bd().width + this.padding;
            var2 = this.Bd().y + this.Bd().height / 2.0F - this.height / 2.0F;
            break;
         case RIGHT:
            var1 = this.Bd().x - this.width - this.padding;
            var2 = this.Bd().y + this.Bd().height / 2.0F - this.height / 2.0F;
            break;
         case MOUSE_TOP:
            var1 = var3 + var5;
            var2 = var4 - this.height - var5;
            break;
         case MOUSE_BOTTOM:
            var1 = var3 + var5;
            var2 = var4 + var6;
            break;
         case MOUSE_LEFT:
            var1 = var3 - this.width - var5 * 2;
            var2 = var4 - this.height / 2.0F;
            break;
         case MOUSE_RIGHT:
            var1 = var3 + var5 * 2;
            var2 = var4 - this.height / 2.0F;
      }

      if (var1 + this.width > var7) {
         var1 = this.Bd().x - this.width / 2.0F;
      } else if (var1 < 0.0F) {
         var1 = 0.0F;
      }

      if (var2 + this.height > var8) {
         var2 = this.VV.y - this.height / 2.0F;
      } else if (var2 < 0.0F) {
         var2 = 0.0F;
      }

      super.moveTo(var1, var2);
   }

   public T a(IJ.a var1) {
      this.aln = var1;
      return (T)this;
   }

   public T cF(boolean var1) {
      this.alp = var1;
      return (T)this;
   }

   public T cG(boolean var1) {
      this.alq = var1;
      return (T)this;
   }

   public T cH(boolean var1) {
      this.alr = var1;
      return (T)this;
   }

   public T cI(boolean var1) {
      this.als = var1;
      return (T)this;
   }

   public T bu(int var1) {
      this.padding = var1;
      return (T)this;
   }

   @Override
   protected aCN d(gM<?> var1) {
      aCN var2 = var1.getColor();
      return new aCN().K(var2).dL(var2.getAlpha() * this.opacity);
   }

   @Override
   public void a(Jg var1, Ji var2) {
      Jg var3 = var1.Iv();
      aCN var4 = var3.Il();
      var3.o(new aCN().K(var4).dL(var4.getAlpha() * this.opacity));
      super.a(var3, var2);
   }

   @Override
   public void setOpacity(float var1) {
      this.opacity = var1;
   }

   @Override
   public void As() {
      this.opacity = 1.0F;
   }

   public static enum a {
      UP(false),
      DOWN(false),
      LEFT(false),
      RIGHT(false),
      MOUSE_TOP(true),
      MOUSE_BOTTOM(true),
      MOUSE_LEFT(true),
      MOUSE_RIGHT(true);

      private final boolean withMouse;

      private a(boolean var3) {
         this.withMouse = var3;
      }
   }
}
