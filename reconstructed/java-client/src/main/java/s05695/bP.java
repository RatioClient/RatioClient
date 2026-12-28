package net.badlion.clientcommon.util;
import mc.*;


import java.lang.reflect.ParameterizedType;
import java.lang.reflect.Type;

final class bP implements ParameterizedType {
   private final Type[] cIC;
   private final Type cID;
   bP(Type[] var1, Type var2) {
      this.cIC = var1;
      this.cID = var2;
   }

   @Override
   public Type[] getActualTypeArguments() {
      return this.cIC;
   }

   @Override
   public Type getRawType() {
      return this.cID;
   }

   @Override
   public Type getOwnerType() {
      return null;
   }
}
