package net.badlion.a;
import mc.*;

import java.io.InputStream;
import java.util.ArrayList;
import java.util.Scanner;

class afw implements Runnable {
   afw(aft var1) {
      this.bbD = var1;
   }

   @Override
   public void run() {
      try (InputStream var1 = net.badlion.clientcommon.util.x.getResourceAsStream("blc/nickhider/words.txt")) {
         if (var1 == null) {
            throw new Exception("File not found.");
         }

         try (Scanner var3 = new Scanner(var1)) {
            ArrayList var5 = new ArrayList(58079);

            while (var3.hasNextLine()) {
               var5.add(var3.nextLine());
            }

            aft.a(this.bbD).set(var5);
            aft.eR().info("Loaded " + var5.size() + " NickHider words");
         }
      } catch (Exception var33) {
         aft.eR().error("Couldn't load NickHider word list: " + var33.getMessage());
      }
   }
}
