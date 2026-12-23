package net.badlion.a;
import mc.*;

@aNJ
public class aOc {
   public static final aOc DEFAULT = new aOc();
   private aOd animationType = aOd.SINGLE;
   private float transitionTime = 0.2F;

   public aOd bIE() {
      return this.animationType;
   }

   public float bIF() {
      return this.transitionTime;
   }

   public void a(aOd var1) {
      this.animationType = var1;
   }

   public void ex(float var1) {
      this.transitionTime = var1;
   }

   @Override
   public boolean equals(Object var1) {
      if (var1 == this) {
         return true;
      } else if (!(var1 instanceof aOc)) {
         return false;
      } else {
         aOc var2 = (aOc)var1;
         if (!var2.G(this)) {
            return false;
         } else if (Float.compare(this.bIF(), var2.bIF()) != 0) {
            return false;
         } else {
            aOd var3 = this.bIE();
            aOd var4 = var2.bIE();
            return var3 == null ? var4 == null : var3.equals(var4);
         }
      }
   }

   protected boolean G(Object var1) {
      return var1 instanceof aOc;
   }

   @Override
   public int hashCode() {
      byte var1 = 59;
      int var2 = 1;
      var2 = var2 * 59 + Float.floatToIntBits(this.bIF());
      aOd var3 = this.bIE();
      return var2 * 59 + (var3 == null ? 43 : var3.hashCode());
   }

   @Override
   public String toString() {
      return "ModelAnimationProperties(animationType=" + this.bIE() + ", transitionTime=" + this.bIF() + ")";
   }
}
