package net.badlion.a;
import mc.*;

@aNJ
public class aNU {
   private aNV animationType;
   private int framesPerAnimation;

   public aNU(aNV var1, int var2) {
      this.animationType = var1;
      this.framesPerAnimation = var2;
   }

   public aNV bIn() {
      return this.animationType;
   }

   public int bIo() {
      return this.framesPerAnimation;
   }

   public void a(aNV var1) {
      this.animationType = var1;
   }

   public void jt(int var1) {
      this.framesPerAnimation = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aNU)) {
         return false;
      } else {
         aNU var2 = (aNU)var1;
         if (!var2.G(this)) {
            return false;
         } else if (this.bIo() != var2.bIo()) {
            return false;
         } else {
            aNV var3 = this.bIn();
            aNV var4 = var2.bIn();
            return var3 == null ? var4 == null : var3.equals(var4);
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aNU;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + this.bIo();
      aNV var3 = this.bIn();
      return var2 * 59 + (var3 == null ? 43 : var3.hashCode());
   }

   @Override
   public String toString() {
      return "PetAnimationData(animationType=" + this.bIn() + ", framesPerAnimation=" + this.bIo() + ")";
   }
}
