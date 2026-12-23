package net.badlion.a;
import mc.*;

import java.util.Collections;
import java.util.List;
import org.jetbrains.annotations.NotNull;

public class acF extends acC {
   private boolean aWn;

   public boolean atd() {
      return this.aWn;
   }

   public void eL(boolean var1) {
      this.aWn = var1;
   }

   @Override
   public String getCommandName() {
      return "limbo";
   }

   @Override
   public int abK() {
      return 0;
   }

   @Override
   public String abL() {
      return "/limbo";
   }

   @Override
   public List<String> abM() {
      return Collections.emptyList();
   }

   @Override
   public void k(String[] var1) {
      acB var2 = aaN.aTz;
      if (aaN.aTE.atA()) {
         this.aWn = true;
         var2.fw("/§");
      } else {
         var2.n("&cYou must be on Hypixel to use this command!");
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
