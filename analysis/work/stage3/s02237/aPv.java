package net.badlion.a;
import mc.*;

import java.util.UUID;

public class aPv extends VE {
   private final avm cVC;

   public aPv(avm var1) {
      this.cVC = var1;
   }

   public aPv(String var1, String var2, String var3, String var4, String var5) {
      this.cVC = new avm(var1, var2, var3, var4, var5);
   }

   @Override
   public void setToken(String var1) {
      this.cVC.setToken(var1);
   }

   @Override
   public String adt() {
      return this.cVC.a();
   }

   @Override
   public String adu() {
      return this.cVC.b();
   }

   @Override
   public String getUsername() {
      return this.cVC.c();
   }

   @Override
   public String getToken() {
      return this.cVC.d();
   }

   @Override
   public Object adv() {
      return this.cVC;
   }

   @Override
   public String getUserId() {
      return this.cVC.getUserId();
   }

   @Override
   public UUID acS() {
      return this.cVC.getPlayerUUID();
   }
}
