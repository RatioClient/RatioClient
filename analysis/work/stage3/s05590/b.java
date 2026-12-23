package net.badlion.clientcommon.type.transformer;
import mc.*;

import org.objectweb.asm.Handle;
import org.objectweb.asm.Label;
import org.objectweb.asm.MethodVisitor;

public class b extends MethodVisitor {
   protected boolean arJ = false;

   public b(int var1, MethodVisitor var2) {
      super(var1, var2);
   }

   public void visitFrame(int var1, int var2, Object[] var3, int var4, Object[] var5) {
      if (!this.arJ) {
         super.visitFrame(var1, var2, var3, var4, var5);
      }
   }

   public void visitInsn(int var1) {
      if (!this.arJ) {
         super.visitInsn(var1);
      }
   }

   public void visitIntInsn(int var1, int var2) {
      if (!this.arJ) {
         super.visitIntInsn(var1, var2);
      }
   }

   public void visitVarInsn(int var1, int var2) {
      if (!this.arJ) {
         super.visitVarInsn(var1, var2);
      }
   }

   public void visitTypeInsn(int var1, String var2) {
      if (!this.arJ) {
         super.visitTypeInsn(var1, var2);
      }
   }

   public void visitTryCatchBlock(Label var1, Label var2, Label var3, String var4) {
      if (!this.arJ) {
         super.visitTryCatchBlock(var1, var2, var3, var4);
      }
   }

   public void visitFieldInsn(int var1, String var2, String var3, String var4) {
      if (!this.arJ) {
         super.visitFieldInsn(var1, var2, var3, var4);
      }
   }

   public void visitMethodInsn(int var1, String var2, String var3, String var4) {
      if (!this.arJ) {
         super.visitMethodInsn(var1, var2, var3, var4);
      }
   }

   public void visitMethodInsn(int var1, String var2, String var3, String var4, boolean var5) {
      if (!this.arJ) {
         super.visitMethodInsn(var1, var2, var3, var4, var5);
      }
   }

   public void visitInvokeDynamicInsn(String var1, String var2, Handle var3, Object... var4) {
      if (!this.arJ) {
         super.visitInvokeDynamicInsn(var1, var2, var3, var4);
      }
   }

   public void visitJumpInsn(int var1, Label var2) {
      if (!this.arJ) {
         super.visitJumpInsn(var1, var2);
      }
   }

   public void visitLabel(Label var1) {
      if (!this.arJ) {
         super.visitLabel(var1);
      }
   }

   public void visitLdcInsn(Object var1) {
      if (!this.arJ) {
         super.visitLdcInsn(var1);
      }
   }

   public void visitLocalVariable(String var1, String var2, String var3, Label var4, Label var5, int var6) {
      if (!this.arJ) {
         super.visitLocalVariable(var1, var2, var3, var4, var5, var6);
      }
   }

   public void visitLineNumber(int var1, Label var2) {
      if (!this.arJ) {
         super.visitLineNumber(var1, var2);
      }
   }

   public void visitIincInsn(int var1, int var2) {
      if (!this.arJ) {
         super.visitIincInsn(var1, var2);
      }
   }

   public void visitMaxs(int var1, int var2) {
      if (!this.arJ) {
         super.visitMaxs(var1, var2);
      }
   }

   public void visitEnd() {
      if (!this.arJ) {
         super.visitEnd();
      }
   }
}
