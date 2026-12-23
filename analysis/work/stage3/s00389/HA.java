package net.badlion.a;
import mc.*;

public class HA extends Ab<HA> {
   protected final uT aju;
   protected boolean Hx = false;
   protected boolean selected = false;

   public HA(uT var1) {
      this.aju = var1;
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_HOVER, Kc.MOUSE_CLICK});
      this.bT("resource-pack-element-hover");
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      boolean var4 = super.m(var1, var2, var3);
      if (!var4 && !this.selected && this.H(var1, var2)) {
         this.selected = true;
         var4 = true;
         this.aju.l(this);
      }

      return var4;
   }

   @Override
   public boolean d(int var1, int var2, boolean var3) {
      if (var3) {
         this.Hx = false;
         return false;
      } else {
         return this.Hx = this.H(var1, var2);
      }
   }

   @Override
   protected aCN d(gM<?> var1) {
      return db.eX() && this.FR() ? var1.oh() : super.d(var1);
   }

   public boolean FR() {
      return this.Hx;
   }

   public void FS() {
      this.selected = false;
   }

   public void focus() {
      this.selected = true;
   }
}
