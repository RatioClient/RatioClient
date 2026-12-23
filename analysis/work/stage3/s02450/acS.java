package net.badlion.a;
import mc.*;

public class acS {
   public void a(aaN var1, eO var2) {
      acG var3 = var1.apB();
      if (aaN.aTE.atA()) {
         String var4 = acv.stripFormatting(var2.kE().ajo());
         acF var5 = aaN.aTF;
         if (var5.atd()) {
            if (var4.startsWith("A kick occurred in your connection")) {
               var2.setCancelled(true);
            } else if (var4.startsWith("Illegal characters in chat")) {
               var2.setCancelled(true);
               var5.eL(false);
            }
         }

         if (var3.isEnabled()) {
            acH var6 = aaN.aTJ;
            acz var7 = var3.ate();
            if (var6 != null) {
               for (adj var9 : var6.atq()) {
                  adk var10 = var9.fz(var4);
                  if (var10.matches()) {
                     var2.setCancelled(var9.c(var7));
                     return;
                  }
               }

               UW var14 = var2.kE().ajw().ajL();
               String var15 = var14 == null ? null : acv.stripFormatting(var14.ZP().ajo());

               for (adl var11 : var6.atr()) {
                  net.badlion.a.adm var12 = var11.fA(var4);
                  if (var12.matches()) {
                     adF var13 = aaN.aTB.atH();
                     var12.c(var13);
                     var11.a(var15, var13);
                     var2.setCancelled(var11.c(var7));
                  }
               }
            }
         }
      }
   }
}
