package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableInt;

public class gp {
   private String prefix;
   private boolean sa;
   private final MutableInt[] sb;
   private String value;

   public gp(String var1) {
      this(var1, false);
   }

   public gp(String var1, boolean var2) {
      this.prefix = var1;
      this.sa = var2;
      this.sb = new MutableInt[]{new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1), new MutableInt(-1)};
      this.value = "";
   }

   public String getPrefix() {
      return this.sa ? LC.translate(this.prefix) : this.prefix;
   }

   public void setPrefix(String var1) {
      this.e(var1, false);
   }

   public void e(String var1, boolean var2) {
      this.prefix = var1;
      this.sa = var2;
   }

   public MutableInt[] my() {
      return this.sb;
   }

   public String getValue() {
      return this.value;
   }

   public void setValue(String var1) {
      this.value = var1;
   }
}
