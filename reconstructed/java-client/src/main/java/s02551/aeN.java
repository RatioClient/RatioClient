package net.badlion.a;
import mc.*;


import java.util.List;
import java.util.Objects;

public class aeN implements Comparable<aeN> {

   @Override
   public int compareTo(aeN var1) {
      return this.e(var1);
   }
   private Vg itemStack;
   private aeL baB;
   private List<aeN> baC;

   public aeN(Vg var1, aeL var2) {
      this.itemStack = var1;
      this.baB = var2;
   }

   public aeN(Vg var1) {
      this.itemStack = var1;
   }

   public Vg BB() {
      return this.itemStack;
   }

   public void x(Vg var1) {
      this.itemStack = var1;
   }

   public aeL avY() {
      return this.baB;
   }

   public void L(List<aeN> var1) {
      this.baC = var1;
   }

   public List<aeN> avZ() {
      return this.baC;
   }

   public void a(aeL var1) {
      this.baB = var1;
   }

   public int e(aeN var1) {
      Vg var2 = this.itemStack;
      Vg var3 = var1.itemStack;
      int var4 = var2.kC().aap();
      int var5 = var3.kC().aap();
      if (var4 > var5) {
         return 1;
      } else {
         return var4 == var5 ? 0 : -1;
      }
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (!(var1 instanceof aeN)) {
         return false;
      } else {
         aeN var2 = (aeN)var1;
         return !this.itemStack.equals(var2.itemStack) ? false : Objects.equals(this.baB, var2.baB);
      }
   }

   @Override
   public int hashCode() {
      int var1 = this.itemStack.hashCode();
      return 31 * var1 + (this.baB != null ? this.baB.hashCode() : 0);
   }
}
