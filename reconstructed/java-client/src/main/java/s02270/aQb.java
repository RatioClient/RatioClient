package net.badlion.a;
import mc.adm;
import mc.pkHelper;
import mc.ave;
import mc.bpo;


import java.util.UUID;

public class aQb implements WB {
   public static aQb cWp = new aQb();

   @Override
   public Yc p(UUID var1) {
      bpo var2 = ave.A().G();
      if (var2 == null) {
         return null;
      } else {
         return pkHelper.a(var2, var1) == null ? null : pkHelper.a(var2, var1).o.getBadlionWorld();
      }
   }
}
