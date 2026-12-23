package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import java.util.Arrays;
import java.util.List;

public class AK<T, D extends AK<T, ?>> extends AO<D> {
   private final String text;
   private final List<T> Ea;
   private final net.badlion.clientcommon.util.cx<T> Ln;
   private final Function<T, String> YJ;
   private T YK;

   public AK(String var1, T var2, T[] var3, net.badlion.clientcommon.util.cx<T> var4) {
      this(var1, (T)var2, Arrays.asList((T[])var3), var4, new AL());
   }

   public AK(String var1, T var2, T[] var3, net.badlion.clientcommon.util.cx<T> var4, Function<T, String> var5) {
      this(var1, (T)var2, Arrays.asList((T[])var3), var4, var5);
   }

   public AK(String var1, T var2, List<T> var3, net.badlion.clientcommon.util.cx<T> var4, Function<T, String> var5) {
      super(var1);
      this.text = var1;
      this.Ea = var3;
      this.Ln = var4;
      this.YJ = var5;
      this.YK = (T)var2;
      this.Cd();
   }

   private void Cd() {
      this.setLabel(this.getText());
   }

   private String getText() {
      String var1 = this.YK.toString();
      if (this.YJ != null) {
         var1 = (String)this.YJ.apply(this.YK);
      }

      return LC.translate(this.text, var1);
   }

   @Override
   public void onClick() {
      int var1 = this.Ea.indexOf(this.YK);
      if (var1 + 1 == this.Ea.size()) {
         this.YK = this.Ea.get(0);
      } else {
         this.YK = this.Ea.get(var1 + 1);
      }

      this.Cd();
      if (this.Ln != null) {
         this.Ln.update(this.YK);
      }
   }
}
