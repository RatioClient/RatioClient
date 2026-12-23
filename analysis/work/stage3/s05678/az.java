package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.aBP;
import org.apache.commons.lang3.mutable.MutableBoolean;

public class az extends MutableBoolean {
   private transient Boolean cFj = null;
   private transient String forceReason;

   public az() {
   }

   public az(boolean var1) {
      super(var1);
   }

   public az(Boolean var1) {
      super(var1);
   }

   public Boolean getValue() {
      return this.cFj == null ? super.getValue() : this.cFj;
   }

   public boolean isFalse() {
      return !this.cFj == null ? super.getValue() : this.cFj;
   }

   public boolean isTrue() {
      return this.cFj == null ? super.getValue() : this.cFj;
   }

   @aBP
   public boolean booleanValue() {
      return this.cFj == null ? super.getValue() : this.cFj;
   }

   public boolean bBu() {
      return this.cFj != null;
   }

   public void Z(Boolean var1) {
      this.cFj = var1;
      this.forceReason = null;
   }

   public void a(Boolean var1, String var2) {
      this.cFj = var1;
      this.forceReason = var2;
   }

   public void setFalse() {
      super.setValue(false);
   }

   public void setTrue() {
      super.setValue(true);
   }

   public String getForceReason() {
      return this.forceReason;
   }

   public boolean bBv() {
      return super.booleanValue();
   }

   public String toString() {
      return "ForcableMutableBoolean(value=" + this.booleanValue() + ", force=" + this.cFj + ", forceReason=" + this.forceReason + ")";
   }
}
