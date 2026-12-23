package net.badlion.a;
import mc.*;

public class IH<T extends IH<?>> extends AI<T> {
   private net.badlion.clientcommon.util.co<Boolean> akS = null;
   private boolean selected = false;

   public IH(String var1) {
      this("", (String)null, var1);
   }

   public IH(String var1, String var2) {
      this("", var1, var2);
   }

   public IH(gN var1, String var2) {
      super("", var1, var2);
   }

   public IH(String var1, String var2, String var3) {
      super(var1, var2, var3);
   }

   public IH(String var1, gN var2, String var3) {
      super(var1, var2, var3);
   }

   public IH<?> s(net.badlion.clientcommon.util.co<Boolean> var1) {
      this.akS = var1;
      return this;
   }

   @Override
   public void a(IR var1) {
      boolean var2 = this.isSelected();
      if (var2 != this.selected) {
         this.selected = var2;
         if (this.selected) {
            this.bT("tab-active");
         } else {
            this.bU("tab-active");
         }
      }

      super.a(var1);
   }

   private boolean isSelected() {
      return this.akS == null ? false : this.akS.get();
   }
}
