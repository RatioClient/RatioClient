package net.badlion.a;
import mc.*;

import java.util.Objects;
import java.util.Stack;

public class aJO extends aKd<aJO.a, aJQ> {
   private final Stack<Object> stack = new Stack<>();
   private final aJV cJY;

   public aJO(aJV var1) {
      this.cJY = var1;
   }

   @Override
   protected void reset() {
      this.stack.clear();
   }

   @Override
   protected void a(aJW<aJQ> var1, int var2) {
      aJQ var3 = (aJQ)var1.Uz().get(var2);
      switch (var3.bDE()) {
         case MULTIPLY:
            float var19 = this.b(var3);
            float var27 = this.b(var3);
            this.stack.push(var27 * var19);
            break;
         case DIVIDE:
            float var18 = this.b(var3);
            float var26 = this.b(var3);
            this.stack.push(var26 / var18);
            break;
         case SUBTRACT:
            float var17 = this.b(var3);
            float var25 = this.b(var3);
            this.stack.push(var25 - var17);
            break;
         case ADD:
            float var16 = this.b(var3);
            float var24 = this.b(var3);
            this.stack.push(var24 + var16);
            break;
         case MODULO:
            float var15 = this.b(var3);
            float var23 = this.b(var3);
            this.stack.push(var23 % var15);
            break;
         case AND:
            boolean var29 = this.c(var3);
            boolean var30 = this.c(var3);
            this.stack.push(var30 && var29);
            break;
         case OR:
            boolean var28 = this.c(var3);
            boolean var7 = this.c(var3);
            this.stack.push(var7 || var28);
            break;
         case GREATER_EQUAL:
            float var14 = this.b(var3);
            float var22 = this.b(var3);
            this.stack.push(var22 >= var14);
            break;
         case LESS_EQUAL:
            float var13 = this.b(var3);
            float var21 = this.b(var3);
            this.stack.push(var21 <= var13);
            break;
         case EQUAL:
            this.stack.push(Objects.equals(this.d(var3), this.d(var3)));
            break;
         case GREATER:
            float var12 = this.b(var3);
            float var20 = this.b(var3);
            this.stack.push(var20 > var12);
            break;
         case LESS:
            float var11 = this.b(var3);
            float var5 = this.b(var3);
            this.stack.push(var5 < var11);
            break;
         case NOT_EQUAL:
            this.stack.push(!Objects.equals(this.d(var3), this.d(var3)));
            break;
         case INVERT:
            boolean var6 = this.c(var3);
            this.stack.push(!var6);
            break;
         case PUSH_IDENTIFIER:
            String var8 = (String)var3.bDF()[0];

            try {
               Object var9 = this.cJY.mJ(var8);
               this.stack.push(var9);
               break;
            } catch (aJU var10) {
               throw this.a(var3, var10.getMessage(), true);
            }
         case FUNCTION:
            this.a(var3);
            break;
         case PUSH_FLOAT:
            float var4 = (Float)var3.bDF()[0];
            this.stack.push(var4);
            break;
         default:
            throw new aKe("Unknown instruction type: " + var3.bDE());
      }
   }

   private void a(aJQ var1) {
      String var2 = (String)var1.bDF()[0];
      int var3 = (Integer)var1.bDF()[1];
      Object[] var4 = new Object[var3];

      for (int var5 = 0; var5 < var3; var5++) {
         if (this.stack.isEmpty()) {
            StringBuilder var6 = new StringBuilder();
            var6.append(var5);

            for (int var7 = 0; var7 < var5; var7++) {
               if (var7 == 0) {
                  var6.append(" [");
               }

               var6.append(var4[var7]).append(", ");
               if (var7 == var5 - 1) {
                  var6.append("]");
               }
            }

            throw this.a(var1, "Expected " + var3 + " values on the stack for function '" + var2 + "', got " + var6, false);
         }

         var4[var3 - 1 - var5] = this.d(var1);
      }

      try {
         Object var9 = this.cJY.r(var2, var4);
         this.stack.push(var9);
      } catch (aJU var8) {
         throw this.a(var1, var8.getMessage(), true);
      }
   }

   private float b(aJQ var1) {
      Object var2 = this.d(var1);
      if (!(var2 instanceof Float)) {
         throw this.a(var1, "Invalid value on stack, expected float, got " + var2.getClass().getName() + "(" + var2 + ")", true);
      } else {
         return (Float)var2;
      }
   }

   private boolean c(aJQ var1) {
      Object var2 = this.d(var1);
      if (!(var2 instanceof Boolean)) {
         throw this.a(var1, "Invalid value on stack, expected boolean, got " + var2.getClass().getName() + "(" + var2 + ")", true);
      } else {
         return (Boolean)var2;
      }
   }

   private Object d(aJQ var1) {
      if (this.stack.isEmpty()) {
         throw this.a(var1, "Empty stack", false);
      } else {
         Object var2 = this.stack.pop();
         if (var2 == null) {
            throw this.a(var1, "Invalid value on stack expected non-null, got null", true);
         } else {
            return var2;
         }
      }
   }

   private aKe a(aJQ var1, String var2, boolean var3) {
      StringBuilder var4 = new StringBuilder();
      var4.append("Instruction: ").append(var1.toString()).append(", ");
      var4.append(var2);
      if (var3) {
         var4.append("\n");
         var4.append("Stack: ");
         if (this.stack.isEmpty()) {
            var4.append("empty");
         } else {
            for (Object var6 : this.stack) {
               var4.append(var6).append(", ");
            }

            var4.setLength(var4.length() - 2);
         }
      }

      return new aKe(var4.toString());
   }

   protected aJO.a bDD() {
      if (this.stack.isEmpty()) {
         throw new aKe("Stack is empty at end of evaluation");
      } else {
         Object var1 = this.stack.pop();
         if (!this.stack.isEmpty()) {
            throw new aKe("Stack has more than one element at end of evaluation");
         } else if (var1 == null) {
            throw new aKf("Null value on stack");
         } else if (var1 instanceof Boolean) {
            return new aJO.a((Boolean)var1);
         } else if (var1 instanceof Float) {
            return new aJO.a((Float)var1);
         } else {
            throw new aKf("Unresolvable result '" + var1 + "' (" + var1.getClass().getName() + ")");
         }
      }
   }

   public static class a {
      public final Boolean cKa;
      public final Float cKb;

      public a(Boolean var1) {
         this.cKa = var1;
         this.cKb = null;
      }

      public a(Float var1) {
         this.cKa = null;
         this.cKb = var1;
      }
   }
}
