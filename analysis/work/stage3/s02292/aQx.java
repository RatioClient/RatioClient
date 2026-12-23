package net.badlion.a;
import mc.*;

import java.util.Objects;

public class aQx implements Xu {
   private static final a[] cXn = a.values();
   private ez cXo;

   // $VF: Unable to simplify switch on enum
   // Please report this to the Vineflower issue tracker, at https://github.com/Vineflower/vineflower/issues with a copy of the class file (if you have the rights to distribute it!)
   public static int b(a var0) {
      switch (var0) {
         case a:
            return 0;
         case b:
            return 170;
         case c:
            return 43520;
         case d:
            return 43690;
         case e:
            return 11141120;
         case f:
            return 11141290;
         case g:
            return 16755200;
         case h:
            return 11184810;
         case i:
            return 5592405;
         case j:
            return 5592575;
         case k:
            return 5635925;
         case l:
            return 5636095;
         case m:
            return 16733525;
         case n:
            return 16733695;
         case o:
            return 16777045;
         case p:
         default:
            return 16777215;
      }
   }

   public aQx(ez var1) {
      this.cXo = var1;
   }

   @Override
   public Xu ajK() {
      return this.cXo == null ? new aQx(null) : new aQx(this.cXo.m());
   }

   @Override
   public Xu es(boolean var1) {
      this.bJJ();
      this.cXo.b(var1);
      return this;
   }

   @Override
   public Xu et(boolean var1) {
      this.bJJ();
      this.cXo.a(var1);
      return this;
   }

   @Override
   public Xu eu(boolean var1) {
      this.bJJ();
      this.cXo.d(var1);
      return this;
   }

   @Override
   public Xu ev(boolean var1) {
      this.bJJ();
      this.cXo.e(var1);
      return this;
   }

   @Override
   public Xu ew(boolean var1) {
      this.bJJ();
      this.cXo.c(var1);
      return this;
   }

   @Override
   public Xu f(WY var1) {
      this.bJJ();
      this.cXo.a(var1.toMinecraftEnum(cXn, a.v));
      return this;
   }

   @Override
   public Xu dK(int var1) {
      this.bJJ();
      this.cXo.a(WY.getNearestMinecraftColor(var1, cXn, a.v));
      return this;
   }

   @Override
   public UW ajL() {
      if (this.cXo == null) {
         return null;
      } else {
         ew var1 = this.cXo.i();
         return var1 == null ? null : new aOA(var1);
      }
   }

   @Override
   public UV ajM() {
      if (this.cXo == null) {
         return null;
      } else {
         et var1 = this.cXo.h();
         return var1 == null ? null : new aOz(var1);
      }
   }

   @Override
   public Xu c(UV.a var1, String var2) {
      this.bJJ();
      this.cXo.a(new et(et.a.values()[var1.ordinal()], var2));
      return this;
   }

   @Override
   public Xu c(UW.a var1, Xl var2) {
      this.bJJ();
      this.cXo.a(new ew(ew.a.values()[var1.ordinal()], ((aQu)var2).bJH()));
      return this;
   }

   @Override
   public Xu d(Xu var1) {
      this.bJJ();
      if (this == var1) {
         throw new IllegalArgumentException("Parent style can not be equal to current style");
      } else {
         this.cXo.a(var1 == null ? null : ((aQx)var1).bJI());
         return this;
      }
   }

   @Override
   public Xu ajN() {
      this.bJJ();
      ez var1 = this.cXo;
      var1.e(false);
      var1.a(false);
      var1.c(false);
      var1.d(false);
      var1.b(false);
      var1.a(a.v);
      return this;
   }

   @Override
   public String ajO() {
      return this.cXo == null ? "" : this.cXo.k();
   }

   @Override
   public int getColor() {
      return this.cXo != null && this.cXo.a() != null ? b(this.cXo.a()) : -1;
   }

   @Override
   public boolean hasColor() {
      ez var1 = this.cXo;
      if (var1 == null) {
         return false;
      } else {
         a var2 = var1.a();
         return var2 != null && var2 != a.v;
      }
   }

   @Override
   public boolean isBold() {
      return this.cXo == null ? false : this.cXo.b();
   }

   @Override
   public boolean isItalic() {
      return this.cXo == null ? false : this.cXo.c();
   }

   @Override
   public boolean ajP() {
      return this.cXo == null ? false : this.cXo.e();
   }

   @Override
   public boolean ajQ() {
      return this.cXo == null ? false : this.cXo.d();
   }

   @Override
   public boolean ajR() {
      return this.cXo == null ? false : this.cXo.f();
   }

   public ez bJI() {
      return this.cXo;
   }

   @Override
   public boolean isPresent() {
      return this.cXo != null;
   }

   @Override
   public Xu g(WY var1) {
      if (var1 == WY.RESET) {
         return net.badlion.clientcommon.util.ab.bBc();
      } else {
         ez var2 = this.cXo;
         if (var2 == null) {
            var2 = new ez();
         }

         a var3 = var2.a();
         boolean var4 = var2.b();
         boolean var5 = var2.c();
         boolean var6 = var2.d();
         boolean var7 = var2.e();
         boolean var8 = var2.f();
         switch (var1) {
            case OBFUSCATED:
               var8 = true;
               break;
            case BOLD:
               var4 = true;
               break;
            case STRIKETHROUGH:
               var6 = true;
               break;
            case UNDERLINE:
               var7 = true;
               break;
            case ITALIC:
               var5 = true;
               break;
            default:
               var8 = false;
               var4 = false;
               var6 = false;
               var7 = false;
               var5 = false;
               var3 = var1.toMinecraftEnum(cXn, a.v);
         }

         ez var9 = new ez();
         var9.a(var3).a(var4).b(var5).d(var7).c(var6).e(var8).a(var2.h()).a(var2.i());
         return new aQx(var9);
      }
   }

   @Override
   public WJ ajT() {
      return null;
   }

   @Override
   public boolean ajE() {
      return false;
   }

   private void bJJ() {
      if (this.cXo == null) {
         this.cXo = new ez();
      }
   }

   @Override
   public int hashCode() {
      return this.bJI() == null ? 0 : this.bJI().hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      return !(var1 instanceof Xu) ? false : Objects.equals(this.bJI(), ((Xu)var1).ajS());
   }
}
