package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Stack;

public class aJN extends aJX<aJR, aJQ> {
   public aJN() {
      super(new aJT(), new aJS());
   }

   @Override
   protected List<aJQ> a(aKc<aJR> var1) {
      ArrayList var2 = new ArrayList();
      List var3 = var1.bDM();
      Stack var4 = new Stack();

      for (int var5 = 0; var5 < var3.size(); var5++) {
         aKc.a var6 = var5 == 0 ? null : (aKc.a)var3.get(var5 - 1);
         aKc.a var7 = (aKc.a)var3.get(var5);
         aKc.a var8 = var5 == var3.size() - 1 ? null : (aKc.a)var3.get(var5 + 1);
         aJR var9 = var6 == null ? null : (aJR)var6.bDP();
         if (var7.bDN() == aKc.b.GROUP) {
            var2.addAll(this.a(var7.bDO()));
            if (var9 != null) {
               if (var9.bDG() == aJR.a.IDENTIFIER) {
                  var2.add(new aJQ(aJQ.a.FUNCTION, ((aJR)var6.bDP()).getValue(), this.b(var7.bDO()) + 1));
                  if (var5 > 1) {
                     aKc.a var10 = (aKc.a)var3.get(var5 - 2);
                     var9 = (aJR)var10.bDP();
                  } else {
                     var9 = null;
                  }
               }

               if (var9 != null) {
                  if (var9.bDG() == aJR.a.NEGATE) {
                     var2.add(new aJQ(aJQ.a.PUSH_FLOAT, -1.0F));
                     var2.add(new aJQ(aJQ.a.MULTIPLY));
                  } else if (var9.bDG() == aJR.a.INVERT) {
                     var2.add(new aJQ(aJQ.a.INVERT));
                  }
               }
            }

            aJQ var12 = this.a(var4, var6, var7, var8);
            if (var12 != null) {
               var2.add(var12);
            }
         } else {
            aJR var13 = (aJR)var7.bDP();
            if (var13.bDG() == aJR.a.OPERATOR) {
               if (var8 == null) {
                  throw this.a(var6, var7, var8, "Invalid token " + var13);
               }

               if (var5 == var3.size() - 1) {
                  throw this.a(var6, var7, var8, "Invalid token " + var13);
               }

               if (var5 == 0) {
                  if (!"+".equals(var13.getValue()) && !"-".equals(var13.getValue())) {
                     throw this.a(var6, var7, var8, "Invalid token " + var13);
                  }
               } else {
                  var4.push(var13);
               }
            } else if (var13.bDG() == aJR.a.NUMBER) {
               if (var9 != null && !var4.contains(var9) && var9.bDG() != aJR.a.COMMA && var9.bDG() != aJR.a.OPERATOR && var9.bDG() != aJR.a.NEGATE) {
                  throw this.a(var6, var7, var8, "Invalid token " + var13);
               }

               var2.add(new aJQ(aJQ.a.PUSH_FLOAT, Float.parseFloat(var13.getValue())));
               if (var9 != null && var9.bDG() == aJR.a.NEGATE) {
                  var2.add(new aJQ(aJQ.a.PUSH_FLOAT, -1.0F));
                  var2.add(new aJQ(aJQ.a.MULTIPLY));
               }

               aJQ var11 = this.a(var4, var6, var7, var8);
               if (var11 != null) {
                  var2.add(var11);
               }
            } else if (var13.bDG() == aJR.a.IDENTIFIER && (var8 == null || var8.bDN() != aKc.b.GROUP)) {
               var2.add(new aJQ(aJQ.a.PUSH_IDENTIFIER, var13.getValue()));
               if (var9 != null) {
                  if (var9.bDG() == aJR.a.NEGATE) {
                     var2.add(new aJQ(aJQ.a.PUSH_FLOAT, -1.0F));
                     var2.add(new aJQ(aJQ.a.MULTIPLY));
                  } else if (var9.bDG() == aJR.a.INVERT) {
                     var2.add(new aJQ(aJQ.a.INVERT));
                  }
               }

               aJQ var14 = this.a(var4, var6, var7, var8);
               if (var14 != null) {
                  var2.add(var14);
               }
            }
         }
      }

      if (!var4.isEmpty()) {
         throw new aJY("Operator stack was not empty at the end of compilation!");
      } else {
         return var2;
      }
   }

   private int b(aKc<aJR> var1) {
      int var2 = 0;

      for (aKc.a var4 : var1.bDM()) {
         if (var4.bDP() != null && ((aJR)var4.bDP()).bDG() == aJR.a.COMMA) {
            var2++;
         }
      }

      return var2;
   }

   private aJQ a(Stack<aJR> var1, aKc.a<aJR> var2, aKc.a<aJR> var3, aKc.a<aJR> var4) {
      if (!var1.isEmpty()) {
         aJR var5 = (aJR)var1.pop();
         aJQ var6 = var5.bDI();
         if (var6 == null) {
            throw this.a(var2, var3, var4, "Null instruction for operator token " + var5);
         } else {
            return var6;
         }
      } else {
         return null;
      }
   }

   private aJY a(aKc.a<aJR> var1, aKc.a<aJR> var2, aKc.a<aJR> var3, String var4) {
      StringBuilder var5 = new StringBuilder();
      var5.append(var4).append(" ");
      if (var1 != null) {
         var5.append(var1).append(" ");
      }

      if (var2 != null) {
         var5.append(var2).append(" ");
      }

      if (var3 != null) {
         var5.append(var3);
      }

      return new aJY(var5.toString());
   }
}
