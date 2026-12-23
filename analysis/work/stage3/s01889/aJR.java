package net.badlion.a;
import mc.*;

public class aJR implements aKh<String, aJR.a> {
   private static aKj<String> cKd = aKj.o("*", "/", "%").p("+", "-").p(">", "<", ">=", "<=").p("==", "!=").p("&&").p("||");
   private final String value;
   private final aJR.a cKe;

   public aJR(String var1, aJR.a var2) {
      this.value = var1;
      this.cKe = var2;
   }

   public aJR(char var1, aJR.a var2) {
      this(String.valueOf(var1), var2);
   }

   public String getValue() {
      return this.value;
   }

   public aJR.a bDG() {
      return this.cKe;
   }

   @Override
   public String toString() {
      return this.cKe.name() + "(" + this.value + ")";
   }

   public int bDH() {
      return cKd.U(this.value);
   }

   public aJQ bDI() {
      if (this.cKe != aJR.a.OPERATOR) {
         return null;
      } else {
         String var1 = this.getValue();
         switch (var1) {
            case "*":
               return new aJQ(aJQ.a.MULTIPLY);
            case "/":
               return new aJQ(aJQ.a.DIVIDE);
            case "-":
               return new aJQ(aJQ.a.SUBTRACT);
            case "+":
               return new aJQ(aJQ.a.ADD);
            case "%":
               return new aJQ(aJQ.a.MODULO);
            case "&&":
               return new aJQ(aJQ.a.AND);
            case "||":
               return new aJQ(aJQ.a.OR);
            case ">=":
               return new aJQ(aJQ.a.GREATER_EQUAL);
            case "<=":
               return new aJQ(aJQ.a.LESS_EQUAL);
            case "==":
               return new aJQ(aJQ.a.EQUAL);
            case ">":
               return new aJQ(aJQ.a.GREATER);
            case "<":
               return new aJQ(aJQ.a.LESS);
            case "!=":
               return new aJQ(aJQ.a.NOT_EQUAL);
            default:
               return null;
         }
      }
   }

   @aBN
   public static enum a {
      OPERATOR,
      OPEN_PARENTHESIS,
      CLOSE_PARENTHESIS,
      COMMA,
      NEGATE,
      INVERT,
      NUMBER,
      IDENTIFIER;
   }
}
