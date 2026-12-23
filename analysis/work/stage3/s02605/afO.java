package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class afO implements Vq.a {
   @Override
   public String getCommandName() {
      return "quickplay";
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
      afH var2 = db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
      UP var3 = db.minecraft.UP();
      aKv var4 = db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector();
      String var5 = null;
      aKv.b var6 = var4.bEb();
      if (var6 != null) {
         var5 = var6.bEl() != null ? var6.bEl() : var6.getServer();
      }

      if (var1.length > 0) {
         if (var5 == null) {
            var5 = "null";
         }

         String var7 = var1[0];
         switch (var7) {
            case "limbo":
               if (var5.contains("mini") || var5.contains("mega") && !var5.contains("walls")) {
                  var3.dP("/achat §");
                  var2.fW("/achat §");
               }

               if (!var5.equals("limbo")) {
                  var3.dP("/achat §");
               }
               break;
            case "delivery":
               if ((var5.contains("mini") || var5.contains("mega") || var5.contains("limbo")) && !var5.contains("walls")) {
                  if (var5.contains("limbo")) {
                     var3.dP("/lobby");
                  } else {
                     var3.dP("/achat §");
                  }

                  var2.fW("/delivery");
               }

               var3.dP("/delivery");
         }
      }
   }

   @NotNull
   @Override
   public List<String> j(String[] var1) {
      return new ArrayList<>();
   }

   @Override
   public boolean isEnabled() {
      afH var1 = db.getInstance().getWrapper().getActiveModProfile().getQuickPlay();
      return var1.isEnabled() && db.getInstance().getWrapper().getActiveModProfile().getHypixelDetector().atA();
   }
}
