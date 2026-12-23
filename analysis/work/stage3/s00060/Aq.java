package net.badlion.a;
import mc.*;

public abstract class Aq<T extends Aq<?>> extends zu<T> implements At {
   private boolean Yd = true;

   protected Aq() {
      this.a(new Kc[]{Kc.RENDER, Kc.MOUSE_CLICK, Kc.CURSOR_TYPE});
   }

   @Override
   public boolean m(int var1, int var2, int var3) {
      if (var3 == 0 && this.H(var1, var2)) {
         if (this.Yd && db.getInstance().getWrapper().getActiveModProfile().getBetterframesConfig().getButtonSounds().getValue()) {
            db.minecraft.VF();
         }

         this.onClick();
         if (this.dd != null && this.dd.Ii()) {
            db.getInstance().fu().S(this.Bp());
            this.a(null);
         }

         return true;
      } else {
         return false;
      }
   }

   @Override
   public gG.a B(int var1, int var2) {
      return this.H(var1, var2) ? gG.a.HAND : super.B(var1, var2);
   }

   @Override
   public abstract void onClick();

   public T bB(boolean var1) {
      this.Yd = var1;
      return (T)this;
   }
}
