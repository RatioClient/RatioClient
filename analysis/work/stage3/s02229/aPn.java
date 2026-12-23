package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.Collection;
import java.util.List;
import java.util.UUID;

public class aPn implements VF {
   private aPo cVe;
   private final bcy cVf;

   public aPn(bcy var1) {
      this.cVf = var1;
   }

   public bcy bJn() {
      return this.cVf;
   }

   @Override
   public VG lz() {
      if (this.cVf.a() == null) {
         return null;
      } else {
         if (this.cVe == null) {
            this.cVe = new aPo(this.cVf.a());
         }

         return this.cVe;
      }
   }

   @Override
   public VH o(UUID var1) {
      bdc var2 = this.cVf.a(var1);
      return var2 == null ? null : new aPp(var2);
   }

   @Override
   public VH eb(String var1) {
      bdc var2 = this.cVf.a(var1);
      return var2 == null ? null : new aPp(var2);
   }

   @Override
   public List<VH> acT() {
      Collection var1 = this.cVf.d();
      ArrayList var2 = new ArrayList(var1.size());

      for (bdc var4 : var1) {
         var2.add(new aPp(var4));
      }

      return var2;
   }

   @Override
   public List<VH> acU() {
      List var1 = awh.a.sortedCopy(this.cVf.d());
      ArrayList var2 = new ArrayList(var1.size());

      for (bdc var4 : var1) {
         var2.add(new aPp(var4));
      }

      return var2;
   }
}
