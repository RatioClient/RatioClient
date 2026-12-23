package net.badlion.a;
import mc.*;

import org.apache.commons.lang3.mutable.MutableBoolean;

public class Zr extends YN<Zr, String> {
   private final String text;
   private final net.badlion.clientcommon.util.cx<String> Ln;
   private MutableBoolean aSn;
   private net.badlion.clientcommon.util.cx<Boolean> ago;
   private net.badlion.clientcommon.util.cx<String> aeC;
   private net.badlion.clientcommon.util.co<EC> aSC;

   public Zr(String var1, String var2, String var3, net.badlion.clientcommon.util.cx<String> var4) {
      super(var1, var2);
      this.text = var3;
      this.Ln = var4;
   }

   public Zr(String var1, String var2, net.badlion.clientcommon.util.cx<String> var3) {
      super(var1);
      this.text = var2;
      this.Ln = var3;
   }

   public String getText() {
      return this.text;
   }

   public net.badlion.clientcommon.util.cx<String> Dw() {
      return this.Ln;
   }

   @Override
   public zu<FH> a(YR var1, Yq var2, float var3) {
      return var1.a(this, var2, var3);
   }

   public Zr R(MutableBoolean var1) {
      this.aSn = var1;
      return this;
   }

   public Zr O(net.badlion.clientcommon.util.cx<Boolean> var1) {
      this.ago = var1;
      return this;
   }

   public MutableBoolean aoC() {
      return this.aSn;
   }

   public net.badlion.clientcommon.util.cx<Boolean> aoO() {
      return this.ago;
   }

   public Zr P(net.badlion.clientcommon.util.cx<String> var1) {
      this.aeC = var1;
      return this;
   }

   public net.badlion.clientcommon.util.cx<String> aoV() {
      return this.aeC;
   }

   public void u(net.badlion.clientcommon.util.co<EC> var1) {
      this.aSC = var1;
   }

   public net.badlion.clientcommon.util.co<EC> aoW() {
      return this.aSC;
   }
}
