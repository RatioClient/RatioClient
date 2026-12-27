package mc;
import com.google.common.primitives.Floats;
import java.util.Comparator;

class bfd$1 implements Comparator<Integer> {
   private final bfd this$0;
   private final float[] val$afloat;
   bfd$1(bfd var1, float[] var2) {
      this.this$0 = var1;
      this.val$afloat = var2;
   }

   public int compare(Integer var1, Integer var2) {
      return Floats.compare(this.val$afloat[var2], this.val$afloat[var1]);
   }
}
