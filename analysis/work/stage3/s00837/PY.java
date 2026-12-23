package net.badlion.a;
import mc.*;

public class PY {
   private final Qa aHc;
   private int width;
   private int height;
   private int id = -1;
   private Up aHd;
   private boolean disabled;

   public PY(Qa var1, int var2, int var3) {
      this.aHc = var1;
      this.width = var2;
      this.height = var3;
   }

   public Qa Tu() {
      return this.aHc;
   }

   public int getWidth() {
      return this.width;
   }

   protected void setWidth(int var1) {
      this.width = var1;
   }

   public int getHeight() {
      return this.height;
   }

   protected void setHeight(int var1) {
      this.height = var1;
   }

   public int getId() {
      if (this.id == -1) {
         throw new UnsupportedOperationException("Element is not set up yet!");
      } else {
         return this.id;
      }
   }

   void cz(int var1) {
      this.id = var1;
   }

   public Up Tv() {
      return this.aHd;
   }

   public void b(Up var1) {
      this.aHd = var1;
   }

   public void b(boolean var1, String[] var2) {
      this.b(new PZ(this, var1, var2));
   }

   public boolean Tw() {
      return this.disabled;
   }

   public void setDisabled(boolean var1) {
      this.disabled = var1;
   }
}
