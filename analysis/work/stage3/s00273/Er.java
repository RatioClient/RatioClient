package net.badlion.a;
import mc.*;

public class Er extends Ab<Er> {
   public Er(String var1, String var2, String var3) {
      this(var1, var2, var3, null);
   }

   public Er(String var1, String var2, String var3, aCN var4) {
      Ae var5;
      this.y(
         var5 = (Ae)((Ae)((Ae)new Ae(var2).bT("hover-tooltip-icon")).bT(var1 + "-icon"))
            .y(((II)((IJ)((IJ)new II(var3).bT("hover-tooltip-text")).bT(var1 + "-text")).a(IJ.a.DOWN)).cF(true).cB(true))
      );
      if (var4 != null) {
         var5.a(var4);
      }
   }
}
