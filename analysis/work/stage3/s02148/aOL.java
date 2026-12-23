package net.badlion.a;
import mc.*;

import java.util.Locale;
import java.util.Map;
import java.util.Map.Entry;
import org.jetbrains.annotations.NotNull;

public class aOL implements Vf {
   private final ave minecraft;

   public aOL(ave var1) {
      this.minecraft = var1;
   }

   @NotNull
   @Override
   public Vg aaD() {
      return aOE.cUp;
   }

   @NotNull
   @Override
   public Vg b(UX var1) {
      return this.a(var1, 1);
   }

   @NotNull
   @Override
   public Vg a(UX var1, int var2) {
      return this.a(var1, var2, 0);
   }

   @NotNull
   @Override
   public Vg a(UX var1, int var2, int var3) {
      return new zx(var1 == null ? null : afh.b(var1.name().toLowerCase(Locale.ROOT)), var2, var3).getBadlionItemStack();
   }

   @NotNull
   @Override
   public Vg b(Vl var1) {
      return this.a(var1, 1);
   }

   @NotNull
   @Override
   public Vg a(Vl var1, int var2) {
      return this.a(var1, var2, 0);
   }

   @NotNull
   @Override
   public Vg a(Vl var1, int var2, int var3) {
      return new zx(var1 == null ? null : zw.d(var1.name().toLowerCase(Locale.ROOT)), var2, var3).getBadlionItemStack();
   }

   @NotNull
   @Override
   public Vg a(Ve var1, int var2, int var3) {
      return new zx(var1 == null ? null : zw.d(((Vl)var1.getItem()).name().toLowerCase(Locale.ROOT)), var2, var3).getBadlionItemStack();
   }

   @NotNull
   @Override
   public Vg b(Ve var1) {
      return new zx(((aOI)var1).bJh()).getBadlionItemStack();
   }

   @NotNull
   @Override
   public Vg j(String var1, boolean var2) {
      if (var2) {
         afh var3 = (afh)afh.c.a(new jy(var1));
         if (var3 != null && var3 != afi.a) {
            return new zx(var3).getBadlionItemStack();
         }
      } else {
         zw var4 = (zw)zw.e.a(new jy(var1));
         if (var4 != null) {
            return new zx(var4).getBadlionItemStack();
         }
      }

      return aOE.cUp;
   }

   @NotNull
   @Override
   public Vg c(String var1, int var2, int var3) {
      zw var4 = zw.d(var1);
      return var4 == null ? aOE.cUp : new zx(var4, var2, var3).getBadlionItemStack();
   }

   @NotNull
   @Override
   public Vg cM(int var1) {
      bew var2 = this.minecraft.h;
      if (var2 == null) {
         return aOE.cUp;
      } else if (var1 == 0) {
         zx var4 = var2.bA();
         return var4 == null ? aOE.cUp : var4.getBadlionItemStack();
      } else {
         zx var3 = var2.q(var1 - 1);
         return var3 == null ? aOE.cUp : var3.getBadlionItemStack();
      }
   }

   @NotNull
   @Override
   public Vg dQ(String var1) {
      try {
         return zx.a(ed.a(var1)).getBadlionItemStack();
      } catch (Exception var3) {
         return aOE.cUp;
      }
   }

   @NotNull
   @Override
   public Vg a(VN var1) {
      zx var2 = zx.a(((aPx)var1).bJp());
      return var2 == null ? aOE.cUp : var2.getBadlionItemStack();
   }

   @Override
   public Vg h(Map<String, Object> var1) {
      short var2 = 0;
      int var3 = 1;
      Object var4 = var1.get("damage");
      if (var4 != null) {
         var2 = ((Number)var4).shortValue();
      }

      Object var5 = var1.get("damage");
      if (var5 != null) {
         var3 = ((Number)var5).intValue();
      }

      String var6 = ((String)var1.get("type")).toLowerCase(Locale.ROOT);
      zw var8 = zw.d(var6);
      zx var7;
      if (var8 == null) {
         afh var9 = afh.b(var6);
         if (var9 == null) {
            var7 = new zx(afi.b, var3, var2);
         } else {
            var7 = new zx(var9, var3, var2);
         }
      } else {
         var7 = new zx(var8, var3, var2);
      }

      Object var13 = var1.get("enchantments");
      if (var13 != null && var13 instanceof Map) {
         for (Entry var11 : ((Map)var13).entrySet()) {
            aci var12 = aci.b(var11.getKey().toString().toLowerCase(Locale.ROOT));
            if (var12 != null && var11.getValue() instanceof Integer) {
               var7.a(var12, (Integer)var11.getValue());
            }
         }
      }

      return var7.getBadlionItemStack();
   }

   @Override
   public XW l(WJ var1) {
      return new aQD((afh)afh.c.a(((aQl)var1).getResourceLocation()));
   }

   @Override
   public UX m(WJ var1) {
      try {
         return UX.valueOf(var1.ais().toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var3) {
         return null;
      }
   }

   @Override
   public int a(XW var1) {
      return afh.c.b(((aQD)var1).bJK());
   }

   @Override
   public int c(UX var1) {
      return afh.c.b(afh.b(var1.name().toLowerCase(Locale.ROOT)));
   }

   @Override
   public String b(XW var1) {
      return ((jy)afh.c.c(((aQD)var1).bJK())).toString();
   }

   @Override
   public XX aR(int var1, int var2) {
      return new aQE(((afh)afh.c.a(var1)).a(var2));
   }

   @Override
   public int a(XW var1, XX var2) {
      return ((aQD)var1).bJK().c(((aQE)var2).bJL());
   }

   @Override
   public Vl n(WJ var1) {
      try {
         return Vl.valueOf(var1.ais().toUpperCase(Locale.ROOT));
      } catch (IllegalArgumentException var3) {
         return null;
      }
   }

   @Override
   public XX c(XW var1) {
      return new aQE(((aQD)var1).bJK().Q());
   }

   @Override
   public XX d(UX var1) {
      return new aQE(afh.b(var1.name().toLowerCase(Locale.ROOT)).Q());
   }

   @Override
   public String cN(int var1) {
      zw var2 = zw.b(var1);
      return var2 == null ? null : ((jy)zw.e.c(var2)).toString();
   }

   @Override
   public Ve cO(int var1) {
      zw var2 = zw.b(var1);
      return var2 == null ? null : new aOI(var2);
   }

   @Override
   public Iterable<Ve> aaE() {
      return new aOM(this);
   }
}
