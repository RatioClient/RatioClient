package net.badlion.a;
import mc.*;

public abstract class ug<T> extends tU {
   protected T value;

   public ug(String var1, T var2) {
      super(var1, LC.b("Cancel"), LC.b("Save"));
      this.value = (T)var2;
      this.setup();
   }

   @Override
   public void close(boolean var1) {
      super.close(var1);
      db.minecraft.k(null);
   }

   @Override
   public void wL() {
      super.wL();
      this.save();
   }

   public abstract void save();
}
