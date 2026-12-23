package net.badlion.clientcommon.type.transformer;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.objectweb.asm.MethodVisitor;
import org.objectweb.asm.signature.SignatureReader;

public class f {
   public static f.a lT(String var0) {
      ArrayList var1 = new ArrayList();
      String[] var2 = new String[1];
      SignatureReader var3 = new SignatureReader(var0);
      var3.accept(new g(327680, var1, var2));
      return new f.a(var0, var1, var2[0]);
   }

   public void a(boolean var1, byte var2, char var3, short var4, int var5, long var6, float var8, double var9, e var11, String[] var12) {
      a(this, var1, var2, var3, var4, var5, var6, var8, var9, var11, var12);
   }

   public static void a(f var0, boolean var1, byte var2, char var3, short var4, int var5, long var6, float var8, double var9, e var11, String[] var12) {
   }

   public static String getClassName(Class var0) {
      return var0.getName().replace(".", "/");
   }

   public static class a {
      private final String cBX;
      private final List<f.b> cBY;
      private final String cBZ;

      public a(String var1, List<f.b> var2, String var3) {
         this.cBX = var1;
         this.cBY = var2;
         this.cBZ = var3;
      }

      public String bzN() {
         return this.cBX;
      }

      public List<f.b> bzO() {
         return this.cBY;
      }

      public String bzP() {
         return this.cBZ;
      }
   }

   public static enum b {
      BOOLEAN('Z', 21),
      BYTE('B', 21),
      CHAR('C', 21),
      SHORT('S', 21),
      INT('I', 21),
      LONG('J', 22, 2),
      FLOAT('F', 23),
      DOUBLE('D', 24, 2),
      CLS('L', 25),
      ARRAY('[', 25);

      private char sig;
      private int loadType;
      private int stackIncrement;

      private b(char var3, int var4) {
         this(var3, var4, 1);
      }

      private b(char var3, int var4, int var5) {
         this.sig = var3;
         this.loadType = var4;
         this.stackIncrement = var5;
      }

      public static f.b fromDescritor(char var0) {
         for (f.b var4 : values()) {
            if (var4.sig == var0) {
               return var4;
            }
         }

         return null;
      }

      public int loadFromStack(MethodVisitor var1, int var2) {
         var1.visitVarInsn(this.loadType, var2);
         return var2 + this.stackIncrement;
      }
   }
}
