package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.apache.commons.lang3.mutable.MutableInt;

public class D extends avb implements gk {
   public MutableInt de;
   protected List<Integer> df;

   public D(String var1, int var2, String var3) {
      super(var1, var2, var3);
   }

   @Override
   public MutableInt cG() {
      return this.de;
   }

   @Override
   public void a(MutableInt var1) {
      this.de = var1;
      this.b(var1.getValue());
   }

   @Override
   public int getKey() {
      return this.i();
   }

   @Override
   public int cH() {
      return super.h();
   }

   @Override
   public int i() {
      return this.de == null ? 0 : this.de.intValue();
   }

   @Override
   public void b(int var1) {
      if (!this.z(var1)) {
         super.b(var1);
         this.de.setValue(var1);
      }
   }

   @Override
   public gk y(int var1) {
      if (this.df == null) {
         this.df = new ArrayList<>();
      }

      this.df.add(var1);
      return this;
   }

   @Override
   public gk a(Xv.a var1) {
      return this.y(db.jG.j(var1));
   }

   @Override
   public boolean z(int var1) {
      return db.jI.z(var1) ? true : this.df != null && this.df.contains(var1);
   }

   @Override
   public String getTitle() {
      return LC.translate(this.g());
   }

   @Override
   public String cI() {
      return LC.translate(this.e());
   }

   @Override
   public int cJ() {
      return super.i();
   }
}
