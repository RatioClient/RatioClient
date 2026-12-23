package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;

public class arc extends aiP {
   private final transient List<Integer> bQV = new ArrayList<>();

   @aiG
   private void l(fT var1) {
      this.bQV.clear();
      if (this.aXK()) {
         UZ var2 = (UZ)db.minecraft.UP().Zb();
         char var3 = var2.ZQ().charAt("What starts with: '".length());

         for (int var4 = 0; var4 < var2.ZR(); var4++) {
            Vg var5 = var2.getContents().get(var4);
            if (var5 != null && !var5.isEmpty() && var5.getDisplayName() != null && !var5.getDisplayName().isEmpty()) {
               String var6 = WY.getTextWithoutFormattingCodes(var5.getDisplayName().toUpperCase(Locale.ROOT));
               if (var6.charAt(0) == var3 && !var5.aaR()) {
                  this.bQV.add(var4);
               }
            }
         }
      }
   }

   @aiG
   private void d(fe var1) {
      if (this.aXK()) {
         UZ var2 = (UZ)db.minecraft.UP().Zb();

         for (int var4 : this.bQV) {
            aqX.a(var2.cK(var4), aiP.getSkyblockAddons().terminalSolverIndicatorColor, 0);
         }
      }
   }

   @Override
   public boolean isEnabled() {
      if (super.isEnabled() && this.aXK()) {
         return true;
      } else {
         this.bQV.clear();
         return false;
      }
   }

   private boolean aXK() {
      return asA.bbb().filter(var0 -> var0.startsWith("What starts with: ")).isPresent();
   }

   public boolean aUK() {
      return this.aXK();
   }
}
