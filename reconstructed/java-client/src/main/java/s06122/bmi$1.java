package mc;
import java.util.concurrent.Callable;

class bmi$1 implements Callable<String> {
   private final bmi this$0;
   private final int[][] val$aint;
   bmi$1(bmi var1, int[][] var2) {
      this.this$0 = var1;
      this.val$aint = var2;
   }

   public String call() {
      StringBuilder var1 = new StringBuilder();

      for (int[] var5 : this.val$aint) {
         if (var1.length() > 0) {
            var1.append(", ");
         }

         var1.append(var5 == null ? "null" : var5.length);
      }

      return var1.toString();
   }
}
