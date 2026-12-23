package net.badlion.a;
import mc.*;

import org.jetbrains.annotations.NotNull;

public class aOE extends aOO {
   public static final Vg cUp = new aOE();

   private aOE() {
      super(new zx(afi.a, 0));
   }

   @Override
   public boolean isEmpty() {
      return true;
   }

   @NotNull
   @Override
   public Vg aaL() {
      return this;
   }

   @Override
   public boolean l(Vg var1) {
      return var1.isEmpty();
   }

   @Override
   public boolean m(Vg var1) {
      return var1.isEmpty();
   }

   @Override
   public void c(VN var1) {
      throw new UnsupportedOperationException("Cannot deserialize EmptyItemStack.");
   }

   @Override
   public void d(VN var1) {
      throw new UnsupportedOperationException("Cannot serialize EmptyItemStack.");
   }

   @Override
   public void e(VN var1) {
      throw new UnsupportedOperationException("Cannot mutate EmptyItemStack.");
   }

   @Override
   public void dR(String var1) {
      throw new UnsupportedOperationException("Cannot mutate EmptyItemStack.");
   }

   @Override
   public void cR(int var1) {
      throw new UnsupportedOperationException("Cannot mutate EmptyItemStack.");
   }

   @Override
   public void aaU() {
      throw new UnsupportedOperationException("Cannot mutate EmptyItemStack.");
   }

   @Override
   public void k(String var1, int var2) {
      throw new UnsupportedOperationException("Cannot mutate EmptyItemStack.");
   }
}
