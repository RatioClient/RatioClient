package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Set;
import org.apache.commons.lang3.mutable.MutableBoolean;
import org.apache.commons.lang3.tuple.Pair;

public class ayE extends net.badlion.a.aln<ayE> {
   private final axS Fu;
   private final List<Pair<String, zu<?>>> cnU;

   public ayE(axS var1, float var2, FH var3, MutableBoolean var4, Runnable var5, List<Pair<String, zu<?>>> var6) {
      super(var2, var3, var4, var5, new ArrayList<>(var6));
      this.Fu = var1;
      this.cnU = var6;
   }

   public static ayE a(float var0, Runnable var1, axS var2, Set<axS> var3, Set<axR> var4, MutableBoolean var5, Yq var6) {
      float var7;
      float var8;
      if (db.getInstance().fu().hl() == nd.CENTER) {
         var7 = var0 - 16.0F;
         var8 = var7 - 16.0F;
      } else {
         var7 = var0 - 12.0F;
         var8 = var7 - 12.0F;
      }

      FH var9 = new FH(var8, var2.getName() + " [" + var2.bmu().size() + "]", new Aw(new MutableBoolean(var3.contains(var2)), var5x -> {
         if (var5x.isTrue()) {
            var3.add(var2);
            var4.addAll(var2.bmu());
         } else {
            var3.remove(var2);

            for (axR var7x : var2.bmu()) {
               var4.remove(var7x);
            }
         }

         if (var5.isTrue()) {
            var1.run();
         }
      }));
      ArrayList var10 = new ArrayList();

      for (axR var12 : var2.bmu()) {
         var10.add(new Zh(var12.getName(), new MutableBoolean(var4.contains(var12)), var5x -> {
            if (var5x.isTrue()) {
               var4.add(var12);
               if (var3.add(var2)) {
                  var1.run();
               }
            } else {
               var4.remove(var12);
            }
         }).a(var6, var7));
      }

      return new ayE(var2, var7, var9, var5, var1, var10);
   }
}
