package net.badlion.clientcommon.type.transformer;
import mc.*;

import org.objectweb.asm.signature.SignatureVisitor;

class h extends SignatureVisitor {
   h(g var1, int var2) {
      super(var2);
      this.cBW = var1;
   }

   public void visitBaseType(char var1) {
      this.cBW.cBV[0] = String.valueOf(var1);
      super.visitBaseType(var1);
   }

   public void visitClassType(String var1) {
      this.cBW.cBV[0] = var1;
      super.visitClassType(var1);
   }
}
