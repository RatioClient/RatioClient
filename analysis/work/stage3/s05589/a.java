package net.badlion.clientcommon.type.transformer;
import mc.*;

import java.lang.reflect.Constructor;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import net.badlion.a.aJp;
import org.objectweb.asm.ClassVisitor;
import org.objectweb.asm.ClassWriter;
import org.objectweb.asm.FieldVisitor;
import org.objectweb.asm.MethodVisitor;

public class a extends ClassVisitor {
   private Map<e, Class<? extends MethodVisitor>> cBM = new HashMap<>();
   private Map<c, Integer> cBN = new HashMap<>();
   private Map<e, Integer> cBO = new HashMap<>();
   private List<d> innerClasses = new ArrayList<>();
   private List<e> cBP = new ArrayList<>();
   private List<c> cBQ = new ArrayList<>();
   private final Class cBR;
   private boolean cBS = false;

   public a(int var1, ClassWriter var2, Class var3) {
      this(var1, var2, false, var3);
   }

   public a(int var1, ClassWriter var2, boolean var3, Class var4) {
      super(var1, var2);
      this.cBS = var3;
      this.cBR = var4;
   }

   public void a(String var1, String var2, String var3, int var4) {
      this.innerClasses.add(new d(var1, var2, var3, var4));
   }

   public void a(String var1, String var2, Class<? extends MethodVisitor> var3) {
      this.a(new e(var1, var2), var3);
   }

   public void a(e var1, Class<? extends MethodVisitor> var2) {
      this.cBM.put(var1, var2);
   }

   public void d(String var1, String var2, int var3) {
      this.a(new e(var1, var2), var3);
   }

   public void a(e var1, int var2) {
      this.cBO.put(var1, var2);
   }

   public void e(String var1, String var2, int var3) {
      this.a(new c(var1, var2), var3);
   }

   public void a(c var1, int var2) {
      this.cBN.put(var1, var2);
   }

   public void visitSource(String var1, String var2) {
      super.visitSource(var1, var2);

      for (d var4 : this.innerClasses) {
         this.visitInnerClass(var4.getName(), var4.bzL(), var4.bzM(), var4.getAccess());
      }
   }

   public FieldVisitor visitField(int var1, String var2, String var3, String var4, Object var5) {
      c var6 = new c(var2, var3);
      if (this.cBN.containsKey(var6)) {
         this.cBQ.add(var6);
         var1 = this.cBN.get(var6);
      }

      return super.visitField(var1, var2, var3, var4, var5);
   }

   public MethodVisitor visitMethod(int var1, String var2, String var3, String var4, String[] var5) {
      e var6 = new e(var2, var3);
      if (this.cBO.containsKey(var6)) {
         this.cBP.add(var6);
         var1 = this.cBO.get(var6);
      }

      MethodVisitor var7 = super.visitMethod(var1, var2, var3, var4, var5);
      if (this.cBM.containsKey(var6)) {
         this.cBP.add(var6);
         Class var8 = this.cBM.get(var6);

         try {
            Constructor var9 = var8.getConstructor(int.class, MethodVisitor.class);
            var9.setAccessible(true);
            MethodVisitor var10 = (MethodVisitor)var9.newInstance(this.api, var7);
            if (var10 instanceof aJp) {
               ((aJp)var10).a(var6, var1, this.cBR);
            }

            return var10;
         } catch (Exception var11) {
            System.out.println("Error visiting method: " + var2 + " desc: " + var3 + " err: " + var11.getClass().getSimpleName() + " -> " + var11.getMessage());
         }
      }

      return var7;
   }

   public ClassWriter bzH() {
      return (ClassWriter)this.cv;
   }

   public boolean bzI() {
      return this.cBS;
   }

   public Map<e, Class<? extends MethodVisitor>> bzJ() {
      return this.cBM;
   }

   public Class bzK() {
      return this.cBR;
   }

   public void visitEnd() {
      super.visitEnd();

      for (c var2 : this.cBN.keySet()) {
         if (!this.cBQ.contains(var2)) {
            System.out.println("ERROR: " + this.cBR.getName() + " Failed to visit field: " + var2.getName() + " type: " + var2.getType());
         }
      }

      for (e var5 : this.cBO.keySet()) {
         if (!this.cBP.contains(var5)) {
            System.out.println("ERROR: " + this.cBR.getName() + " Failed to visit method: " + var5.getName() + " type: " + var5.getSignature());
         }
      }

      for (e var6 : this.cBM.keySet()) {
         if (!this.cBP.contains(var6)) {
            System.out.println("ERROR: " + this.cBR.getName() + " Failed to visit method: " + var6.getName() + " type: " + var6.getSignature());
         }
      }
   }
}
