package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.Nullable;

public class aKZ {
   private final List<aKZ.a> cNm = new ArrayList<>();

   public void c(Object var1, @Nullable Object var2) {
      this.cNm.add(new aKZ.a(var1, var2, false));
   }

   public void W(Object var1) {
      this.cNm.add(new aKZ.a(var1, null, true));
   }

   public List<aKZ.a> bFw() {
      return this.cNm;
   }

   public void clear() {
      this.cNm.clear();
   }

   public static class a {
      public final Object cNn;
      public final Object cNo;
      public final boolean cNp;

      public a(Object var1, Object var2, boolean var3) {
         this.cNn = var1;
         this.cNo = var2;
         this.cNp = var3;
      }
   }
}
