package net.badlion.a;
import mc.*;

public class Ay<T extends Ay<?>> extends Aq<T> implements zd {
   protected final aND Yv = new aND(0.0F, 10.0F);
   protected boolean Yl;
   protected At.a Yw;
   protected float opacity = 1.0F;
   private boolean Yx;

   public Ay() {
      this.c(Kc.MOUSE_HOVER);
      this.bT("button default-outline default-rounding");
   }

   @Override
   public void a(IR var1) {
      super.a(var1);
      this.Yv.update();
      gM var2 = this.nv();
      aCN var3 = this.d(var2);
      Ji var4 = var2.oe();
      float var5 = this.width;
      if (var2.ol() && this.VV != null) {
         var5 = this.VV.width;
      }

      gI.c(
         this.x,
         this.y,
         var5,
         this.height,
         var4.IC() ? var4.IG() : 0.0F,
         var4.IE() ? var4.II() : 0.0F,
         var4.ID() ? var4.IH() : 0.0F,
         var4.IF() ? var4.IJ() : 0.0F,
         var3
      );
      if (this.Yx) {
         this.b(var4);
      }

      Jg var6 = var2.op();
      if (this.opacity != 1.0F) {
         var6 = var6.Iv();
         var6.o(new aCN().K(var6.Il()).dL(var6.Il().getAlpha() * this.opacity));
      }

      this.a(var6, var4);
   }

   private void b(Ji var1) {
      db.iW.adZ();
      db.iW.n(0, 769, 1, 0);
      gI.a(
         this.x,
         this.y,
         this.width,
         this.height,
         var1.IC() ? var1.IG() : 0.0F,
         var1.IE() ? var1.II() : 0.0F,
         var1.ID() ? var1.IH() : 0.0F,
         var1.IF() ? var1.IJ() : 0.0F,
         new aCN(-1),
         true,
         net.badlion.clientcommon.mods.render.aw.cbr
      );
      db.iW.n(770, 771, 1, 0);
   }

   @Override
   public void onClick() {
      if (this.Yw != null) {
         this.Yw.onClick();
      }
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Yl = false;
      } else {
         this.Yl = this.H(var1, var2);
      }

      this.Yv.g(this.Yl ? 1.0F : 0.0F);
      return this.Yl;
   }

   protected aCN d(gM<?> var1) {
      aCN var2;
      if (var1.oh() != null) {
         var2 = var1.getColor().c(var1.oh(), this.Yv.bHo());
         var2.dL(var2.getAlpha() * this.opacity);
      } else {
         var2 = var1.getColor();
      }

      return var2;
   }

   public T f(At.a var1) {
      this.Yw = var1;
      return (T)this;
   }

   public boolean tl() {
      return this.Yl;
   }

   @Override
   public void setOpacity(float var1) {
      this.opacity = var1;
   }

   @Override
   public void As() {
      this.opacity = 1.0F;
   }

   public T bE(boolean var1) {
      this.Yx = var1;
      return (T)this;
   }
}
