package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class aiV implements Vq.a {
   @Override
   public String getCommandName() {
      return "blccalc";
   }

   @Override
   public int abK() {
      return 0;
   }

   @Override
   public String abL() {
      return "/" + this.getCommandName();
   }

   @Override
   public List<String> abM() {
      return new ArrayList<>();
   }

   @Override
   public void i(String[] var1) {
      StringBuilder var2 = new StringBuilder();

      for (String var6 : var1) {
         if (var2.length() != 0) {
            var2.append(" ");
         }

         var2.append(var6);
      }

      String var7 = var2.toString();
      String var8 = asm.aq(asm.jX(var7));
      Xl var9 = net.badlion.clientcommon.util.ab.a(LC.b(WY.AQUA + "[BLC] " + WY.WHITE + var7 + WY.GRAY + " = " + WY.WHITE + var8), WY.WHITE);
      db.minecraft.UP().f(var9);
   }

   @NotNull
   @Override
   public List<String> j(String[] var1) {
      return new ArrayList<>();
   }

   @Override
   public boolean isEnabled() {
      return true;
   }
}
