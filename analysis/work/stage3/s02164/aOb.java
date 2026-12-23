package net.badlion.a;
import mc.*;

@aNJ
public class aOb {
   private final int frames;
   private final int frameDelay;
   private boolean customFrameDelay;

   public aOb(int var1, int var2, boolean var3) {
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

   public void hJ(boolean var1) {
      this.customFrameDelay = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aOb)) {
         return false;
      } else {
         aOb var2 = (aOb)var1;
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
      return var1 instanceof aOb;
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
      return "ModelAnimationData(frames=" + this.btO() + ", frameDelay=" + this.bHx() + ", customFrameDelay=" + this.btN() + ")";
   }
}
