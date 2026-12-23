package net.badlion.a;
import mc.*;

import java.lang.reflect.Field;
import java.security.PrivilegedAction;

class cU implements PrivilegedAction {
   cU(cS var1, Field var2, Field var3) {
      this.iD = var1;
      this.iE = var2;
      this.iF = var3;
   }

   @Override
   public Object run() {
      this.iE.setAccessible(true);
      this.iF.setAccessible(true);
      return null;
   }
}
