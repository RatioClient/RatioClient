package net.badlion.a;
import mc.*;

import java.nio.ByteBuffer;
import java.nio.ByteOrder;
import net.badlion.clientcommon.util.Internals;

public class aJK implements aJA {
   public static final aJK cJX = new aJK();

   private aJK() {
   }

   @Override
   public aJz iL(int var1) {
      return this.f(Internals.UNSAFE.allocateMemory(var1), var1);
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
      return this.f(aJv.getAddress(var1), var1.capacity());
   }

   @Override
   public aJz f(long var1, int var3) {
      return (aJz)(ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN ? new aJL(var1, var3) : new aJM(var1, var3));
   }

   @Override
   public aJz c(aJz var1) {
      return (aJz)(ByteOrder.nativeOrder() == ByteOrder.BIG_ENDIAN
         ? new aJL(var1.bDn(), var1.bDo(), var1.position(), var1.limit(), var1.capacity())
         : new aJM(var1.bDn(), var1.bDo(), var1.position(), var1.limit(), var1.capacity()));
   }
}
