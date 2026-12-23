package mc;
import com.google.common.collect.Iterators;
import java.util.Iterator;
import java.util.List;

class ne$1<S> implements Iterable<S> {
   ne$1(ne var1, Class var2) {
      this.this$0 = var1;
      this.val$localvar_getByClass_0 = var2;
   }

   @Override
   public Iterator<S> iterator() {
      List var1 = (List)ne.a(this.this$0).get(this.this$0.b(this.val$localvar_getByClass_0));
      if (var1 == null) {
         return Iterators.emptyIterator();
      } else {
         Iterator var2 = var1.iterator();
         return Iterators.filter(var2, this.val$localvar_getByClass_0);
      }
   }
}
