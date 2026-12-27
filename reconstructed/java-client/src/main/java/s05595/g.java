package net.badlion.clientcommon.type.transformer;
import mc.*;


import java.util.List;
import org.objectweb.asm.signature.SignatureVisitor;

final class g extends SignatureVisitor {
   private final List cBU;
   boolean cBT;
   final String[] cBV;

   g(int var1, List var2, String[] var3) {
      super(var1);
      this.cBU = var2;
      this.cBV = var3;
      this.cBT = false;
   }

   public void visitClassType(String var1) {
      System.out.println("Visit class: " + var1);
      if (this.cBT) {
         this.cBU.add(f.b.ARRAY);
         this.cBT = false;
      } else {
         this.cBU.add(f.b.CLS);
      }

      super.visitClassType(var1);
   }

   public SignatureVisitor visitArrayType() {
      System.out.println("Visit Array");
      this.cBT = true;
      return super.visitArrayType();
   }

   public void visitBaseType(char var1) {
      System.out.println("Param type: " + var1);
      if (this.cBT) {
         this.cBU.add(f.b.ARRAY);
         this.cBT = false;
      } else {
         this.cBU.add(f.b.fromDescritor(var1));
      }

      super.visitBaseType(var1);
   }

   public SignatureVisitor visitReturnType() {
      return new h(this, 327680);
   }
}
