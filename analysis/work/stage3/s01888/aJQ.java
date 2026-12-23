package net.badlion.a;
import mc.*;

import java.util.Arrays;
import org.jetbrains.annotations.Nullable;

public class aJQ {
   private final aJQ.a cKc;
   @Nullable
   private final Object[] aww;

   public aJQ(aJQ.a var1, Object... var2) {
      this.cKc = var1;
      this.aww = var2;
   }

   public aJQ(aJQ.a var1) {
      this.cKc = var1;
      this.aww = null;
   }

   public aJQ.a bDE() {
      return this.cKc;
   }

   @Nullable
   public Object[] bDF() {
      return this.aww;
   }

   @Override
   public String toString() {
      return this.cKc.name() + (this.aww == null ? "" : Arrays.toString(this.aww));
   }

   @aBN
   public static enum a {
      MULTIPLY,
      DIVIDE,
      SUBTRACT,
      ADD,
      MODULO,
      AND,
      OR,
      GREATER_EQUAL,
      LESS_EQUAL,
      GREATER,
      LESS,
      NOT_EQUAL,
      EQUAL,
      PUSH_IDENTIFIER,
      FUNCTION,
      PUSH_FLOAT,
      INVERT;
   }
}
