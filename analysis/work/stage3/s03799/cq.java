package net.badlion.a;
import mc.*;

import java.util.List;
import org.apache.logging.log4j.LogManager;
import org.apache.logging.log4j.Logger;

public class cq extends bgl {
   private static final Logger f = LogManager.getLogger();
   private final bgl hh;
   private final int packPos;
   private net.badlion.a.cq hi;

   public cq(bgl var1, int var2) {
      super((jy)null, null, false, var1.c(), null);
      this.hh = var1;
      this.packPos = var2;
   }

   public void a(net.badlion.a.cq var1) {
      this.hi = var1;
   }

   public int eq() {
      return this.packPos;
   }

   @Override
   public List<bgh> a() {
      return this.hi != null ? this.hi.a() : this.hh.g;
   }

   @Override
   public boolean b() {
      return this.hi != null ? this.hi.b() : this.hh.i;
   }

   @Override
   public String a(String var1, bgl.a var2) {
      if (this.d(var1)) {
         if (this == var2.b) {
            f.warn("Unable to resolve texture due to upward reference: " + var1 + " in " + this.hh.b);
            return "missingno";
         } else {
            String var3 = this.hh.c.get(var1.substring(1));
            if (var3 == null && this.hi != null) {
               var3 = this.hi.a(var1, var2);
            }

            var2.b = this;
            if (var3 != null && this.d(var3)) {
               var3 = var2.a.a(var3, var2);
            }

            return var3 != null && !this.d(var3) ? var3 : "missingno";
         }
      } else {
         return var1;
      }
   }

   private boolean d(String var1) {
      return var1.charAt(0) == '#';
   }

   @Override
   public jy e() {
      return this.hh.e();
   }

   @Override
   public bgl f() {
      return this.hi != null ? this.hi.f() : this.hh;
   }

   @Override
   public bgr g() {
      return new bgr(this.a(bgr.b.b), this.a(bgr.b.c), this.a(bgr.b.d), this.a(bgr.b.e), this.a(bgr.b.f), this.a(bgr.b.g));
   }

   private bgq a(bgr.b var1) {
      bgr var2 = this.hh.j;
      return this.hi != null && !var2.c(var1) ? this.hi.a(var1) : var2.b(var1);
   }
}
