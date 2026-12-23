package net.badlion.a;
import mc.*;

import java.util.Arrays;

public class bd extends bb {
   @Override
   public boolean a(wn var1, adm var2, cj var3, adm var4, cj var5) {
      akw var6 = var2.s(var3);
      akw var7 = var4.s(var5);
      if (var6 instanceof aln && var7 instanceof aln) {
         eu[] var8 = ((aln)var6).a;
         eu[] var9 = ((aln)var7).a;
         if (!Arrays.equals((Object[])var8, (Object[])var9)) {
            return this.c(new ix(var5, var8));
         }
      }

      return false;
   }
}
