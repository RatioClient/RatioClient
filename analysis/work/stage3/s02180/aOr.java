package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.Nullable;

public class aOr extends aOq implements UJ {
   private final beb cUa;

   public aOr(beb var1) {
      super(var1);
      this.cUa = var1;
   }

   @Override
   public boolean XS() {
      return this.cUa instanceof bem;
   }

   @Override
   public boolean XT() {
      return this.cUa instanceof bej;
   }

   @Override
   public boolean XU() {
      return this.cUa instanceof bdm;
   }

   @Override
   public boolean XV() {
      return this.cUa instanceof beq;
   }

   @Override
   public boolean XW() {
      return this.cUa instanceof beh;
   }

   @Override
   public boolean XX() {
      return this.cUa instanceof bds;
   }

   @Override
   public boolean XY() {
      return this.cUa instanceof bdn;
   }

   @Override
   public boolean XZ() {
      return this.cUa instanceof bdm;
   }

   @Override
   public boolean Ya() {
      return this.cUa instanceof bdr;
   }

   @Override
   public boolean Yb() {
      return this.cUa instanceof beg;
   }

   @Override
   public void p(float var1, float var2, float var3) {
      this.cUa.b(var1, var2, var3);
   }

   @Override
   public MC XG() {
      return null;
   }

   @Override
   public void b(MC var1) {
   }

   @Override
   public net.badlion.clientcommon.util.bK XI() {
      return null;
   }

   @Override
   public void a(net.badlion.clientcommon.util.bK var1) {
   }

   @Override
   public boolean XJ() {
      return false;
   }

   @Override
   public boolean XK() {
      return false;
   }

   @Override
   public float Yc() {
      return this.cUa.b();
   }

   @Override
   public float Yd() {
      return this.cUa.g();
   }

   @Override
   public float Ye() {
      return this.cUa.i();
   }

   @Override
   public boolean XM() {
      return false;
   }

   @Nullable
   @Override
   public XX XP() {
      return null;
   }

   @Override
   public boolean XQ() {
      return false;
   }

   @Override
   public int XR() {
      return 0;
   }

   @Override
   public int QQ() {
      return -1;
   }

   @Override
   public boolean e(Vg var1) {
      return false;
   }

   @Override
   public int hashCode() {
      return this.cUa.hashCode();
   }

   @Override
   public boolean equals(Object var1) {
      if (this == var1) {
         return true;
      } else if (var1 != null && this.getClass() == var1.getClass()) {
         aOr var2 = (aOr)var1;
         return this.cUa.equals(var2.cUa);
      } else {
         return false;
      }
   }
}
