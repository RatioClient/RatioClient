package net.badlion.a;
import mc.*;

public class AM<T extends AM<?>> extends Ay<T> {
   private final String ED;
   private boolean selected = false;
   private net.badlion.clientcommon.util.co<Boolean> YL = new AN(this);

   public AM() {
      this("");
   }

   public AM(String var1) {
      this.ED = var1;
   }

   @Override
   public void a(IR var1) {
      boolean var2 = this.isSelected();
      if (var2 != this.selected) {
         this.selected = var2;
         if (this.selected) {
            this.bT("transparent-select-button-selected");
            this.bT(this.ED + "-selected");
         } else {
            this.bU("transparent-select-button-selected");
            this.bU(this.ED + "-selected");
         }
      }

      super.a(var1);
   }

   public T j(net.badlion.clientcommon.util.co<Boolean> var1) {
      this.YL = var1;
      return (T)this;
   }

   public boolean isSelected() {
      return this.YL.get();
   }
}
