package net.badlion.a;
import mc.*;

import java.util.ArrayList;
import java.util.List;
import java.util.Locale;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

public class arb extends aiP {
   private static final Pattern bQU = Pattern.compile("[A-Z]{2,}");
   private final transient List<Integer> bQV = new ArrayList<>();

   @aiG
   private void l(fT var1) {
      this.bQV.clear();
      if (this.aXK()) {
         UZ var2 = (UZ)db.minecraft.UP().Zb();
         Matcher var3 = bQU.matcher(asA.bbb().orElse(""));
         StringBuilder var4 = new StringBuilder();

         while (var3.find()) {
            var4.append(var3.group()).append(" ");
         }

         if (var4.length() != 0) {
            String var5 = var4.deleteCharAt(var4.length() - 1).toString();

            for (int var6 = 0; var6 < var2.ZR(); var6++) {
               Vg var7 = var2.getContents().get(var6);
               if (var7 != null && !var7.isEmpty() && var7.getDisplayName() != null && !var7.getDisplayName().isEmpty()) {
                  String var8 = WY.getTextWithoutFormattingCodes(var7.getDisplayName().toUpperCase(Locale.ROOT));
                  if (this.W(var5, var8) && !var7.aaR()) {
                     this.bQV.add(var6);
                  }
               }
            }
         }
      }
   }

   private boolean W(String var1, String var2) {
      return var2.contains(var1)
         || var1.equals("SILVER") && var2.contains("LIGHT GRAY")
         || var1.equals("WHITE") && (var2.contains("WHITE") || var2.equals("WOOL") || var2.equals("BONE MEAL"))
         || var1.equals("BLACK") && var2.contains("INK SAC")
         || var1.equals("BLUE") && var2.equals("LAPIS LAZULI")
         || var1.equals("BROWN") && var2.contains("COCOA");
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
      return asA.bbb().filter(var0 -> var0.startsWith("Select all the ")).isPresent();
   }

   public boolean aUK() {
      return this.aXK();
   }
}
