package net.badlion.a;
import mc.*;

import java.lang.reflect.Field;
import java.security.PrivilegedAction;

class cT implements PrivilegedAction {
   cT(cS var1, Field var2) {
      this.iD = var1;
      this.iC = var2;
   }

   @Override
   public Object run() {
      this.iC.setAccessible(true);
      return null;
   }
}
