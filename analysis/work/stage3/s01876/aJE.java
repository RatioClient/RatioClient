package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import net.badlion.clientcommon.util.Internals;

public class aJE implements aJA {
   public static final aJE cJW = new aJE();

   private aJE() {
   }

   @Override
   public aJz iL(int var1) {
      ByteBuffer var2 = aJv.iJ(var1);
      return new aJD(var2);
   }

   @Override
   public void b(aJz var1) {
      Internals.UNSAFE.freeMemory(var1.bDn());
   }

   @Override
   public aJz a(aJz var1, int var2) {
      long var3 = Internals.UNSAFE.reallocateMemory(var1.bDn(), var2);
      return this.f(var3, var2);
   }

   @Override
   public aJz j(ByteBuffer var1) {
      return new aJD(var1);
   }

   @Override
   public aJz f(long var1, int var3) {
      ByteBuffer var4 = aJv.e(var1, var3);
      return new aJD(var4);
   }

   @Override
   public aJz c(aJz var1) {
      ByteBuffer var2 = aJv.a(var1.bDn(), var1.bDo(), var1.position(), var1.limit(), var1.capacity());
      return new aJD(var2);
   }
}
