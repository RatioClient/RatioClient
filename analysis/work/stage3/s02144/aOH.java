package net.badlion.a;
import mc.*;

import java.util.AbstractList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class aOH implements Vd {
   private final og cUr;

   protected aOH(og var1) {
      this.cUr = var1;
   }

   @NotNull
   @Override
   public List<Vg> getContents() {
      return new aOH.a();
   }

   @NotNull
   @Override
   public Vg cJ(int var1) {
      zx var2 = this.cUr.a(var1);
      return var2 == null ? aOE.cUp : var2.getBadlionItemStack();
   }

   @Override
   public String toString() {
      return "Inventory(wrappedInventory=" + this.cUr + ")";
   }

   protected class a extends AbstractList<Vg> {
      public Vg jv(int var1) {
         zx var2 = aOH.this.cUr.a(var1);
         return var2 == null ? aOE.cUp : var2.getBadlionItemStack();
      }

      @Override
      public int size() {
         return aOH.this.cUr.o_();
      }
   }
}
