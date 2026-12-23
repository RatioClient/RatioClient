package net.badlion.a;
import mc.*;

import com.google.common.base.Function;
import com.google.common.collect.Lists;
import java.util.Arrays;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class aOQ extends aOH implements Vi {
   public static final Function<zx, Vg> cUA = new aOR();
   private final wm cUB;

   public aOQ(wm var1) {
      super(var1);
      this.cUB = var1;
   }

   @NotNull
   @Override
   public List<Vg> getContents() {
      return Lists.transform(Arrays.asList(this.cUB.a), cUA);
   }

   @NotNull
   @Override
   public List<Vg> abk() {
      return Lists.transform(Arrays.asList(this.cUB.b), cUA);
   }

   @NotNull
   @Override
   public Vg abm() {
      zx var1 = this.cUB.h();
      return var1 == null ? aOE.cUp : var1.getBadlionItemStack();
   }

   @Override
   public int abn() {
      return this.cUB.c;
   }

   @NotNull
   @Override
   public Vg cS(int var1) {
      zx var2 = this.cUB.b[var1];
      return var2 == null ? aOE.cUp : var2.getBadlionItemStack();
   }

   @NotNull
   @Override
   public Vg abl() {
      return aOE.cUp;
   }

   @NotNull
   @Override
   public Vg abj() {
      zx var1 = this.cUB.p();
      return var1 == null ? aOE.cUp : var1.getBadlionItemStack();
   }
}
