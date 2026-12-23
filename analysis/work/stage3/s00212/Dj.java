package net.badlion.a;
import mc.*;

import com.google.common.base.Function;

public class Dj<T> extends Dg<T> {
   public Dj(String var1, T var2, T[] var3) {
      this(var1, (T)var2, (T[])var3, null);
   }

   public Dj(String var1, T var2, T[] var3, net.badlion.clientcommon.util.cx<T> var4) {
      this(var1, (T)var2, (T[])var3, var4, null);
   }

   public Dj(String var1, T var2, T[] var3, net.badlion.clientcommon.util.cx<T> var4, Function<T, String> var5) {
      super(var1, (T)var2, (T[])var3, var4, var5);
   }

   @Override
   public void setTitle(String var1) {
   }

   @Override
   protected De<T, ?> j(T var1) {
      return (De<T, ?>)new DD<>(var1, new Dl(this)).l(new Dk(this, var1)).s(this.nk().Ky(), this.nl().Ky());
   }
}
