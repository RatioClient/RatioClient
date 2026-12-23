package net.badlion.a;
import mc.*;

@aNJ
public class aNK {
   public static final aNK DEFAULT = new aNK(1, 150, false);
   private int frames;
   private int frameDelay;
   private boolean customFrameDelay = false;

   public aNK(int var1, int var2, boolean var3) {
      this.frames = var1;
      this.frameDelay = var2;
      this.customFrameDelay = var3;
   }

   public int btO() {
      return this.frames;
   }

   public int bHx() {
      return this.frameDelay;
   }

   public boolean btN() {
      return this.customFrameDelay;
   }

   public void jn(int var1) {
      this.frames = var1;
   }

   public void jo(int var1) {
      this.frameDelay = var1;
   }

   public void hJ(boolean var1) {
      this.customFrameDelay = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aNK)) {
         return false;
      } else {
         aNK var2 = (aNK)var1;
         if (!var2.G(this)) {
            return false;
         } else if (this.btO() != var2.btO()) {
            return false;
         } else {
            return this.bHx() != var2.bHx() ? false : this.btN() == var2.btN();
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aNK;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + this.btO();
      var2 = var2 * 59 + this.bHx();
      return var2 * 59 + (this.btN() ? 79 : 97);
   }

   @Override
   public String toString() {
      return "CosmeticAnimationData(frames=" + this.btO() + ", frameDelay=" + this.bHx() + ", customFrameDelay=" + this.btN() + ")";
   }
}
