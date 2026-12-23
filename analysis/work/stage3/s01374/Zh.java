package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class Zh extends YN<Zh, MutableBoolean> {
   private final MutableBoolean aSq;
   private final net.badlion.clientcommon.util.cx<MutableBoolean> Ln;

   public Zh(String var1, MutableBoolean var2) {
      this(var1, var2, null);
   }

   public Zh(String var1, String var2, MutableBoolean var3) {
      super(var1, var2);
      this.aSq = var3;
      this.Ln = null;
   }

   public Zh(String var1, String var2, MutableBoolean var3, net.badlion.clientcommon.util.cx<MutableBoolean> var4) {
      super(var1, var2);
      this.aSq = var3;
      this.Ln = var4;
   }

   public Zh(String var1, MutableBoolean var2, net.badlion.clientcommon.util.cx<MutableBoolean> var3) {
      super(var1);
      this.aSq = var2;
      this.Ln = var3;
   }

   @Override
   public zu<FH> a(YR var1, Yq var2, float var3) {
      return var1.a(this, var2, var3);
   }

   public MutableBoolean aoG() {
      return this.aSq;
   }

   public net.badlion.clientcommon.util.cx<MutableBoolean> Dw() {
      return this.Ln;
   }
}
