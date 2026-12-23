package net.badlion.a;
import mc.*;

import java.util.List;
import java.util.Spliterators;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class ang {
   private final anl[][] bAC;

   private ang(anl[][] var1) {
      this.bAC = var1;
   }

   public static ang al(List<Vg> var0) {
      anl[][] var1 = new anl[9][];

      for (int var2 = 0; var2 < 9; var2++) {
         var1[var2] = new anl[6];

         for (int var3 = 0; var3 < 6; var3++) {
            int var4 = var2 + var3 * 9;
            Vg var5 = var4 < var0.size() ? (Vg)var0.get(var4) : null;
            anl var6 = anl.from(var5);
            var1[var2][var3] = var6;
         }
      }

      return new ang(var1);
   }

   public List<ani> aPw() {
      return StreamSupport.stream(Spliterators.spliteratorUnknownSize(new anj(), 0), false).filter(var1 -> var1.a(this)).collect(Collectors.toList());
   }

   public anl bt(int var1, int var2) {
      return this.bAC[var1][var2];
   }

   public boolean aPx() {
      for (int var1 = 0; var1 < 9; var1++) {
         for (int var2 = 0; var2 < 6; var2++) {
            if (this.bAC[var1][var2] == anl.FOSSIL) {
               return true;
            }
         }
      }

      return false;
   }
}
