package net.badlion.a;
import mc.*;
import mc.akw;
import mc.dm;
import mc.dn;
import mc.dp;
import mc.dr;
import mc.dt;
import mc.du;
import mc.dv;
import mc.dx;
import mc.dz;
import mc.ea;
import mc.pk;
import mc.pm;


import com.google.common.base.Preconditions;
import java.io.File;
import java.io.IOException;
import java.io.InputStream;

public class aPw implements VM {
   @Override
   public VN f(InputStream var1) throws IOException {
      return new aPx(dx.a(var1));
   }

   @Override
   public VN l(File var1) throws IOException {
      return new aPx(dx.a(var1));
   }

   @Override
   public VN adw() {
      return new aPx(new dn());
   }

   @Override
   public VO adx() {
      return new aPy(new du());
   }

   @Override
   public UT f(VN var1) {
      akw var2 = akw.c(((aPx)var1).bJp());
      return var2 == null ? null : new aOy(var2);
   }

   @Override
   public VN b(UT var1) {
      dn var2 = new dn();
      ((aOy)var1).bJg().b(var2);
      return new aPx(var2);
   }

   @Override
   public UI a(VN var1, Yc var2) {
      pk var3 = pm.a(((aPx)var1).bJp(), ((aQG)var2).bJN());
      return var3 == null ? null : var3.getBadlionEntity();
   }

   @Override
   public VN j(UI var1) {
      dn var2 = new dn();
      return ((aOq)var1).bJe().d(var2) ? new aPx(var2) : null;
   }

   @Override
   public Vg[] a(VO var1, int var2) {
      Preconditions.checkArgument(var2 > 0, "Slot count must be at least 1.");
      throw new IllegalStateException("readInventoryFromCompound() is not yet implemented in 1.8.9.");
   }

   @Override
   public String x(Object var1) {
      if (var1 == null) {
         return null;
      } else if (var1 instanceof ea) {
         String var2 = ((ea)var1).a_();
         String var3 = net.badlion.clientcommon.util.cm.mH(var2);
         return var3 != null ? var3 : var2;
      } else if (var1 instanceof dm) {
         return Byte.toString(((dm)var1).f());
      } else if (var1 instanceof dz) {
         return Short.toString(((dz)var1).e());
      } else if (var1 instanceof dt) {
         return Integer.toString(((dt)var1).d());
      } else if (var1 instanceof dv) {
         return Long.toString(((dv)var1).c());
      } else if (var1 instanceof dr) {
         return Float.toString(((dr)var1).h());
      } else {
         return var1 instanceof dp ? Double.toString(((dp)var1).g()) : var1.toString();
      }
   }
}
