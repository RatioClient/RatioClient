package net.badlion.a;
import mc.*;

public class aqs extends aqh {
   public aqs(aqg var1) {
      super(var1);
   }

   public void z(int var1, int var2, int var3, int var4) {
      if (this.aWd().bNY) {
         this.bNS.f(var1 - 2, var2 - 2, var3 + 4, var4 + 4, this.aWt().panelBorderOut);
         this.bNS.f(var1 - 1, var2 - 1, var3 + 1, 1, this.aWt().panelBorderLeft);
         this.bNS.f(var1 - 1, var2 - 1, 1, var4 + 1, this.aWt().panelBorderLeft);
         this.bNS.f(var1 + var3, var2 - 1, 1, var4 + 1, this.aWt().panelBorderRight);
         this.bNS.f(var1 - 1, var2 + var4, var3 + 2, 1, this.aWt().panelBorderRight);
         this.bNS.f(var1, var2, var3, var4, this.aWt().panelBackground);
      }
   }

   public void A(int var1, int var2, int var3, int var4) {
      if (this.aWd().bNY) {
         this.bNS.f(var1 - 1, var2 - 1, var3 + 2, var4 + 2, this.aWt().insetBackground);
         this.bNS.f(var1 - 1, var2 - 1, var3 + 2, 1, this.aWt().insetBorderLeft);
         this.bNS.f(var1 - 1, var2 - 1, 1, var4 + 2, this.aWt().insetBorderLeft);
         this.bNS.f(var1 + var3, var2 - 1, 1, var4 + 2, this.aWt().insetBorderRight);
         this.bNS.f(var1 - 1, var2 + var4, var3 + 2, 1, this.aWt().insetBorderRight);
      }
   }

   public void aj(int var1, int var2, int var3) {
      if (this.aWd().bNY) {
         this.bNS.f(var1, var2, var3, 1, this.aWt().insetBorderLeft);
      }
   }
}
