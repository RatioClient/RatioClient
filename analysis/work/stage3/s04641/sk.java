package net.badlion.a;
import mc.*;

import java.io.File;
import java.io.IOException;
import java.nio.file.Files;

class sk implements net.badlion.clientcommon.util.cx<String> {
   sk(sg var1) {
      this.MT = var1;
   }

   public void av(String var1) {
      if (!var1.isEmpty()) {
         sg.a var2 = sg.a(this.MT);
         if (!var1.endsWith(".mcpr")) {
            var1 = var1 + ".mcpr";
         }

         if (var2 != null) {
            try {
               File var3 = new File(var2.file.getParentFile(), var1);
               if (var3.exists()) {
                  String[] var4 = var1.split(".mcpr");
                  int var5 = 0;

                  do {
                     var3 = new File(var2.file.getParentFile(), var4[0] + " (" + ++var5 + ").mcpr");
                  } while (var3.exists());
               }

               var2.file = Files.move(var2.file.toPath(), var3.toPath()).toFile();
               sg.a(this.MT, true);
            } catch (IOException var6) {
               sg.qI().error("Failed to move file {}", var2);
            }
         }
      }
   }
}
