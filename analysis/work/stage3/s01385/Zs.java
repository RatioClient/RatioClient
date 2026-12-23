package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class Zs extends Zj {
   public Zs(String var1, aCN var2) {
      super(var1, var2);
      super.eA(true);
   }

   public Zs(String var1, aCN var2, net.badlion.clientcommon.util.cx<Boolean> var3) {
      super(var1, var2);
      super.eA(true);
      this.ago = var3;
   }

   public Zs(String var1, String var2, aCN var3) {
      super(var1, var2, var3);
      super.eA(true);
   }

   public Zs(String var1, aCN var2, MutableBoolean var3) {
      super(var1, null, var2);
      super.O(var3);
   }

   public Zs(String var1, String var2, aCN var3, MutableBoolean var4) {
      super(var1, var2, var3);
      super.O(var4);
   }

   public Zs(String var1, String var2, aCN var3, net.badlion.clientcommon.util.cx<aCN> var4) {
      super(var1, var2, var3, var4);
      super.eA(true);
   }
}
