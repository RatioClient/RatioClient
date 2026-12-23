package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.aBP;
import net.badlion.a.aCN;

public class aj extends aCN {
   private transient aCN cEO;
   @aBP
   private boolean set = false;

   public aj(int var1) {
      super(var1);
   }

   public aj(int var1, boolean var2) {
      super(var1);
      this.enabled = var2;
   }

   public void P(aCN var1) {
      this.cEO = var1;
   }

   public aCN bBe() {
      return this.cEO;
   }

   public void bBf() {
      this.set = false;
   }

   @Override
   public aCN.a bqU() {
      return !this.set && this.cEO != null ? this.cEO.bqU() : super.bqU();
   }

   @Override
   public U Ay() {
      return !this.set && this.cEO != null ? this.cEO.Ay() : super.Ay();
   }

   @Override
   public int brc() {
      return !this.set && this.cEO != null ? this.cEO.brc() : super.brc();
   }

   @Override
   public void setColor(int var1) {
      super.setColor(var1);
      this.set = true;
   }

   @Override
   public void b(U var1) {
      super.b(var1);
      this.set = true;
   }

   @Override
   public void d(aCN.a var1) {
      super.d(var1);
      this.set = true;
   }

   @Override
   public boolean isEnabled() {
      return !this.set && this.cEO != null ? this.cEO.isEnabled() : super.isEnabled();
   }

   @Override
   public void setEnabled(boolean var1) {
      super.setEnabled(var1);
      this.set = true;
   }

   public aj Q(aCN var1) {
      super.K(var1);
      this.set = true;
      return this;
   }
}
