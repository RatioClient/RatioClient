package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.List;
import java.util.Objects;
import java.util.Optional;
import java.util.stream.Collectors;

public class amr {
   private final String bxs;
   private final int bxt;

   public amr(String var1, int var2) {
      this.bxs = var1;
      this.bxt = var2;
   }

   public static List<amr> hN(String var0) {
      return var0 == null ? null : Arrays.stream(var0.split(";")).map(amr::hO).filter(Objects::nonNull).collect(Collectors.toList());
   }

   public static amr hO(String var0) {
      String[] var1 = var0.split(":");
      if (var1.length != 2) {
         return null;
      } else {
         try {
            return new amr(var1[0], Integer.parseInt(var1[1]));
         } catch (NullPointerException var3) {
            return null;
         }
      }
   }

   public Optional<amh> a(amd var1) {
      return var1.hH(this.bxs).filter(var1x -> var1x.aMh().size() > this.bxt).map(var1x -> var1x.aMh().get(this.bxt));
   }

   public String aNe() {
      return this.bxs;
   }

   public int aNf() {
      return this.bxt;
   }
}
