package net.badlion.a;
import mc.*;

import java.util.Arrays;
import java.util.Collections;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import org.jetbrains.annotations.NotNull;

public class aOU implements Vq {
   private final Map<String, Vq.a> cUF = new HashMap<>();

   @Override
   public void a(Vq.a var1) {
      this.cUF.put(var1.getCommandName(), var1);
      List var2 = var1.abM();
      if (var2 != null) {
         for (String var4 : var2) {
            this.cUF.put(var4, var1);
         }
      }
   }

   @Override
   public void b(Vq.a var1) {
      this.cUF.remove(var1.getCommandName());
      List var2 = var1.abM();
      if (var2 != null) {
         for (String var4 : var2) {
            this.cUF.remove(var4);
         }
      }
   }

   @Override
   public boolean dS(String var1) {
      if (!var1.startsWith("/")) {
         return false;
      } else {
         String[] var2 = var1.split(" ");
         Vq.a var3 = this.cUF.get(var2[0].toLowerCase().substring(1));
         if (var3 == null) {
            return false;
         } else if (!var3.isEnabled()) {
            return false;
         } else {
            try {
               var3.i(Arrays.copyOfRange(var2, 1, var2.length));
            } catch (Throwable var5) {
               var5.printStackTrace();
            }

            return true;
         }
      }
   }

   @NotNull
   @Override
   public List<String> dT(String var1) {
      if (!var1.startsWith("/")) {
         return Collections.emptyList();
      } else {
         String[] var2 = var1.split(" ", -1);
         Vq.a var3 = this.cUF.get(var2[0].toLowerCase().substring(1));
         if (var3 == null) {
            return Collections.emptyList();
         } else {
            try {
               return var3.j(Arrays.copyOfRange(var2, 1, var2.length));
            } catch (Throwable var5) {
               var5.printStackTrace();
               return Collections.emptyList();
            }
         }
      }
   }
}
