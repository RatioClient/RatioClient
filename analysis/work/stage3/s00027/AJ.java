package net.badlion.a;
import mc.*;

public class AJ<T extends AJ<?>> extends Ae<T> implements At {
   private final At.a Yw;
   private boolean toggled;
   private boolean Yl;
   private final String YH;
   private final String YI;

   public AJ(String var1, String var2, At.a var3) {
      this(var1, var2, false, var3);
   }

   public AJ(gN var1, gN var2, At.a var3) {
      this(var1, var2, false, var3);
   }

   public AJ(String var1, String var2, boolean var3, At.a var4) {
      super(var3 ? var2 : var1);
      this.toggled = var3;
      this.YH = var1;
      this.YI = var2;
      this.a(new Kc[]{Kc.MOUSE_CLICK, Kc.MOUSE_HOVER, Kc.CURSOR_TYPE});
      this.Yw = var4;
   }

   public AJ(gN var1, gN var2, boolean var3, At.a var4) {
      this(var1.nz(), var2.nz(), var3, var4);
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Yl = false;
         return false;
      } else {
         return this.Yl = this.H(var1, var2);
      }
   }

   @Override
   protected aCN e(IR var1) {
      gM var2 = this.nv();
      return this.Yl && var2.oh() != null ? var2.oh() : super.e(var1);
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 0 && this.H(var1, var2)) {
         this.onClick();
         return true;
      } else {
         return false;
      }
   }

   @Override
   public void onClick() {
      this.toggled = !this.toggled;
      this.Cc();
      if (this.Yw != null) {
         this.Yw.onClick();
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) ? gG.a.HAND : null;
   }

   public T bH(boolean var1) {
      this.toggled = var1;
      this.Cc();
      return (T)this;
   }

   private void Cc() {
      if (this.toggled) {
         this.textureKey = this.YI;
      } else {
         this.textureKey = this.YH;
      }
   }

   public boolean BY() {
      return this.toggled;
   }
}
