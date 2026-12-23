package net.badlion.a;
import mc.*;

public class aqp extends aqh {
   public aqp(aqg var1) {
      super(var1);
   }

   public int b(String var1, int var2, int var3, int var4, int var5) {
      boolean var6 = this.bNS.D(var2 - 2, var3 - 2, var4 + 4, var5 + 4);
      byte var7 = 0;
      if (this.aWr().mT() && var6) {
         if (this.aWd().bNY) {
            this.bNS.f(var2 - 2, var3 - 2, var4 + 4, var5 + 4, this.aWt().panelBorderOut);
            this.bNS.f(var2 + var4, var3 - 1, 1, var5 + 1, this.aWt().panelBorderLeft);
            this.bNS.f(var2 - 1, var3 + var5, var4 + 2, 1, this.aWt().panelBorderLeft);
            this.bNS.f(var2 - 1, var3 - 1, var4 + 2, 1, this.aWt().panelBorderRight);
            this.bNS.f(var2 - 1, var3 - 1, 1, var5 + 2, this.aWt().panelBorderRight);
            this.bNS.f(var2, var3, var4, var5, this.aWt().insetBackground);
         }

         var7 = 1;
      } else {
         this.bNS.z(var2, var3, var4, var5);
      }

      if (var1 != null) {
         this.bNS.a(var1, var2 + var4 / 2 + var7 - 1, var3 + var5 / 2 + var7 - 1, false, this.bNS.f(var1, var4, var5));
      }

      return this.bNS.C(var2 - 2, var3 - 2, var4 + 4, var5 + 4);
   }

   public int a(String var1, int var2, int var3, int var4, int var5, int var6) {
      boolean var7 = this.bNS.D(var2 - 2, var3 - 2, var4 + 4, var5 + 4);
      byte var8 = 0;
      if (this.aWr().mT() && var7) {
         if (this.aWd().bNY) {
            this.bNS.f(var2 - 2, var3 - 2, var4 + 4, var5 + 4, this.aWt().panelBorderOut);
            this.bNS.f(var2 + var4, var3 - 1, 1, var5 + 1, this.aWt().panelBorderLeft);
            this.bNS.f(var2 - 1, var3 + var5, var4 + 2, 1, this.aWt().panelBorderLeft);
            this.bNS.f(var2 - 1, var3 - 1, var4 + 2, 1, this.aWt().panelBorderRight);
            this.bNS.f(var2 - 1, var3 - 1, 1, var5 + 2, this.aWt().panelBorderRight);
            this.bNS.f(var2, var3, var4, var5, this.aWt().insetBackground);
         }

         var8 = 1;
      } else {
         this.bNS.z(var2, var3, var4, var5);
      }

      if (var1 != null) {
         float var9 = this.bNS.f(var1, var4 - 2, var5);
         if (var6 < 2) {
            var6 = 2;
         }

         this.bNS.b(var1, var2 + var6 + var8 - 1, (int)(var3 + var5 / 2 + var8 - 2 - 2.0F * var9), false, var9);
      }

      return this.bNS.C(var2 - 2, var3 - 2, var4 + 4, var5 + 4);
   }
}
