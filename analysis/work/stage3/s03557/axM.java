package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class axM implements Vq.a {
   @Override
   public String getCommandName() {
      return "blcparsedwp";
   }

   @Override
   public int abK() {
      return 0;
   }

   @Override
   public String abL() {
      return "";
   }

   @Override
   public List<String> abM() {
      return Collections.emptyList();
   }

   @Override
   public void i(String[] var1) {
      try {
         double var2 = Double.parseDouble(var1[0]);
         double var4 = Double.parseDouble(var1[1]);
         double var6 = Double.parseDouble(var1[2]);
         db.getInstance().fI().o(net.badlion.a.ayy.class);
         db.getInstance().fI().a(new net.badlion.a.ayy(var2, var4, var6), true);
      } catch (Exception var8) {
         var8.printStackTrace();
      }
   }

   @NotNull
   @Override
   public List<String> j(String[] var1) {
      return Collections.emptyList();
   }

   @Override
   public boolean isEnabled() {
      return true;
   }
}
