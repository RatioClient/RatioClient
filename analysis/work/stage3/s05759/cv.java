package net.badlion.clientcommon.util;
import mc.*;

public class cv<L, M, R> {
   private final L left;
   private final M middle;
   private final R right;

   private cv(L var1, M var2, R var3) {
      this.left = (L)var1;
      this.middle = (M)var2;
      this.right = (R)var3;
   }

   public L getLeft() {
      return this.left;
   }

   public M getMiddle() {
      return this.middle;
   }

   public R getRight() {
      return this.right;
   }

   public static <L, M, R> cv<L, M, R> b(L var0, M var1, R var2) {
      return new cv<>((L)var0, (M)var1, (R)var2);
   }
}
