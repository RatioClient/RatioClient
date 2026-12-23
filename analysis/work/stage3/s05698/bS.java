package net.badlion.clientcommon.util;
import mc.*;

import net.badlion.a.WY;
import net.badlion.a.Xl;
import net.badlion.a.db;

public class bS<T> {
   private Xl cIF;
   private Xl qE;
   private String byg;
   private boolean cIG;

   public void t(String var1, boolean var2) {
      boolean var3 = this.byg == var1;
      boolean var4 = this.cIG == var2;
      if (!var3 || !var4) {
         this.byg = var1;
         this.cIG = var2;
         boolean var5 = !var3;
         Xl var6;
         if (var5) {
            this.cIF = var6 = WY.getComponentWithFormattingCodesFromParagraph(var1);
         } else {
            var6 = this.cIF;
         }

         if (!var4) {
            var6 = db.getInstance().getWrapper().getActiveModProfile().getSkyblockAddons().triviaAskerSolver.a(var6, false);
         }

         if (var6 == null) {
            var6 = ab.bBa();
         }

         this.qE = var6;
      }
   }

   public Xl kE() {
      return this.qE;
   }

   public T bBg() {
      return (T)this.qE.ajt();
   }
}
