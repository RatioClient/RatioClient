package net.badlion.a;
import mc.*;

import java.util.regex.Pattern;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;

public class aJq extends MethodVisitor {
   private net.badlion.clientcommon.type.transformer.e cCa;
   private int access;
   private Class cBR;
   public Class cCb;

   public aJq(int var1, MethodVisitor var2) {
      super(var1, var2);
   }

   public void a(net.badlion.clientcommon.type.transformer.e var1, int var2, Class var3) {
      this.cCa = var1;
      this.access = var2;
      this.cBR = var3;
   }

   public void visitCode() {
      if (this.cCb == null) {
         throw new RuntimeException("NO HOOK CLASS FOUND FOR CLASS VISITOR: " + this.cBR.getName() + " " + this.cCa.getSignature());
      } else if (this.cCa.getName().equals("<init>")) {
         throw new RuntimeException("Invalid method type visitor (constructor): " + this.cBR.getName() + " " + this.cCa.getSignature());
      } else {
         super.visitCode();
         this.bzQ();
         this.mv.visitMethodInsn(184, net.badlion.clientcommon.type.transformer.f.getClassName(this.cCb), "hook", this.bzR(), false);
         Label var1 = new Label();
         this.mv.visitJumpInsn(153, var1);
         this.mv.visitInsn(177);
         this.mv.visitLabel(var1);
         this.mv.visitFrame(3, 0, null, 0, null);
      }
   }

   private void bzQ() {
      net.badlion.clientcommon.type.transformer.f.a var1 = net.badlion.clientcommon.type.transformer.f.lT(this.cCa.getSignature());
      int var2 = 0;
      if ((this.access & 8) == 0) {
         this.mv.visitVarInsn(25, 0);
         var2++;
      }

      for (net.badlion.clientcommon.type.transformer.f.b var4 : var1.bzO()) {
         var2 = var4.loadFromStack(this.mv, var2);
      }
   }

   private String bzR() {
      StringBuilder var1 = new StringBuilder("(");
      if ((this.access & 8) == 0) {
         var1.append("L").append(net.badlion.clientcommon.type.transformer.f.getClassName(this.cBR)).append(";");
      }

      String var2 = this.cCa.getSignature().split(Pattern.quote("("))[1].split(Pattern.quote(")"))[0];
      var1.append(var2);
      var1.append(")Z");
      return var1.toString();
   }
}
