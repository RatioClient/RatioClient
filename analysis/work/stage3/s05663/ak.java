package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.aBP;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class ak extends MutableBoolean {
   private transient MutableBoolean cEP = null;
   @aBP
   private boolean set = false;

   public ak() {
   }

   public ak(boolean var1) {
      super(var1);
   }

   public void ao(MutableBoolean var1) {
      this.cEP = var1;
   }

   public void setValue(Boolean var1) {
      super.setValue(var1);
      this.set = true;
   }

   public void setValue(boolean var1) {
      super.setValue(var1);
      this.set = true;
   }

   public boolean isTrue() {
      return !this.set && this.cEP != null ? this.cEP.isTrue() : super.isTrue();
   }

   public boolean isFalse() {
      return !this.set && this.cEP != null ? this.cEP.isFalse() : super.isFalse();
   }

   public Boolean getValue() {
      return !this.set && this.cEP != null ? this.cEP.getValue() : super.getValue();
   }

   public boolean booleanValue() {
      return !this.set && this.cEP != null ? this.cEP.booleanValue() : super.booleanValue();
   }

   public Boolean toBoolean() {
      return !this.set && this.cEP != null ? this.cEP.toBoolean() : super.toBoolean();
   }

   public boolean equals(Object var1) {
      return var1 instanceof MutableBoolean ? this.booleanValue() == ((MutableBoolean)var1).booleanValue() : false;
   }

   public int hashCode() {
      return this.booleanValue() ? Boolean.TRUE.hashCode() : Boolean.FALSE.hashCode();
   }

   public int compareTo(MutableBoolean var1) {
      boolean var2 = var1.booleanValue();
      boolean var3 = this.booleanValue();
      return var3 == var2 ? 0 : (var3 ? 1 : -1);
   }

   public String toString() {
      return String.valueOf(!this.set && this.cEP != null ? this.cEP : this.booleanValue());
   }

   public boolean isSet() {
      return this.set;
   }

   public void hA(boolean var1) {
      this.setValue(var1);
      this.cEP = null;
      this.set = false;
   }
}
